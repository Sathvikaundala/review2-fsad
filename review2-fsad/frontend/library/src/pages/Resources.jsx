import ResourceCard from "../components/ResourceCard";

function Resources() {
  return (
    <div className="container mt-4">
      <h2 className="mb-4">Available Resources</h2>

      <ResourceCard
        title="DBMS Notes"
        category="Textbook"
        description="Complete database management system notes"
      />

      <ResourceCard
        title="Machine Learning Paper"
        category="Research Paper"
        description="Overview of modern ML techniques"
      />

      <ResourceCard
        title="Operating Systems Guide"
        category="Study Guide"
        description="Processes, memory, and scheduling explained"
      />
    </div>
  );
}

export default Resources;