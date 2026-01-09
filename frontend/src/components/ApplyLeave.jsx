import React, { useState, useEffect } from "react";
import { Container, Card, Form, Button, Row, Col, Alert, Badge } from "react-bootstrap";
import { useNavigate } from "react-router-dom";

const ApplyLeave = () => {
  const navigate = useNavigate();

  const [form, setForm] = useState({
    fromDate: "",
    toDate: "",
    type: "SICK",
    reason: "",
  });

  const [leaveBalance, setLeaveBalance] = useState({
    CASUAL: 5,
    SICK: 3,
    ANNUAL: 10,
  });

  const [error, setError] = useState("");
  const [success, setSuccess] = useState("");
  const [loading, setLoading] = useState(false);

  useEffect(() => {
    const today = new Date().toISOString().split("T")[0];
    setForm((prev) => ({ ...prev, fromDate: today, toDate: today }));
  }, []);

  const handleChange = (e) => {
    const { name, value } = e.target;
    setForm({ ...form, [name]: value });
  };

  const handleSubmit = async (e) => {
    e.preventDefault();
    setError("");
    setSuccess("");

    if (form.fromDate > form.toDate) {
      setError("From date cannot be after To date");
      return;
    }

    if (!form.reason.trim()) {
      setError("Please enter a reason for leave");
      return;
    }

    setLoading(true);

    try {
      const empId = localStorage.getItem("empId");
        // ✅ SMALL IMPROVEMENT #2 – SAFETY CHECK
  if (!empId) {
    setError("Session expired. Please login again.");
    setLoading(false);
    return;
  }

const response = await fetch(
  `${process.env.REACT_APP_API_URL}/api/leaves/apply/${empId}`,
  {
    method: "POST",
    credentials: "include", // ✅ SESSION COOKIE
    headers: {
      "Content-Type": "application/json",
    },
    body: JSON.stringify(form),
  }
);


if (response.ok) {
  setSuccess("Leave applied successfully");
  setTimeout(() => navigate("/employee/dashboard"), 1200);
} else {
  const text = await response.text();
  setError("Failed to apply leave: " + text);
}

    } catch (err) {
      setError("Server error. Please try again later.");
    } finally {
      setLoading(false);
    }
  };

  return (
    <Container className="mt-4" style={{ maxWidth: "700px" }}>
      <Card className="shadow-sm">
        <Card.Body>
          <h4 className="mb-3">Apply Leave</h4>

          {/* Leave Balance */}
          <Row className="mb-3">
            {Object.entries(leaveBalance).map(([key, value]) => (
              <Col key={key} xs={4} className="text-center">
                <Badge bg="secondary" className="p-2">
                  {key}: {value} days
                </Badge>
              </Col>
            ))}
          </Row>

          {error && <Alert variant="danger">{error}</Alert>}
          {success && <Alert variant="success">{success}</Alert>}

          <Form onSubmit={handleSubmit}>
            <Row className="mb-3">
              <Col md={6}>
                <Form.Group>
                  <Form.Label>From Date</Form.Label>
                  <Form.Control
                    type="date"
                    name="fromDate"
                    min={new Date().toISOString().split("T")[0]}
                    value={form.fromDate}
                    onChange={handleChange}
                    required
                  />
                </Form.Group>
              </Col>
              <Col md={6}>
                <Form.Group>
                  <Form.Label>To Date</Form.Label>
                  <Form.Control
                    type="date"
                    name="toDate"
                    min={form.fromDate}
                    value={form.toDate}
                    onChange={handleChange}
                    required
                  />
                </Form.Group>
              </Col>
            </Row>

            <Form.Group className="mb-3">
              <Form.Label>Leave Type</Form.Label>
              <Form.Select name="type" value={form.type} onChange={handleChange}>
                <option value="SICK">Sick Leave</option>
                <option value="CASUAL">Casual Leave</option>
                <option value="ANNUAL">Annual Leave</option>
              </Form.Select>
            </Form.Group>

            <Form.Group className="mb-3">
              <Form.Label>Reason</Form.Label>
              <Form.Control
                as="textarea"
                rows={3}
                name="reason"
                placeholder="Enter reason for leave"
                value={form.reason}
                onChange={handleChange}
                required
              />
            </Form.Group>

            <div className="d-flex gap-2">
              <Button type="submit" variant="success" disabled={loading}>
                {loading ? "Submitting..." : "Submit"}
              </Button>
              <Button variant="secondary" onClick={() => navigate(-1)}>
                Cancel
              </Button>
            </div>
          </Form>
        </Card.Body>
      </Card>
    </Container>
  );
};

export default ApplyLeave;