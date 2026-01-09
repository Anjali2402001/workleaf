import { BrowserRouter, Routes, Route, Navigate } from "react-router-dom";
import { ThemeProvider } from "./ThemeContext";

import Login from "./pages/Login";
import ManagerDashboard from "./pages/ManagerDashboard";
import AdminDashboard from "./pages/AdminDashboard";
import EmployeeDashboard from "./pages/EmployeeDashboard";
import EmployeeList from "./pages/EmployeeList";
import LeaveRequests from "./pages/LeaveRequests";
import LeavePolicy from "./pages/LeavePolicy";
import ApplyLeave from "./components/ApplyLeave";

// NEW IMPORTS
import ChangePassword from "./pages/ChangePassword";
import EditProfile from "./pages/EditProfile";
import Profile from "./pages/Profile";
import NotificationSettings from "./pages/NotificationSettings";
import HelpSupport from "./pages/HelpSupport";
import ScheduledMeetings from "./pages/ScheduledMeetings";
import ManagerEmployees from "./components/ManagerEmployees";
import ManagerEmployeeLeaves from "./components/ManagerEmployeeLeaves";


// ✅ ProtectedRoute component
const ProtectedRoute = ({ children, allowedRoles }) => {
  const role = localStorage.getItem("role"); 
  if (!role || (allowedRoles && !allowedRoles.includes(role))) {
    return <Navigate to="/" replace />;
  }
  return children;
};

export default function App() {
  return (
    <ThemeProvider>
      <BrowserRouter>
        <Routes>
          {/* LOGIN */}
          <Route path="/" element={<Login />} />

          {/* DASHBOARDS */}
          <Route
            path="/admin/dashboard"
            element={
              <ProtectedRoute allowedRoles={["ADMIN"]}>
                <AdminDashboard />
              </ProtectedRoute>
            }
          />
          <Route
            path="/manager/dashboard"
            element={
              <ProtectedRoute allowedRoles={["MANAGER"]}>
                <ManagerDashboard />
              </ProtectedRoute>
            }
          />
          <Route
            path="/employee/dashboard"
            element={
              <ProtectedRoute allowedRoles={["EMPLOYEE"]}>
                <EmployeeDashboard />
              </ProtectedRoute>
            }
          />

          {/* ADMIN FEATURES */}
          <Route
            path="/employees"
            element={
              <ProtectedRoute allowedRoles={["ADMIN"]}>
                <EmployeeList />
              </ProtectedRoute>
            }
          />
          <Route
            path="/leave-requests"
            element={
              <ProtectedRoute allowedRoles={["ADMIN"]}>
                <LeaveRequests />
              </ProtectedRoute>
            }
          />
          <Route
            path="/leave-policy"
            element={
              <ProtectedRoute allowedRoles={["ADMIN"]}>
                <LeavePolicy />
              </ProtectedRoute>
            }
          />

          <Route
            path="/manager/change-password"
            element={
              <ProtectedRoute allowedRoles={["MANAGER"]}>
                <ChangePassword />
              </ProtectedRoute>
            }    
          />

           <Route
             path="/admin/change-password"
             element={
               <ProtectedRoute allowedRoles={["ADMIN"]}>
                 <ChangePassword />
               </ProtectedRoute>
              }
            />

          {/* EMPLOYEE MENU ROUTES */}
          <Route
            path="/employee/change-password"
            element={
              <ProtectedRoute allowedRoles={["EMPLOYEE"]}>
                <ChangePassword />
              </ProtectedRoute>
            }
          />
          <Route
            path="/employee/edit-profile"
            element={
              <ProtectedRoute allowedRoles={["EMPLOYEE"]}>
                <EditProfile />
              </ProtectedRoute>
            }
          />
          <Route
            path="/employee/profile"
            element={
              <ProtectedRoute allowedRoles={["EMPLOYEE"]}>
                <Profile />
              </ProtectedRoute>
            }
          />
          <Route
            path="/employee/notifications"
            element={
              <ProtectedRoute allowedRoles={["EMPLOYEE"]}>
                <NotificationSettings />
              </ProtectedRoute>
            }
          />
          <Route
            path="/employee/help"
            element={
              <ProtectedRoute allowedRoles={["EMPLOYEE"]}>
                <HelpSupport />
              </ProtectedRoute>
            }
          />

          {/* APPLY LEAVE */}
          <Route
            path="/employee/apply-leave"
            element={
              <ProtectedRoute allowedRoles={["EMPLOYEE"]}>
                <ApplyLeave />
              </ProtectedRoute>
            }
          />

          {/* SCHEDULED MEETINGS - MANAGER ONLY */}
          <Route
            path="/manager/scheduled-meetings"
            element={
             <ProtectedRoute allowedRoles={["MANAGER"]}>
                <ScheduledMeetings />
             </ProtectedRoute>
            }
         />
         
         {/* EMPLOYEE LEAVES VIEW - MANAGER ONLY */}
          <Route
             path="/manager/employees/:employeeId/leaves"
             element={
             <ProtectedRoute allowedRoles={["MANAGER"]}>
               <ManagerEmployeeLeaves />
             </ProtectedRoute>
             }
          />

          {/* MANAGER FEATURES */}
          <Route
            path="/manager/employees"
            element={
              <ProtectedRoute allowedRoles={["MANAGER"]}>
                <ManagerEmployees />
              </ProtectedRoute>
            }
          />
        </Routes>
      </BrowserRouter>
    </ThemeProvider>
  );
}
