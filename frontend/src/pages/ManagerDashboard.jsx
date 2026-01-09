import ManagerHeader from "../components/header/ManagerHeader";

import React, { useEffect, useState } from "react";
import Calendar from "react-calendar";
import "react-calendar/dist/Calendar.css";
import { Container, Row, Col, Card, Button, Table, Nav } from "react-bootstrap";
import { Link } from "react-router-dom";
import { FaClipboardList, FaUsers, FaCheckCircle } from "react-icons/fa";


const ManagerDashboard = () => {
  const managerId = localStorage.getItem("empId");
  const managerName = localStorage.getItem("managerName");

  const [pendingLeaves, setPendingLeaves] = useState([]);
  const [employees, setEmployees] = useState([]);
  const [meetingTime, setMeetingTime] = useState("");
  const [meetingMessage, setMeetingMessage] = useState("");
  const [meetingDescription, setMeetingDescription] = useState("");

  const [dashboardStats, setDashboardStats] = useState({
    totalTeamMembers: 0,
    approvedThisWeek: 0,
  });

  const [managerDetails, setManagerDetails] = useState({
    id: managerId,
    name: managerName,
    department: "",
  });

  const [selectedEmployee, setSelectedEmployee] = useState(null);
  const [selectedDate, setSelectedDate] = useState(new Date());
  const [showEmployees, setShowEmployees] = useState(false);

  useEffect(() => {
    fetchManagerDetails();
    fetchDashboardStats();
    fetchPendingLeaves();
    fetchEmployees();
  }, []);

  // ================= MANAGER DETAILS =================
  const fetchManagerDetails = async () => {
    try {
      const res = await fetch(`/api/manager/${managerId}/details`, {
        credentials: "include",
      });
      if (!res.ok) return;
      const data = await res.json();
      setManagerDetails(data);
    } catch (err) {
      console.error("Error fetching manager details", err);
    }
  };

  // ================= DASHBOARD STATS =================
  const fetchDashboardStats = async () => {
    try {
      const res = await fetch(`/api/manager/${managerId}/dashboard-stats`, {
        credentials: "include",
      });
      if (!res.ok) return;
      const data = await res.json();
      setDashboardStats(data);
    } catch (err) {
      console.error(err);
    }
  };

  // ================= PENDING LEAVES =================
  const fetchPendingLeaves = async () => {
    try {
      const res = await fetch(`/api/manager/${managerId}/pending-leaves`, {
        credentials: "include",
      });
      if (!res.ok) return;
      setPendingLeaves(await res.json());
    } catch (err) {
      console.error(err);
    }
  };

  // ================= EMPLOYEES =================
  const fetchEmployees = async () => {
    try {
      const res = await fetch(`/api/manager/${managerId}/employees`, {
        credentials: "include",
      });
      if (!res.ok) return;
      setEmployees(await res.json());
    } catch (err) {
      console.error(err);
    }
  };

  // ================= UX FIX =================
  const handleEmployeeClick = (employee) => {
    setSelectedEmployee(employee);
    setMeetingMessage("");
    setMeetingTime("");
    setMeetingDescription("");
    window.scrollTo({ top: 0, behavior: "smooth" });
  };

  // ================= SCHEDULE MEETING =================
  const scheduleMeeting = async () => {
    if (!selectedEmployee || !meetingTime) return;

    await fetch("/api/manager/meetings/schedule", {
      method: "POST",
      credentials: "include",
      headers: { "Content-Type": "application/json" },
      body: JSON.stringify({
        managerId: Number(managerId),
        employeeId: selectedEmployee.id,
        meetingDate: selectedDate.toISOString().split("T")[0],
        meetingTime: meetingTime,
        message:
          meetingDescription || `Meeting with ${selectedEmployee.name}`,
      }),
    });

    setMeetingMessage(
      `✅ Meeting scheduled with ${selectedEmployee.name} on ${selectedDate.toDateString()} at ${meetingTime}`
    );
    setMeetingDescription("");
  };

  // ================= APPROVAL =================
  const approveLeave = async (leaveId) => {
    await fetch(`/api/manager/approve-leave/${leaveId}`, {
      method: "PUT",
      credentials: "include",
    });
    fetchPendingLeaves();
    fetchDashboardStats();
  };

  const rejectLeave = async (leaveId) => {
    await fetch(`/api/manager/reject-leave/${leaveId}`, {
      method: "PUT",
      credentials: "include",
    });
    fetchPendingLeaves();
    fetchDashboardStats();
  };

  return (
    <>
      {/* ===== HEADER WITH 3-DOTS MENU ===== */}
      <ManagerHeader />
      <Container fluid className="p-4">
        <Row>
          {/* ================= SIDEBAR ================= */}
          <Col md={3} sm={12} className="mb-3">
            <Card className="p-3 mb-3 shadow-sm">
              <Nav className="flex-column">
                <Nav.Link as={Link} to="/manager/employees">
                  Employees
                </Nav.Link>
                <Nav.Link as={Link} to="/manager/scheduled-meetings">
                  📅 Scheduled Meetings
                </Nav.Link>
              </Nav>
            </Card>

            {/* ===== SCHEDULE MEETING CARD ===== */}
            <Card className="shadow-sm p-3 mt-3">
              <h5 className="mb-3">📅 Schedule Meeting</h5>

              <div className="mb-2">
                <strong>Employee:</strong>{" "}
                {selectedEmployee ? selectedEmployee.name : "Select an employee"}
              </div>

              <Calendar
                value={selectedDate}
                onChange={setSelectedDate}
                className="w-100"
              />

              <div className="mt-3">
                <label className="form-label">Meeting Time</label>
                <input
                  type="time"
                  className="form-control"
                  value={meetingTime}
                  onChange={(e) => setMeetingTime(e.target.value)}
                />
              </div>

              {/* ✅ MEETING DESCRIPTION */}
              <textarea
                className="form-control mt-2"
                placeholder="Enter meeting description (e.g. KT on project X)"
                value={meetingDescription}
                onChange={(e) => setMeetingDescription(e.target.value)}
              />

              <Button
                className="mt-3 w-100"
                variant="primary"
                disabled={!selectedEmployee || !meetingTime}
                onClick={scheduleMeeting}
              >
                Schedule Meeting
              </Button>

              {meetingMessage && (
                <div className="alert alert-success mt-3">
                  {meetingMessage}
                </div>
              )}
            </Card>
          </Col>

          {/* ================= MAIN ================= */}
          <Col md={9}>
            <h3>Name : {managerDetails.name}</h3>

            {/* ===== MANAGER INFO ===== */}
            <Card className="p-3 shadow-sm mb-4">
              <Row>
                <Col>
                  <strong>ID:</strong> {managerDetails.id}
                </Col>
                <Col>
                  <strong>Department:</strong> {managerDetails.department}
                </Col>
              </Row>
            </Card>

            {/* ===== STATS ===== */}
            <Row className="mb-4">
              <Col md={4}>
                <Card className="p-3 shadow-sm">
                  <h6>Total Team Members</h6>
                  <h3>
                    <FaUsers /> {dashboardStats.totalTeamMembers}
                  </h3>
                </Card>
              </Col>
              <Col md={4}>
                <Card className="p-3 shadow-sm">
                  <h6>Pending Requests</h6>
                  <h3>
                    <FaClipboardList /> {pendingLeaves.length}
                  </h3>
                </Card>
              </Col>
              <Col md={4}>
                <Card className="p-3 shadow-sm">
                  <h6>Approved This Week</h6>
                  <h3>
                    <FaCheckCircle /> {dashboardStats.approvedThisWeek}
                  </h3>
                </Card>
              </Col>
            </Row>

            {/* ===== TEAM MEMBERS ===== */}
            <Card className="p-3 shadow-sm mb-4">
              <h5
                onClick={() => setShowEmployees(!showEmployees)}
                style={{ cursor: "pointer" }}
              >
                Team Members {showEmployees ? "▲" : "▼"}
              </h5>

              {showEmployees && (
                <Table striped bordered hover>
                  <thead>
                    <tr>
                      <th>ID</th>
                      <th>Name</th>
                      <th>Email</th>
                      <th>Department</th>
                    </tr>
                  </thead>
                  <tbody>
                    {employees.length === 0 ? (
                      <tr>
                        <td colSpan="4" className="text-center">
                          No employees
                        </td>
                      </tr>
                    ) : (
                      employees.map((emp) => (
                        <tr
                          key={emp.id}
                          style={{ cursor: "pointer" }}
                          onClick={() => handleEmployeeClick(emp)}
                        >
                          <td>{emp.id}</td>
                          <td>{emp.name}</td>
                          <td>{emp.email}</td>
                          <td>{emp.department}</td>
                        </tr>
                      ))
                    )}
                  </tbody>
                </Table>
              )}
            </Card>

            {/* ===== PENDING APPROVALS ===== */}
            <Card className="p-3 shadow-sm">
              <h5>Pending Leave Approvals</h5>
              <Table striped bordered hover>
                <thead>
                  <tr>
                    <th>#</th>
                    <th>Employee</th>
                    <th>Type</th>
                    <th>From</th>
                    <th>To</th>
                    <th>Action</th>
                  </tr>
                </thead>
                <tbody>
                  {pendingLeaves.length === 0 ? (
                    <tr>
                      <td colSpan="6" className="text-center">
                        No pending requests
                      </td>
                    </tr>
                  ) : (
                    pendingLeaves.map((leave, i) => (
                      <tr key={leave.id}>
                        <td>{i + 1}</td>
                        <td>{leave.employeeName}</td>
                        <td>{leave.type}</td>
                        <td>{leave.fromDate}</td>
                        <td>{leave.toDate}</td>
                        <td>
                          <Button
                            size="sm"
                            variant="success"
                            onClick={() => approveLeave(leave.id)}
                          >
                            Approve
                          </Button>{" "}
                          <Button
                            size="sm"
                            variant="danger"
                            onClick={() => rejectLeave(leave.id)}
                          >
                            Reject
                          </Button>
                        </td>
                      </tr>
                    ))
                  )}
                </tbody>
              </Table>
            </Card>
          </Col>
        </Row>
      </Container>
    </>
  );
};

export default ManagerDashboard;
