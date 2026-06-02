import { useEffect, useState } from "react";
import api from "../api/api";
import AdminComplaints from "./AdminComplaints";
import "../App.css";

function AdminDashboard() {
  const [pending, setPending] = useState([]);

  useEffect(() => {
    api.get("/water/pending")
      .then(res => setPending(res.data));
  }, []);

  const approve = async (id) => {
    await api.put(`/water/approve/${id}`);
    alert("Approved");
    window.location.reload();
  };

  return (
    <div className="container">
      <h2>Admin Dashboard</h2>
      {pending.map(d => (
        <div key={d.id}>
          <p>{d.location}</p>
          <button onClick={() => approve(d.id)}>Approve</button>
        </div>
      ))}
      <AdminComplaints />
    </div>
  );
}

export default AdminDashboard;
