import KanbanBoard from "../components/KanbanBoard";
import Navbar from "../components/Navbar"
const UserDashboard = () => {
  return (
    <div className="p-6">
      <h1 className="text-3xl font-bold mb-4">User Dashboard</h1>
       <Navbar/>
      <KanbanBoard />
    </div>
  );
};

export default UserDashboard;