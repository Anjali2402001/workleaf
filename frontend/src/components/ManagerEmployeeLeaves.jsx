import React, { useEffect, useState } from "react";
import { useParams } from "react-router-dom";
import { Table, Button } from "react-bootstrap";
import { FaArrowLeft } from "react-icons/fa"; // 👈 import arrow icon
import axios from "axios";

const ManagerEmployeeLeaves = () => {
  const { employeeId } = useParams(); // 👈 dynamic employee id
  const managerId = localStorage.getItem("empId");

  const [leaves, setLeaves] = useState([]);

  useEffect(() => {
    axios
      .get(
        `${process.env.REACT_APP_API_URL}/api/manager/employee/${employeeId}/leaves`,
        { withCredentials: true }
      )
      .then(res => {
        console.log("Leaves response:", res.data); // 🔍 IMPORTANT
        setLeaves(res.data);
      })
      .catch((err) => console.error(err));
  }, [employeeId, managerId]);

  return (
    <div className="p-4">
      <div className="d-flex align-items-center mb-3">
  {/* Round back icon */}
  <div
    onClick={() => window.history.back()}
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
  >
    <FaArrowLeft />
  </div>

  <h4 className="mb-0">Employee Leave History</h4>
</div>


      <Table striped bordered hover>
        <thead>
          <tr>
            <th>#</th>
            <th>Leave Type</th>
            <th>From</th>
            <th>To</th>
            <th>Status</th>
          </tr>
        </thead>
        <tbody>
          {leaves.length === 0 ? (
            <tr>
              <td colSpan="5" className="text-center">
                No leave records found
              </td>
            </tr>
          ) : (
            leaves.map((leave, index) => (
              <tr key={leave.id}>
                <td>{index + 1}</td>
                <td>{leave.type}</td>
                <td>{leave.fromDate}</td>
                <td>{leave.toDate}</td>
                <td>{leave.status}</td>
              </tr>
            ))
          )}
        </tbody>
      </Table>
    </div>
  );
};

export default ManagerEmployeeLeaves;
