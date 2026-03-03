import { createContext, useState, useEffect } from "react";
import { jwtDecode } from "jwt-decode";
 
export const AuthContext = createContext();
 
export const AuthProvider = ({ children }) => {
  const [token, setToken] = useState(localStorage.getItem("token"));
  const [role, setRole] = useState(null);
  const [loading, setLoading] = useState(true);
 
  useEffect(() => {
    if (token) {
      try {
        const decoded = jwtDecode(token);
        let userRole = decoded.role || decoded.authorities?.[0];
 
        if (userRole?.startsWith("ROLE_")) {
          userRole = userRole.replace("ROLE_", "");
        }
 
        setRole(userRole);
      } catch (error) {
        logout();
      }
    }
    setLoading(false);
  }, [token]);
 
  const login = (jwt) => {
    localStorage.setItem("token", jwt);
    setToken(jwt);
  };
 
  const logout = () => {
    localStorage.removeItem("token");
    setToken(null);
    setRole(null);
  };
 
  return (
    <AuthContext.Provider value={{ token, role, login, logout, loading }}>
      {children}
    </AuthContext.Provider>
  );
};
 