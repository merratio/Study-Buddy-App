package project.model;

public class Subject{
    private Long id;
    private String Name;
    

    public Subject() {
    }

    public Subject(String name) {
        Name = name;
    }

    public Subject(Long id, String name) {
        this.id = id;
        Name = name;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return Name;
    }

    public void setName(String name) {
        Name = name;
    }

}
