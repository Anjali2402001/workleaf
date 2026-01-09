import { useState } from "react";
import axios from "axios";
import { useNavigate } from "react-router-dom";
import "../styles/Login.css";

export default function Login() {
  const [username, setUsername] = useState("");
  const [password, setPassword] = useState("");
  const [error, setError] = useState("");

  const navigate = useNavigate();

  const handleLogin = async (e) => {
    e.preventDefault();
    setError("");

    try {
      const res = await axios.post(
        `${process.env.REACT_APP_API_URL}/api/auth/login`,
        { username, password },
        { withCredentials: true } // ✅ important for sessions (session cookie)
      );

      const user = res.data; // backend can still return user info (id, name, role)

       // ✅ Store required data in localStorage
      localStorage.setItem("empId", user.id);
      localStorage.setItem("role", user.role);
      localStorage.setItem("empName", user.name);
      localStorage.setItem("empDept", user.department);

      // Redirect based on role
      if (user.role === "ADMIN") navigate("/admin/dashboard");
      else if (user.role === "MANAGER") navigate("/manager/dashboard");
      else if (user.role === "EMPLOYEE") navigate("/employee/dashboard");
      else setError("Unknown role!");
    } catch (err) {
      setError("Invalid username or password!");
    }
  };

  return (
    <div className="login-container">
      <form className="login-box" onSubmit={handleLogin}>
        <h2>WorkLeaf Login</h2>

        {error && <p className="error">{error}</p>}

        <input
          type="text"
          placeholder="Enter Username"
          value={username}
          onChange={(e) => setUsername(e.target.value)}
          required
        />

        <input
          type="password"
          placeholder="Enter Password"
          value={password}
          onChange={(e) => setPassword(e.target.value)}
          required
        />

        <button type="submit">Login</button>
      </form>
    </div>
  );
}
