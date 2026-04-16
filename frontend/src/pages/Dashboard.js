import { useEffect, useState } from "react";
import API from "../api";
import { useNavigate } from "react-router-dom";

export default function Dashboard() {
  const [tasks, setTasks] = useState([]);
  const [task, setTask] = useState({ title: "", description: "" });

  const navigate = useNavigate();


  useEffect(() => {
    const token = localStorage.getItem("token");

    if (!token) {
      navigate("/");
    }
  }, []);


  const fetchTasks = async () => {
    const res = await API.get("/tasks");
    setTasks(res.data);
  };

  useEffect(() => {
    fetchTasks();
  }, []);


  const createTask = async () => {
    await API.post("/tasks", task);
    setTask({ title: "", description: "" }); // optional reset
    fetchTasks();
  };


  const deleteTask = async (id) => {
    await API.delete(`/tasks/${id}`);
    fetchTasks();
  };

  // 🚪 Logout
  const logout = () => {
    localStorage.removeItem("token");
    navigate("/");
  };

  return (
    <div style={{ padding: "30px" }}>
      <h2>Dashboard</h2>

      <button onClick={logout} style={{ width: "120px", marginBottom: "20px" }}>
        Logout
      </button>

      <div style={{ marginBottom: "20px" }}>
        <input
          placeholder="Title"
          onChange={e => setTask({ ...task, title: e.target.value })}
        />
        <input
          placeholder="Description"
          onChange={e => setTask({ ...task, description: e.target.value })}
        />
        <button onClick={createTask}>Add Task</button>
      </div>

      <div>
        {tasks.map(t => (
          <div
            key={t.id}
            style={{
              background: "white",
              padding: "15px",
              marginBottom: "10px",
              borderRadius: "8px",
              boxShadow: "0 2px 10px rgba(0,0,0,0.1)"
            }}
          >
            <strong>{t.title}</strong>
            <p>{t.description}</p>
            <button onClick={() => deleteTask(t.id)}>Delete</button>
          </div>
        ))}
      </div>
    </div>
  );
}