package hollowshift.ai;

// Global sound event
public record Noise(double x, double y, double radius, boolean fromPlayer, boolean machine) {
    public Noise(double x, double y, double radius, boolean fromPlayer) {
        this(x, y, radius, fromPlayer, false);
    }
    
    // Loudness variable
    public boolean loud() {
        return fromPlayer ? machine && radius >= 340 : radius >= 220;
    }
    
    // Machine noise
    public static Noise machine(double x, double y, double radius) {
        return new Noise(x, y, radius, true, true);
    }

}
