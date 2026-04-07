function Home() {
  return (
    <div className="container mt-5 text-center">
      <h1 className="mb-3">Educational Resource Library</h1>
      <p className="text-muted">
        Access textbooks, research papers, and study guides easily
      </p>

      <input
        type="text"
        className="form-control mt-4"
        placeholder="Search resources..."
      />
    </div>
  );
}

export default Home;