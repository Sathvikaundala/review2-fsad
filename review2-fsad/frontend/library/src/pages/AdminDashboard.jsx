import { Link } from "react-router-dom";

function AdminDashboard() {
  return (
    <div className="container mt-4">
      <h2>Admin Dashboard</h2>
      <p>Manage educational resources</p>

      <Link to="/upload" className="btn btn-primary">
        Upload New Resource
      </Link>
    </div>
  );
}

export default AdminDashboard;