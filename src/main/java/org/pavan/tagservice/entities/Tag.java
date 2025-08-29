package org.pavan.tagservice.entities;

public class Tag {

    private int id;
    private String name;
    private String description;
    private String color;
    private long createdTS;
    private long editedTS;

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getColor() {
        return color;
    }

    public void setColor(String color) {
        this.color = color;
    }

    public long getCreatedTS() {
        return createdTS;
    }

    public void setCreatedTS(long createdTS) {
        this.createdTS = createdTS;
    }

    public long getEditedTS() {
        return editedTS;
    }

    public void setEditedTS(long editedTS) {
        this.editedTS = editedTS;
    }

    @Override
    public String toString() {
        return "Tag{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", description='" + description + '\'' +
                ", color='" + color + '\'' +
                ", createdTS=" + createdTS +
                ", editedTS=" + editedTS +
                '}';
    }
}
