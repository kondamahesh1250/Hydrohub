import { useState } from "react";
import api from "../api/api";
import { useNavigate } from "react-router-dom";
import "../App.css";

function Login() {
  const [email, setEmail] = useState("");
  const [password, setPassword] = useState("");
  const navigate = useNavigate();

  const login = async () => {
  try {
    const res = await api.post("/auth/login", { email, password });

    localStorage.setItem("userId", res.data.id);
    localStorage.setItem("role", res.data.role);

    if (res.data.role === "ADMIN") navigate("/admin");
    else if (res.data.role === "USER") navigate("/user");
    else navigate("/authority");

  } catch {
    alert("Invalid credentials");
  }
};

  return (
   <div className="container">
      <h2>Login</h2>
      <input placeholder="Email" onChange={e => setEmail(e.target.value)} />
      <input type="password" placeholder="Password"
             onChange={e => setPassword(e.target.value)} />
      <button onClick={login}>Login</button>
    </div>
  );
}

export default Login;
