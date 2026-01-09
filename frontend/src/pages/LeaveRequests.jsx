import React, { useEffect, useState } from "react";
import { Table, Spinner, Alert } from "react-bootstrap";

const LeaveRequests = () => {
  const [leaveRequests, setLeaveRequests] = useState([]);
  const [loading, setLoading] = useState(true);
  const [error, setError] = useState(null);

  useEffect(() => {
fetch(`${process.env.REACT_APP_API_URL}/api/leaves`, {
  credentials: "include", // ✅ SESSION COOKIE, top-level
  headers: {
    "Content-Type": "application/json"
  }
})

      .then((res) => {
        if (!res.ok) throw new Error("Failed to fetch leave requests");
        return res.json();
      })
      .then((data) => {
        setLeaveRequests(data);
        setLoading(false);
      })
      .catch((err) => {
        console.error(err);
        setError(err.message);
        setLoading(false);
      });
  }, []);

  if (loading) return <div className="text-center mt-5"><Spinner animation="border" /></div>;
  if (error) return <Alert variant="danger" className="mt-3">{error}</Alert>;

  return (
    <div>
      <h3 className="mb-4">Employee Leave Requests</h3>
      <Table striped bordered hover responsive>
        <thead>
          <tr>
            <th>ID</th>
            <th>Employee Name</th>
            <th>From Date</th>
            <th>To Date</th>
            <th>Type</th>
            <th>Status</th>
          </tr>
        </thead>
        <tbody>
          {leaveRequests.map((leave) => (
            <tr key={leave.id}>
              <td>{leave.id}</td>
              <td>{leave.employeeName || "-"}</td> {/* ✅ use DTO field */}
              <td>{leave.fromDate}</td>
              <td>{leave.toDate}</td>
              <td>{leave.type}</td>
              <td>{leave.status}</td>
            </tr>
          ))}
        </tbody>
      </Table>
    </div>
  );
};

export default LeaveRequests;
