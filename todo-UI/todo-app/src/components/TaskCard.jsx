import { useDraggable } from "@dnd-kit/core";
import { CSS } from "@dnd-kit/utilities";
 
const TaskCard = ({ task }) => {
  const { attributes, listeners, setNodeRef, transform } = useDraggable({
    id: task.id.toString(),   
  });
 
  const style = {
    transform: CSS.Translate.toString(transform),
  };
 
  return (
    <div
      ref={setNodeRef}
      style={style}
      {...listeners}
      {...attributes}
      className="bg-white p-4 rounded-lg shadow mb-3 cursor-grab active:cursor-grabbing"
    >
      <h3 className="font-semibold">{task.title}</h3>
      <p className="text-sm text-gray-600">{task.description}</p>
    </div>
  );
};
 
export default TaskCard;