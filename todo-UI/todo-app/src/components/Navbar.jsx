import { useContext, useState } from "react";
import { useNavigate } from "react-router-dom";
import { AuthContext } from "../context/Authcontext";
import AddTaskModal from "./AddTaskModal";
 
const Navbar = () => {
  const { role, logout } = useContext(AuthContext);
  const navigate = useNavigate();
  const [showModal, setShowModal] = useState(false);
 
  return (
    <>
      <div className="bg-gray-800 text-white px-6 py-4 flex justify-between items-center">
        <h1 className="font-bold text-lg">TODO App</h1>
 
        <div className="flex items-center gap-4">
 
          {role === "ADMIN" && (
            <>
              <button
                onClick={() => navigate("/admin")}
                className="hover:text-gray-300"
              >
                Admin
              </button>
 
              {/* + Icon Only for Admin */}
              <button
                onClick={() => setShowModal(true)}
                className="bg-blue-600 hover:bg-blue-700 w-10 h-10 rounded-full flex items-center justify-center text-2xl shadow-md transition"
              >
                +
              </button>
            </>
          )}
 
          {role === "USER" && (
            <button
              onClick={() => navigate("/user")}
              className="hover:text-gray-300"
            >
              User
            </button>
          )}
 
          <button
            onClick={() => {
              logout();
              navigate("/");
            }}
            className="bg-red-500 px-3 py-1 rounded hover:bg-red-600"
          >
            Logout
          </button>
        </div>
      </div>
 
      {/* Admin Add Task Modal */}
      {showModal && role === "ADMIN" && (
        <AddTaskModal
          closeModal={() => setShowModal(false)}
          refreshTodos={() => window.location.reload()}
        />
      )}
    </>
  );
};
 
export default Navbar;
 