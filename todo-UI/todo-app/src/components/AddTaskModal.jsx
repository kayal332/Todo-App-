import { useEffect, useState } from "react";
import axios from "../Api/axios";
 
const AddTaskModal = ({ closeModal, refreshTodos }) => {
  const [title, setTitle] = useState("");
  const [description, setDescription] = useState("");
  const [users, setUsers] = useState([]);
  const [selectedUser, setSelectedUser] = useState("");
 
  useEffect(() => {
    const fetchUsers = async () => {
      try {
        const res = await axios.get("/users/role");
        setUsers(res.data);
      } catch (err) {
        console.error("Error fetching users", err);
      }
    };
    fetchUsers();
  }, []);
 
  const handleSubmit = async (e) => {
    e.preventDefault();
 
    try {
      await axios.post("/todos", {
        title,
        description,
        status: "TODO",
        userId: Number(selectedUser)
      });
 
      refreshTodos();
      closeModal();
    } catch (err) {
      console.error("Error creating task:", err);
    }
  };
 
  return (
    <div className="fixed inset-0 bg-black bg-opacity-40 flex justify-center items-center z-50">
      <div className="bg-white p-6 rounded-xl w-96 shadow-xl">
        <h2 className="text-lg font-bold mb-4">Create Task</h2>
 
        <form onSubmit={handleSubmit} className="flex flex-col gap-3">
          <input
            type="text"
            placeholder="Title"
            className="border p-2 rounded"
            value={title}
            onChange={(e) => setTitle(e.target.value)}
            required
          />
 
          <textarea
            placeholder="Description"
            className="border p-2 rounded"
            value={description}
            onChange={(e) => setDescription(e.target.value)}
            required
          />
 
          <select
            className="border p-2 rounded"
            value={selectedUser}
            onChange={(e) => setSelectedUser(e.target.value)}
            required
          >
            <option value="">Select User</option>
            {users.map((user) => (
              <option key={user.id} value={user.id}>
                {user.username}
              </option>
            ))}
          </select>
 
          <div className="flex justify-end gap-2 mt-2">
            <button
              type="button"
              onClick={closeModal}
              className="px-3 py-1 bg-gray-300 rounded"
            >
              Cancel
            </button>
 
            <button
              type="submit"
              className="px-3 py-1 bg-blue-600 text-white rounded"
            >
              Create
            </button>
          </div>
        </form>
      </div>
    </div>
  );
};
 
export default AddTaskModal;
 