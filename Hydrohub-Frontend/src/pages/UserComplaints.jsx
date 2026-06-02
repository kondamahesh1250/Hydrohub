import { useState } from "react";
import api from "../api/api";
import "../App.css";

function UserComplaints() {
  const [complaint, setComplaint] = useState({
    location: "",
    description: ""
  });
  const userId = localStorage.getItem("userId");

  const submitComplaint = async () => {
    try {
      await api.post(`/complaints/submit/${userId}`, complaint); // userId
      alert("Complaint submitted");
      setComplaint({ location: "", description: "" });
    } catch (err) {
      alert("Error submitting complaint");
    }
  };

  return (
   <div className="container">
      <h3>Submit Complaint</h3>

      <input
        placeholder="Location"
        value={complaint.location}
        onChange={e =>
          setComplaint({ ...complaint, location: e.target.value })
        }
      />

      <textarea
        placeholder="Description"
        value={complaint.description}
        onChange={e =>
          setComplaint({ ...complaint, description: e.target.value })
        }
      />

      <button onClick={submitComplaint}>Submit</button>
    </div>
  );
}

export default UserComplaints;
