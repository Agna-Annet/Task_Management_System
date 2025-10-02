package model;

public enum Priority {
    HIGH("High", 1),
    MEDIUM("Medium", 2),
    LOW("Low", 3);
    
    private final String displayName;
    private final int value;
    
    Priority(String displayName, int value) {
        this.displayName = displayName;
        this.value = value;
    }
    
    public String getDisplayName() {
        return displayName;
    }
    
    public int getValue() {
        return value;
    }
    
    @Override
    public String toString() {
        return displayName;
    }
}


/*package model;

public enum Priority {
    HIGH,
    MEDIUM,
    LOW
}
*/
