import { useEffect, useState } from "react";
import api from "../api/api";
import UserComplaints from "./UserComplaints";
import "../App.css";

function UserDashboard() {
  const [data, setData] = useState([]);

  useEffect(() => {
    api.get("/water/approved").then((res) => setData(res.data));
  }, []);

  return (
    <div className="container">
      <h2>User Dashboard</h2>

      {data.map((d) => (
        <div className="card" key={d.id}>
          <p>
            <b>Location:</b> {d.location}
          </p>
          <p>
            <b>pH:</b> {d.phLevel}
          </p>
          <p>
            <b>Status:</b> {d.supplyStatus}
          </p>
        </div>
      ))}
      <UserComplaints/>
    </div>
  );
}

export default UserDashboard;
