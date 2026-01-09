import React from "react";
import { Card } from "react-bootstrap";

const Profile = () => {
  const name = localStorage.getItem("empName");
  const dept = localStorage.getItem("empDept");
  const email = localStorage.getItem("empEmail");

  return (
    <div className="container mt-5">
      <Card className="p-4 shadow-sm">
        <h4>Employee Profile</h4>

        <div className="mt-4">
          <p><strong>Name:</strong> {name}</p>
          <p><strong>Department:</strong> {dept}</p>
          <p><strong>Email:</strong> {email}</p>
        </div>
      </Card>
    </div>
  );
};

export default Profile;
