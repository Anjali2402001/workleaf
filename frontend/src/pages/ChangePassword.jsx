import React, { useState } from "react";
import axios from "axios";
import { useNavigate } from "react-router-dom";

const ChangePassword = () => {
  const [oldPassword, setOldPassword] = useState("");
  const [newPassword, setNewPassword] = useState("");
  const navigate = useNavigate();

  const handleSubmit = async (e) => {
    e.preventDefault();

    try {
      await axios.post(
        `${process.env.REACT_APP_API_URL}/api/auth/change-password`,
        {
          oldPassword,
          newPassword
        },
        { withCredentials: true }
      );

      alert("Password changed successfully. Please login again.");
      navigate("/"); // logout → login
    } catch (err) {
      alert(err.response?.data || "Password change failed");
    }
  };

  return (
    <div className="container mt-5">
      <h3>Change Password</h3>

      <form onSubmit={handleSubmit}>
        <input
          type="password"
          placeholder="Old Password"
          className="form-control mb-3"
          value={oldPassword}
          onChange={(e) => setOldPassword(e.target.value)}
          required
        />

        <input
          type="password"
          placeholder="New Password"
          className="form-control mb-3"
          value={newPassword}
          onChange={(e) => setNewPassword(e.target.value)}
          required
        />

        <button className="btn btn-primary">Change Password</button>
      </form>
    </div>
  );
};

export default ChangePassword;
