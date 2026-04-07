function ResourceCard({ title, category, description }) {
  return (
    <div className="card p-3 mb-3 shadow-sm">
      <h5>{title}</h5>
      <p><b>Category:</b> {category}</p>
      <p>{description}</p>
      <button className="btn btn-primary">Download</button>
    </div>
  );
}

export default ResourceCard;