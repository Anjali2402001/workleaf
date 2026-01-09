import React from "react";
import { Card, Col } from "react-bootstrap";

const StatCard = ({ title, value, bg }) => (
  <Col md={3} className="mb-3">
    <Card className={`text-white ${bg}`}>
      <Card.Body>
        <Card.Title>{title}</Card.Title>
        <Card.Text style={{ fontSize: "24px", fontWeight: "bold" }}>{value}</Card.Text>
      </Card.Body>
    </Card>
  </Col>
);

export default StatCard;
