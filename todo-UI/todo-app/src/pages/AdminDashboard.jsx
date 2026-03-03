import KanbanBoard from "../components/KanbanBoard";
import Navbar from "../components/Navbar"
const AdminDashboard = () => {
  return (
    <div className="p-6">
      <h1 className="text-3xl font-bold mb-4">Admin Dashboard</h1>
      <Navbar/>
      <KanbanBoard />
    </div>
  );
};

export default AdminDashboard;