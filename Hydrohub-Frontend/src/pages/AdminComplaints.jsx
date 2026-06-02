import { useEffect, useState } from "react";
import api from "../api/api";
import "../App.css";

function AdminComplaints() {
  const [complaints, setComplaints] = useState([]);

  useEffect(() => {
    api.get("/complaints/all")
      .then(res => setComplaints(res.data));
  }, []);

  return (
    <div className="container">

      <h3>All Complaints (Admin)</h3>

      {complaints.map(c => (
        <div key={c.id} className="card">
          <p><b>User:</b> {c.user?.name}</p>
          <p><b>Location:</b> {c.location}</p>
          <p>{c.description}</p>
          <p>Status: {c.status}</p>
        </div>
      ))}
    </div>
  );
}

export default AdminComplaints;
