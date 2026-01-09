import React, { useEffect, useState } from "react";
import { Card, Table } from "react-bootstrap";

const Meetings = () => {
  const [meetings, setMeetings] = useState([]);

  useEffect(() => {
    fetch("/api/manager/meetings", {
      credentials: "include",
    })
      .then(res => res.json())
      .then(data => setMeetings(data));
  }, []);

  return (
    <Card className="m-4 p-3 shadow-sm">
      <h4>📅 Scheduled Meetings</h4>

      <Table striped bordered hover className="mt-3">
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
            meetings.map(meeting => (
              <tr key={meeting.id}>
                <td>{meeting.employeeName}</td>
                <td>{meeting.meetingDate}</td>
                <td>{meeting.meetingTime}</td>
                <td>{meeting.message}</td>
              </tr>
            ))
          )}
        </tbody>
      </Table>
    </Card>
  );
};

export default Meetings;
