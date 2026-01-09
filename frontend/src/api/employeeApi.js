import axios from "axios";

const API_URL = `${process.env.REACT_APP_API_URL}/api/employees`;

// ✅ Axios instance with session support
const axiosInstance = axios.create({
  baseURL: API_URL,
  withCredentials: true, // Important for session-based auth
});

export const createEmployee = async (employee) => {
  const response = await axiosInstance.post("/", employee);
  return response.data;
};

export const getAllEmployees = async () => {
  const response = await axiosInstance.get("/");
  return response.data;
};

export const getEmployeeByEmail = async (email) => {
  const response = await axiosInstance.get(`/${email}`);
  return response.data;
};
