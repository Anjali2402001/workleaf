import React from "react";
import { Nav } from "react-bootstrap";
import { useNavigate } from "react-router-dom";

const Sidebar = () => {
  const navigate = useNavigate(); 

  return (
    <Nav className="flex-column bg-light vh-100 p-3">
      <Nav.Link onClick={() => navigate("/admin/dashboard")}>Dashboard</Nav.Link>
      <Nav.Link onClick={() => navigate("/employees")}>Employees</Nav.Link>
      <Nav.Link onClick={() => navigate("/leave-requests")}>Leave Requests</Nav.Link>
      <Nav.Link onClick={() => navigate("/reports")}>Reports</Nav.Link>
    </Nav>
  );
};

export default Sidebar;
