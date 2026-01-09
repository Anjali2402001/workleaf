import React, { useEffect, useState } from "react";
import { useNavigate } from "react-router-dom";
import { FaArrowLeft } from "react-icons/fa";

import axios from "axios";

const EmployeeList = () => {
  const [employees, setEmployees] = useState([]);
  const [error, setError] = useState("");
  const navigate = useNavigate();


  useEffect(() => {
    fetchEmployees();
  }, []);

  const fetchEmployees = () => {
    axios
      .get(`${process.env.REACT_APP_API_URL}/api/admin/employees`, {
        withCredentials: true, // ✅ SESSION COOKIE
      })
      .then((res) => {
        console.log("Employees API response:", res.data); // ✅ DEBUG
         // ✅ CHANGE 1: Ensure res.data is an array
        if (Array.isArray(res.data)) {
          setEmployees(res.data);
        } else if (res.data && typeof res.data === "object") {
          // If backend returns an object instead of array, try to extract array
          setEmployees(res.data.employees || []);
        } else {
          setEmployees([]);
        }
      })
      .catch((err) => {
        console.error(
          "EMPLOYEE API ERROR:",
          err.response?.status,
          err.response?.data || err
        );
        setEmployees([]);
        setError("Failed to fetch employees");
      });
  };

  // ---------------- Delete employee ----------------
  const deleteEmployee = (id) => {
    if (!window.confirm("Are you sure you want to delete this employee?")) return;

    axios
      .delete(`${process.env.REACT_APP_API_URL}/api/admin/employees/${id}`, {
         withCredentials: true, // ✅ SESSION COOKIE
      })
      .then(() => {
        // Update state to remove deleted employee from UI
        setEmployees(employees.filter((e) => e.id !== id));
      })
      .catch((err) => {
        console.error(
          "DELETE EMPLOYEE ERROR:",
          err.response?.status,
          err.response?.data || err
        );
        setError("Failed to delete employee");
      });
  };

  return (
    <div className="container mt-4">
      <div className="d-flex align-items-center mb-3">
  {/* Round Back Button */}
  <div
    onClick={() => navigate(-1)}
    style={{
      width: "36px",
      height: "36px",
      borderRadius: "50%",
      backgroundColor: "#e9ecef",
      display: "flex",
      alignItems: "center",
      justifyContent: "center",
      cursor: "pointer",
      marginRight: "10px",
    }}
    title="Back"
  >
    <FaArrowLeft />
  </div>

  <h3 className="mb-0">Employees</h3>
</div>

      {error && <p className="text-danger">{error}</p>}

      <table className="table table-bordered">
        <thead>
          <tr>
            <th>ID</th>
            <th>Name</th>
            <th>Email</th>
            <th>Role</th>
            <th>Manager</th>
            <th>Actions</th> {/* New column for Delete */}
          </tr>
        </thead>
        <tbody>
          {employees.length === 0 ? (
            <tr>
              <td colSpan="6" className="text-center">
                No employees found
              </td>
            </tr>
          ) : (
            employees.map((e) => (
              <tr key={e.id}>
  <td>{e.id}</td>
  <td>{e.name}</td>
  <td>{e.email}</td>
  <td>{e.role}</td>
  <td>{e.managerName}</td>
  <td>
    <button
      className="btn btn-danger btn-sm"
      onClick={() => deleteEmployee(e.id)}
    >
      Delete
    </button>
  </td>
</tr>

            ))
          )}
        </tbody>
      </table>
    </div>
  );
};

export default EmployeeList;
