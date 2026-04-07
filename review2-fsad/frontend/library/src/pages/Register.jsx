import { useState } from "react";
import { useNavigate } from "react-router-dom";

function Register() {
  const [email, setEmail] = useState("");
  const [password, setPassword] = useState("");
  const navigate = useNavigate();

  const handleRegister = () => {
    if (!email.includes("@")) {
      alert("Invalid email address");
      return;
    }

    if (password.length < 4) {
      alert("Password must be at least 4 characters");
      return;
    }

    // 🔹 Get existing users OR empty array
    const existingUsers =
      JSON.parse(localStorage.getItem("registeredUsers")) || [];

    // 🔹 Check if email already exists
    const userExists = existingUsers.some(
      (user) => user.email === email
    );

    if (userExists) {
      alert("User already registered. Please login.");
      navigate("/login");
      return;
    }

    // 🔹 Add new user
    const newUser = { email, password };
    existingUsers.push(newUser);

    // 🔹 Save back to localStorage
    localStorage.setItem(
      "registeredUsers",
      JSON.stringify(existingUsers)
    );

    alert("Registration successful! Please login.");
    navigate("/login");
  };

  return (
    <div className="container mt-5" style={{ maxWidth: "400px" }}>
      <h2 className="text-center mb-3">Register</h2>

      <input
        type="email"
        className="form-control mb-2"
        placeholder="Email"
        value={email}
        onChange={(e) => setEmail(e.target.value)}
      />

      <input
        type="password"
        className="form-control mb-3"
        placeholder="Password"
        value={password}
        onChange={(e) => setPassword(e.target.value)}
      />

      <button className="btn btn-primary w-100" onClick={handleRegister}>
        Register
      </button>
    </div>
  );
}

export default Register;