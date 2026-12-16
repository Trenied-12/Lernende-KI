package artifical_intelligence;

public enum Player {
    HUMAN("HUMAN"),
    AI("AI"),
    ALGORITHM("ALGORITHM");

    private String label;
    
    Player(String label) {
        this.label = label;
    }
    
    public String getLabel() {
        return label;
    }
}