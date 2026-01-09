import React, { useEffect, useState } from "react";
import axios from "axios";
import { Dropdown } from "react-bootstrap";
import { FaEllipsisV } from "react-icons/fa";
import { useNavigate } from "react-router-dom";

const EmployeeHeader = () => {
  const [employee, setEmployee] = useState(null);
  const navigate = useNavigate();

  useEffect(() => {
    axios
      .get(`${process.env.REACT_APP_API_URL}/api/auth/me`, {
        withCredentials: true,
      })
      .then((res) => setEmployee(res.data))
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

  if (!employee) return null;

  return (
    <header className="bg-dark text-white p-3 d-flex justify-content-between align-items-center">
    <div>
      <h4 className="mb-0">
        {employee.name} — {employee.department}
      </h4>
      <small className="text-secondary">
        {/*Employee ID: {employee.employeeCode}*/}
        Employee ID: {employee.id}
      </small>
    </div>

      {/* 3-dots dropdown menu */}
      <Dropdown align="end">
        <Dropdown.Toggle
          variant="dark"
          id="employee-dropdown"
          className="p-0 border-0 shadow-none"
        >
          <FaEllipsisV color="white" size={20} />
        </Dropdown.Toggle>

        <Dropdown.Menu>
          <Dropdown.Item onClick={() => navigate("/employee/profile")}>
            Profile
          </Dropdown.Item>
          <Dropdown.Divider />
          <Dropdown.Item onClick={() => navigate("/employee/settings")}>
            Settings
          </Dropdown.Item>
          <Dropdown.Divider />
          <Dropdown.Item onClick={() => navigate("/employee/change-password")}>
            Change Password
          </Dropdown.Item>
          <Dropdown.Divider />
          <Dropdown.Item onClick={logout}>Logout</Dropdown.Item>
        </Dropdown.Menu>
      </Dropdown>
    </header>
  );
};

export default EmployeeHeader;
