import React, { useEffect, useState } from "react";
import { Card, Table, Button } from "react-bootstrap";
import axios from "axios";

const ScheduledMeetings = () => {
  const managerId = localStorage.getItem("empId"); // Manager ID from login
  const [meetings, setMeetings] = useState([]);
  const [error, setError] = useState("");

  const fetchMeetings = async () => {
    try {
      const res = await axios.get(
        `${process.env.REACT_APP_API_URL}/api/manager/meetings/manager/${managerId}`,
        { withCredentials: true }
      );
      if (Array.isArray(res.data)) {
        setMeetings(res.data);
      } else {
        setMeetings([]);
      }
    } catch (err) {
      console.error("Fetch meetings error:", err);
      setError("Failed to fetch scheduled meetings");
      setMeetings([]);
    }
  };

  useEffect(() => {
    fetchMeetings();
  }, []);

  return (
    <Card className="m-4 p-3 shadow-sm">
      <h4>📅 Scheduled Meetings</h4>

      {error && <p className="text-danger">{error}</p>}

      <Table striped bordered hover className="mt-2">
        <thead>
          <tr>
            <th>Employee</th>
            <th>Date</th>
            <th>Time</th>
            <th>Message</th>
          </tr>
        </thead>
<tbody>
  {meetings.length === 0 ? (
    <tr>
      <td colSpan="4" className="text-center">
        No meetings scheduled
      </td>
    </tr>
  ) : (
    meetings.map((m) => (
      <tr key={m.id}>
        <td>{m.employeeName}</td>
        <td>{m.meetingDate}</td>
        <td>{m.meetingTime}</td>
        <td>{m.message}</td>
      </tr>
    ))
  )}
</tbody>

      </Table>
    </Card>
  );
};

export default ScheduledMeetings;
