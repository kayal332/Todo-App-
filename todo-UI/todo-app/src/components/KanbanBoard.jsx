import { useContext, useEffect, useState } from "react";
import { DndContext, closestCorners } from "@dnd-kit/core";
import { AuthContext } from "../context/Authcontext";
import axios from "../Api/axios";
import Column from "./column";
 
const KanbanBoard = () => {
  const [todos, setTodos] = useState([]);
  const { token } = useContext(AuthContext);
 
 
  const fetchTodos = async () => {
    try {
      if (!token) return;
      const res = await axios.get("/todos");
      console.log("Todos:", res.data);
      setTodos(res.data);
    } catch (error) {
      console.error("Error fetching todos:", error);
    }
  };
 
  useEffect(() => {
    fetchTodos();
  }, [token]);
 
  const updateStatus = async (taskId, newStatus) => {
    try {
      await axios.put("/todos", {
        id: taskId,
        status: newStatus,
      });
      setTodos((prev) =>
        prev.map((task) =>
          task.id === taskId ? { ...task, status: newStatus } : task
        )
      );
    } catch (error) {
      console.error("Error updating status:", error);
    }
  };
 
  const handleDragEnd = (event) => {
  const { active, over } = event;
 
  console.log("ACTIVE:", active?.id);
  console.log("OVER:", over?.id);
 
  if (!over) {
    console.log("over is null");
    return;
  }
 
  const taskId = Number(active.id);
  const newStatus = over.id;
 
  const task = todos.find((t) => t.id === taskId);
 
  if (task && task.status !== newStatus) {
    updateStatus(taskId, newStatus);
  }
};
 
  const grouped = {
    TODO: todos.filter((t) => t.status === "TODO"),
    IN_PROGRESS: todos.filter((t) => t.status === "IN_PROGRESS"),
    DONE: todos.filter((t) => t.status === "DONE"),
  };
 
  return (
   
    <DndContext collisionDetection={closestCorners} onDragEnd={handleDragEnd}>
      <div className="grid grid-cols-3 gap-6 p-6">
        {Object.keys(grouped).map((status) => (
          <Column
            key={status}
            id={status}
            title={status}
            tasks={grouped[status]}
            updateStatus={updateStatus}
          />
         
        ))}
      </div>
    </DndContext>
   
  );
};
 
export default KanbanBoard;
 