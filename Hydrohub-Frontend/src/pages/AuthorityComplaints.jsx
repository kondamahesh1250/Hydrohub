import { useEffect, useState } from "react";
import api from "../api/api";
import "../App.css";

function AuthorityComplaints() {
  const [complaints, setComplaints] = useState([]);

  useEffect(() => {
    api.get("/complaints/all")
      .then(res => setComplaints(res.data));
  }, []);

  const updateStatus = async (id, status) => {
    await api.put(`/complaints/${id}/status/${status}`);
    alert("Status updated");
    window.location.reload();
  };

  return (
   <div className="container">

      <h3>Complaints (Authority)</h3>

      {complaints.map(c => (
        <div key={c.id} className="card">
          <p><b>Location:</b> {c.location}</p>
          <p>{c.description}</p>
          <p>Status: {c.status}</p>

          <button onClick={() => updateStatus(c.id, "IN_PROGRESS")}>
            In Progress
          </button>

          <button onClick={() => updateStatus(c.id, "RESOLVED")}>
            Resolved
          </button>
        </div>
      ))}
    </div>
  );
}

export default AuthorityComplaints;
