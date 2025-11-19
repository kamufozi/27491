package _27491.q5;

public class Entity {
    private int id;
    private String createdDate;
    private String updatedDate;

    public Entity(int id, String createdDate, String updatedDate) {
        if (id <= 0) {
            throw new IllegalArgumentException("ID must be greater than 0.");
        }
        if (createdDate == null || createdDate.isEmpty()) {
            throw new IllegalArgumentException("Created date cannot be empty.");
        }
        if (updatedDate == null || updatedDate.isEmpty()) {
            throw new IllegalArgumentException("Updated date cannot be empty.");
        }

        this.id = id;
        this.createdDate = createdDate;
        this.updatedDate = updatedDate;
    }

    public int getId() { return id; }
    public String getCreatedDate() { return createdDate; }
    public String getUpdatedDate() { return updatedDate; }

    @Override
    public String toString() {
        return "ID: " + id + ", Created: " + createdDate + ", Updated: " + updatedDate;
    }
}
