package model;

public class Timetable {
    private int id;
    private String name;
    private String startDate;
    private String endDate;

    public Timetable() {}

    public Timetable(String name, String startDate, String endDate) {
        this.name = name;
        this.startDate = startDate;
        this.endDate = endDate;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    
    public String getStartDate() { return startDate; }
    public void setStartDate(String startDate) { this.startDate = startDate; }
    
    public String getEndDate() { return endDate; }
    public void setEndDate(String endDate) { this.endDate = endDate; }
}



/*package model;

public class Timetable {
    int id;
    String name;
    String startDate;
    String endDate;

    public String toString() {
        return id + " | " + name + " | " + startDate + " - " + endDate;
    }
}

*/
