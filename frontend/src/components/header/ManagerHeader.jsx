import React, { useEffect, useState } from "react";
import axios from "axios";
import { Dropdown } from "react-bootstrap";
import { ThreeDotsVertical } from "react-bootstrap-icons";
import { useNavigate } from "react-router-dom";

const ManagerHeader = () => {
  const [manager, setManager] = useState(null);
  const navigate = useNavigate();

  useEffect(() => {
    axios
      .get(`${process.env.REACT_APP_API_URL}/api/auth/me`, {
        withCredentials: true,
      })
      .then((res) => setManager(res.data))
      .catch(() => navigate("/"));
  }, [navigate]);

  const logout = async () => {
    await axios.post(
      `${process.env.REACT_APP_API_URL}/api/auth/logout`,
      {},
      { withCredentials: true }
    );
    navigate("/");
  };

  if (!manager) return null;

  return (
    <header className="bg-success text-white p-3 d-flex justify-content-between align-items-center">
      <h4 className="mb-0">Welcome, {manager.name}</h4>

      <Dropdown align="end">
        <Dropdown.Toggle variant="success" style={{ background: "transparent", border: "none" }}>
          <ThreeDotsVertical size={22} />
        </Dropdown.Toggle>

        <Dropdown.Menu>
          <Dropdown.Item onClick={() => navigate("/manager/profile")}>
            Profile
          </Dropdown.Item>
          <Dropdown.Divider />
          <Dropdown.Item onClick={() => navigate("/manager/notifications")}>
            Notifications
          </Dropdown.Item>
          <Dropdown.Divider />
          <Dropdown.Item onClick={() => navigate("/manager/change-password")}>
            Change Password
          </Dropdown.Item>
          <Dropdown.Divider />
          <Dropdown.Item className="text-danger" onClick={logout}>
            Logout
          </Dropdown.Item>
        </Dropdown.Menu>
      </Dropdown>
    </header>
  );
};

export default ManagerHeader;
