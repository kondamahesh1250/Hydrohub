import { Link, useNavigate } from "react-router-dom";

function Navbar() {
  const navigate = useNavigate();

  const role = localStorage.getItem("role");
  const userId = localStorage.getItem("userId");

  const logout = () => {
    localStorage.clear();
    navigate("/");
  };

  return (
    <div style={styles.nav}>
      <h3 style={styles.logo}>Hydrohub</h3>

      <div>
        {role === "ADMIN" && <span>Admin Panel</span>}
        {role === "USER" && <span>User Panel</span>}
        {role === "AUTHORITY" && <span>Authority Panel</span>}

       {role && userId ? 
        <button style={styles.btn} onClick={logout}>
          Logout
        </button>
        : <>
        <div style={styles.auth}>
        <Link to="/login" style={styles.btn}>Login</Link>
        <Link to="/register" style={styles.btn}>Register</Link>
        </div>
        </>
        }
      </div>
    </div>
  );
}

const styles = {
  nav: {
    display: "flex",
    justifyContent: "space-between",
    padding: "10px",
    background: "#1e90ff",
    color: "white",
  },
  logo: { margin: 0,color:"white" },
  btn: {
    marginLeft: "15px",
    padding: "5px 10px",
    cursor: "pointer",
    color:"white",
    textDecoration:"none",
    listStyle:"none"
  },
  auth:{
    display:"flex",
  }
};

export default Navbar;
