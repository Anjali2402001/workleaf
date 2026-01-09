import EmployeeHeader from "../components/header/EmployeeHeader";

import { Container, Row, Col, Card, Button, Table } from "react-bootstrap";
import { FaCalendarCheck, FaPlus, FaEllipsisV } from "react-icons/fa";
import { useNavigate } from "react-router-dom";
import React, { useState, useEffect } from "react";

const EmployeeDashboard = () => {
  const navigate = useNavigate();

  const name = localStorage.getItem("empName");
  const dept = localStorage.getItem("empDept");

  const handleLogout = async () => {
    try {
      await fetch("/api/auth/logout", {
        method: "POST",
        credentials: "include", // ✅ session cookie
      });
    } catch (err) {
      console.error("Logout error", err);
    }

    localStorage.clear();
    navigate("/login");
  };

  const [meetings, setMeetings] = useState([]);
  const [dashboard, setDashboard] = useState({
    availableLeaves: 0,
    totalLeaves: 15,
    pendingLeaves: 0,
  });

  const [leaves, setLeaves] = useState([]);

  useEffect(() => {
  const fetchDashboard = async () => {
    try {
      const empId = localStorage.getItem("empId");

      const response = await fetch(
        `/api/employee/dashboard/${empId}`,
        { credentials: "include" }
      );

      if (!response.ok) return;

      const data = await response.json();

      setDashboard({
        availableLeaves: data.availableLeaves ?? 0,
        totalLeaves: data.totalLeaves ?? 15, 
        pendingLeaves: data.pendingLeaves ?? 0,
      });

      setLeaves(data.leaveHistory ?? []);
    } catch (e) {
      console.error(e);
    }
  };

  const fetchMeetings = async () => {
    try {
      const empId = localStorage.getItem("empId");

      const res = await fetch(
        `/api/employee/${empId}/meetings`,
        { credentials: "include" }
      );

      if (!res.ok) return;

      const data = await res.json();
      setMeetings(data);
    } catch (e) {
      console.error(e);
    }
  };

  // ✅ CALL BOTH
  fetchDashboard();
  fetchMeetings();

}, []);


  return (  
    <>
    <EmployeeHeader />
    <Container fluid className="p-4">
      

      <Row className="mb-4">
        <Col md={4}>
          <Card className="p-3 shadow-sm">
            <h6>Total Leave Balance</h6>
              <h3>
                {dashboard?.availableLeaves} / {dashboard?.totalLeaves}
              </h3>
          </Card>
        </Col>

        <Col md={4}>
          <Card className="p-3 shadow-sm">
            <h6>Pending Requests</h6>
            <h3>{dashboard.pendingLeaves}</h3>
          </Card>
        </Col>
      </Row>

      <Row className="mb-3">
  <Col md="auto">
    <Button
      variant="success"
      onClick={() => navigate("/employee/apply-leave")}
    >
      Apply Leave
    </Button>
  </Col>
</Row>

      <Card className="mt-4 p-3 shadow-sm">
        <h5>Leave History</h5>

        <Table striped bordered hover>
          <thead>
            <tr>
              <th>#</th>
              <th>Type</th>
              <th>Status</th>
              <th>From</th>
              <th>To</th>
            </tr>
          </thead>
          <tbody>
            {leaves.length === 0 ? (
              <tr>
                <td colSpan="5" className="text-center">
                  No records
                </td>
              </tr>
            ) : (
              leaves.map((l, i) => (
                <tr key={l.id}>
                  <td>{i + 1}</td>
                  <td>{l.type}</td>
                  <td>{l.status}</td>
                  <td>{l.fromDate}</td>
                  <td>{l.toDate}</td>
                </tr>
              ))
            )}
          </tbody>
        </Table>
      </Card>
      <Card className="mt-4 p-3 shadow-sm">
  <h5>📢 Meeting Notifications</h5>

  {meetings.length === 0 ? (
    <p className="text-muted">No upcoming meetings</p>
  ) : (
    meetings.map((m) => (
      <Card key={m.id} className="mb-2 p-2">
        <strong>{m.meetingDate} — {m.meetingTime}</strong>
        <p className="mb-1">{m.message}</p>
        <small className="text-muted">
          Scheduled by {m.managerName}
        </small>
      </Card>
    ))
  )}
</Card>

    </Container>
    /</>
  );
};

export default EmployeeDashboard;
