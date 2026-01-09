import React, { useEffect, useState } from "react";
import axios from "axios";
import { Table } from "react-bootstrap";
import { useNavigate } from "react-router-dom";
import { FaArrowLeft } from "react-icons/fa";



const ManagerEmployees = () => {
  const [employees, setEmployees] = useState([]);
  const navigate = useNavigate(); 
  const managerId = localStorage.getItem("empId");// 🔑 Logged-in manager ID (you already store this)


  useEffect(() => {
    if (!managerId ) {
      console.error("Manager ID or token missing");
      return;
    }

    axios
      .get(
        `${process.env.REACT_APP_API_URL}/api/manager/${managerId}/employees`,
        { withCredentials: true }
      )

      .then((res) => setEmployees(res.data))
      .catch((err) => console.error("Error fetching employees:", err));
  }, [managerId]);

  return (
    <div className="p-4">
      <div className="d-flex align-items-center mb-3">
  {/* Round back button */}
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

  <h4 className="mb-0">Team members</h4>
</div>


      <Table striped bordered hover>
        <thead>
          <tr>
            <th>ID</th>
            <th>Name</th>
            <th>Email</th>
            <th>Department</th>
          </tr>
        </thead>
        <tbody>
          {employees.length === 0 ? (
            <tr>
              <td colSpan="4" className="text-center">
                No employees assigned
              </td>
            </tr>
          ) : (
            employees.map(emp => (
              <tr
                key={emp.id}
                style={{ cursor: "pointer" }}
                onClick={() => navigate(`/manager/employees/${emp.id}/leaves`)}
               >
                <td>{emp.id}</td>
                <td>{emp.name}</td>
                <td>{emp.email}</td>
                <td>{emp.department}</td>
              </tr>
            ))
          )}
        </tbody>
      </Table>
    </div>
  );
};

export default ManagerEmployees;
