import AdminHeader from "../components/header/AdminHeader"; 

import React, { useState, useEffect } from "react";
import { Container, Row, Col, Table, Button, Modal, Form } from "react-bootstrap";
import Sidebar from "../components/Sidebar";
import StatCard from "../components/StatCard";
import { FaPlus } from "react-icons/fa";
import { OverlayTrigger, Tooltip } from "react-bootstrap";

const AdminDashboard = () => {
  const [showModal, setShowModal] = useState(false);
  const [recentActivities, setRecentActivities] = useState([]);
  const [employeeData, setEmployeeData] = useState({
    name: "",
    email: "",
    role: "Employee",
    department: "",
    joiningDate: "",
    managerId: null,
  });

  const [managers, setManagers] = useState([]);

  // ✅ New state for dynamic dashboard data
  const [dashboardData, setDashboardData] = useState({
    totalEmployees: 0,
    pendingLeaves: 0,
    approvedLeaves: 0,
    rejectedLeaves: 0,
  });

  const fetchManagers = async () => {
    try {
      const res = await fetch(`${process.env.REACT_APP_API_URL}/api/admin/managers`, {
        credentials: "include", // ✅ session
        headers: {
          "Content-Type": "application/json",
        },
      });

      if (!res.ok) throw new Error("Unauthorized");

      const data = await res.json();
      setManagers(data);
    } catch (err) {
      console.error("Failed to load managers", err);
    }
  };

  // ✅ Fetch dynamic dashboard data
  const fetchDashboard = async () => {
    try {
      const res = await fetch(`${process.env.REACT_APP_API_URL}/api/admin/dashboard`, {
        credentials: "include", // ✅ session
      });

      if (!res.ok) throw new Error("Unauthorized");

      const data = await res.json();
      setDashboardData(data);
    } catch (err) {
      console.error("Failed to load dashboard", err);
    }
  };

  // ✅ Fetch recent activities
const fetchRecentActivities = async () => {
  try {
    const res = await fetch(
      `${process.env.REACT_APP_API_URL}/api/admin/recent-activities`,
      {
        credentials: "include", // ✅ session
      }
    );

    if (!res.ok) throw new Error("Failed to fetch activities");

    const data = await res.json();
    setRecentActivities(data);
  } catch (err) {
    console.error("Error loading recent activities", err);
  }
};


  // ✅ Fetch dashboard on component load
  useEffect(() => {
    fetchDashboard();
    fetchRecentActivities();
  }, []);

  const handleChange = (e) => {
    setEmployeeData({ ...employeeData, [e.target.name]: e.target.value });
  };

  const handleSubmit = async () => {
    if (!employeeData.name.trim()) {
      alert("Name is required");
      return;
    }

    if (!employeeData.email.trim()) {
      alert("Email is required");
      return;
    }

    if (employeeData.role === "Employee" && !employeeData.managerId) {
      alert("Please select a manager");
      return;
    }

    const username = employeeData.name.trim();

    try {
      const response = await fetch(`${process.env.REACT_APP_API_URL}/api/admin/register`, {
        method: "POST",
        credentials: "include", // ✅ session
        headers: {
          "Content-Type": "application/json",
        },
        body: JSON.stringify({
          name: employeeData.name,
          email: employeeData.email,
          username: username,
          password: "password123",
          role: employeeData.role.toUpperCase(),
          department: employeeData.department,
          joiningDate: employeeData.joiningDate,
          managerId:
            employeeData.role === "Employee" ? employeeData.managerId : null,
        }),
      });

      const text = await response.text();

      if (response.ok) {
        alert("Employee Registered Successfully");
        setShowModal(false);

        setEmployeeData({
          name: "",
          email: "",
          role: "Employee",
          department: "",
          joiningDate: "",
          managerId: null,
        });

          // ✅ Refresh dashboard cards
          fetchDashboard();

          // ✅ Refresh recent activities table
          fetchRecentActivities();
          
      } else {
        alert("Failed to register employee: " + text);
      }
    } catch (error) {
      console.error("Error:", error);
      alert("Server error. Check backend.");
    }
  };

  return (
    <Container fluid>
      <AdminHeader />
      <Row>
        <Col md={2} className="p-0">
          <Sidebar />
        </Col>

        <Col md={10} className="p-4">
          <OverlayTrigger
            placement="top"
            overlay={<Tooltip>Add New Employee or Manager</Tooltip>}
          >
            <Button
              onClick={() => {
                setEmployeeData({
                  name: "",
                  email: "",
                  role: "Employee",
                  department: "",
                  joiningDate: "",
                  managerId: null,
                });
                fetchManagers();
                setShowModal(true);
              }}
              variant="primary"
              className="rounded-circle"
              style={{
                width: "45px",
                height: "45px",
                padding: "0",
                display: "flex",
                alignItems: "center",
                justifyContent: "center",
              }}
            >
              <FaPlus />
            </Button>
          </OverlayTrigger>

          {/* ✅ Dynamic StatCards */}
          <Row>
            <StatCard
              title="Total Employees"
              value={dashboardData.totalEmployees}
              bg="bg-primary"
            />
            <StatCard
              title="Pending Leave Requests"
              value={dashboardData.pendingLeaves}
              bg="bg-warning"
            />
            <StatCard
              title="Approved Leaves"
              value={dashboardData.approvedLeaves}
              bg="bg-success"
            />
            <StatCard
              title="Rejected Leave Requests" // ✅ new card
              value={dashboardData.rejectedLeaves}
              bg="bg-danger"
            />
          </Row>

          <h5 className="mt-4">Recent Activities</h5>
          <Table striped bordered hover responsive>
            <thead>
              <tr>
                <th>#</th>
                <th>Employee</th>
                <th>Type</th>
                <th>Status</th>
                <th>Date Submitted</th>
              </tr>
            </thead>
            <tbody>
  {recentActivities.length === 0 ? (
    <tr>
      <td colSpan="5" className="text-center">
        No recent activities
      </td>
    </tr>
  ) : (
    recentActivities.map((activity, index) => (
      <tr key={activity.id}>
        <td>{index + 1}</td>
        <td>{activity.employeeName}</td>
        <td>{activity.type}</td>
        <td>
          <span
            className={`badge ${
              activity.status === "Approved"
                ? "bg-success"
                : activity.status === "Rejected"
                ? "bg-danger"
                : "bg-warning"
            }`}
          >
            {activity.status}
          </span>
        </td>
        <td>{activity.submittedDate}</td>
      </tr>
    ))
  )}
</tbody>

          </Table>
        </Col>
      </Row>

      <Modal show={showModal} onHide={() => setShowModal(false)}>
        <Modal.Header closeButton>
          <Modal.Title>Register New Employee</Modal.Title>
        </Modal.Header>

        <Modal.Body>
          <Form>
            <Form.Group className="mb-2">
              <Form.Label>Name</Form.Label>
              <Form.Control
                type="text"
                name="name"
                value={employeeData.name}
                onChange={handleChange}
                placeholder="Enter name"
              />
            </Form.Group>

            <Form.Group className="mb-2">
              <Form.Label>Email</Form.Label>
              <Form.Control
                type="email"
                name="email"
                value={employeeData.email}
                onChange={handleChange}
                placeholder="Enter email"
              />
            </Form.Group>

            <Form.Group className="mb-2">
              <Form.Label>Role</Form.Label>
              <Form.Select
                name="role"
                value={employeeData.role}
                onChange={handleChange}
              >
                <option value="Employee">Employee</option>
                <option value="Manager">Manager</option>
                <option value="Admin">Admin</option>
              </Form.Select>
            </Form.Group>

            {employeeData.role === "Employee" && (
              <Form.Group className="mb-2">
                <Form.Label>Manager</Form.Label>
                <Form.Select
                  value={employeeData.managerId || ""}
                  onChange={(e) =>
                    setEmployeeData({
                      ...employeeData,
                      managerId: Number(e.target.value),
                    })
                  }
                >
                  <option value="">Select Manager</option>
                  {managers.map((mgr) => (
                    <option key={mgr.id} value={mgr.id}>
                      {mgr.name}
                    </option>
                  ))}
                </Form.Select>
              </Form.Group>
            )}

            <Form.Group className="mb-2">
              <Form.Label>Department</Form.Label>
              <Form.Control
                type="text"
                name="department"
                value={employeeData.department}
                onChange={handleChange}
              />
            </Form.Group>

            <Form.Group className="mb-2">
              <Form.Label>Joining Date</Form.Label>
              <Form.Control
                type="date"
                name="joiningDate"
                value={employeeData.joiningDate}
                onChange={handleChange}
              />
            </Form.Group>
          </Form>
        </Modal.Body>

        <Modal.Footer>
          <Button variant="secondary" onClick={() => setShowModal(false)}>
            Cancel
          </Button>
          <Button variant="primary" onClick={handleSubmit}>
            Register
          </Button>
        </Modal.Footer>
      </Modal>
    </Container>
  );
};

export default AdminDashboard;
