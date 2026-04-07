function Upload() {
  return (
    <div className="container mt-4" style={{ maxWidth: "500px" }}>
      <h2>Upload Resource</h2>

      <input
        className="form-control mb-2"
        placeholder="Resource Title"
      />

      <input
        className="form-control mb-2"
        placeholder="Category (Textbook / Research / Guide)"
      />

      <textarea
        className="form-control mb-2"
        placeholder="Description"
      ></textarea>

      <input
        type="file"
        className="form-control mb-3"
      />

      <button className="btn btn-primary w-100">Upload</button>
    </div>
  );
}

export default Upload;