import { useState, useContext } from "react";
import { useNavigate } from "react-router-dom";
import axios from "../Api/axios";
import { AuthContext } from "../context/Authcontext";

const Login = () => {
  const [username, setUsername] = useState("");
  const [password, setPassword] = useState("");
  const { login } = useContext(AuthContext);
  const navigate = useNavigate();
  const handleLogin = async (e) => {
    e.preventDefault();

    try {
      const res = await axios.post("/auth/login", {
        username,
        password,
      });

      console.log("Login response:", res.data);

      const token = res.data.token;

      if (!token) {
        alert("No token received");
        return;
      }

      login(token);

      const decoded = JSON.parse(atob(token.split(".")[1]));
      console.log("Decoded:", decoded);

      const role = decoded.role || decoded.authorities?.[0];

      if (role?.includes("ADMIN")) navigate("/admin");
      else navigate("/user");

    } catch (error) {
      console.error(error);
      alert("Invalid credentials");
    }
  };

  return (
    <div className="min-h-screen flex items-center justify-center bg-gradient-to-r from-blue-500 to-purple-600 shadow-lg rounded-2xl">
      <form
        onSubmit={handleLogin}
        className="bg-white p-8 rounded-2xl shadow-xl w-96"
      >
        <h2 className="text-2xl font-bold mb-6 text-center">Login</h2>

        <input
          className="w-full mb-4 p-2 border rounded"
          placeholder="Username"
          onChange={(e) => setUsername(e.target.value)}
        />

        <input
          type="password"
          className="w-full mb-4 p-2 border rounded"
          placeholder="Password"
          onChange={(e) => setPassword(e.target.value)}
        />

        <button className="w-full bg-blue-600 text-white py-2 rounded hover:bg-blue-700">
          Login
        </button>
      </form>
    </div>
  );
};


export default Login;
