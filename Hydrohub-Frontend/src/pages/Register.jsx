import { useState } from "react";
import api from "../api/api";
import { useNavigate } from "react-router-dom";
import "../App.css";

function Register() {
  const [form, setForm] = useState({
    name: "",
    email: "",
    password: "",
    role: "USER"
  });

  const navigate = useNavigate();

  const register = async () => {
    await api.post("/auth/register", form);
    alert("Registered successfully");
    navigate("/");
  };

  return (
  <div className="container">
      <h2>Register</h2>
      <input placeholder="Name"
        onChange={e => setForm({...form, name: e.target.value})} />
      <input placeholder="Email"
        onChange={e => setForm({...form, email: e.target.value})} />
      <input type="password" placeholder="Password"
        onChange={e => setForm({...form, password: e.target.value})} />

      <select onChange={e => setForm({...form, role: e.target.value})}>
        <option value="USER">User</option>
        <option value="AUTHORITY">Authority</option>
      </select>

      <button onClick={register}>Register</button>
    </div>
  );
}

export default Register;
