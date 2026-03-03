import { useContext } from "react";
import { Navigate } from "react-router-dom";
import { AuthContext } from "../context/Authcontext";
 
const ProtectedRoute = ({ children, allowedRole }) => {
  const { token, role, loading } = useContext(AuthContext);
 
  if (loading) return null; 
 
  if (!token) return <Navigate to="/" />;
 
  if (allowedRole && role !== allowedRole) {
    return <Navigate to="/" />;
  }
 
  return children;
};
 
export default ProtectedRoute;
