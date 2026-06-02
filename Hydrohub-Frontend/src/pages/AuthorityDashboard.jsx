import { useState } from "react";
import api from "../api/api";
import AuthorityComplaints from "./AuthorityComplaints";
import "../App.css";

function AuthorityDashboard() {
  const [data, setData] = useState({
    location: "",
    phLevel: "",
    turbidity: "",
    supplyStatus: "",
  });
  const userId = localStorage.getItem("userId");

  const submit = async () => {
    await api.post(`/water/add/${userId}`, data); // authorityId
    alert("Submitted for approval");
  };

  return (
    <div className="container">
      <h2>Authority Dashboard</h2>

      <input
        placeholder="Location"
        onChange={(e) => setData({ ...data, location: e.target.value })}
      />

      <input
        placeholder="pH Level"
        onChange={(e) => setData({ ...data, phLevel: e.target.value })}
      />

      <input
        placeholder="Turbidity"
        onChange={(e) => setData({ ...data, turbidity: e.target.value })}
      />

      <input
        placeholder="Supply Status"
        onChange={(e) => setData({ ...data, supplyStatus: e.target.value })}
      />

      <button onClick={submit}>Upload</button>
      <AuthorityComplaints />
    </div>
  );
}

export default AuthorityDashboard;
