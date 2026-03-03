import { useDroppable } from "@dnd-kit/core";
import TaskCard from "./TaskCard";
 
const Column = ({ id, title, tasks }) => {
  const { setNodeRef } = useDroppable({ id });
 
  return (
    <div
      ref={setNodeRef}
      className="bg-gray-100 p-4 rounded-xl min-h-[450px]"
    >
      <h2 className="font-bold text-lg mb-4">{title}</h2>
      {tasks.map((task) => (
        <TaskCard key={task.id} task={task} />
      ))}
    </div>
  );
};
 
export default Column;