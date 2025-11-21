// FilePacket.java
public class FilePacket {
    private final String line;
    private final boolean isPoisonPill;

    // Constructor for normal data
    public FilePacket(String line) {
        this.line = line;
        this.isPoisonPill = false;
    }

    // Constructor for the Poison Pill (pass true)
    public FilePacket(boolean isPoisonPill) {
        this.line = null;
        this.isPoisonPill = isPoisonPill;
    }

    public String getLine() {
        return line;
    }

    public boolean isPoisonPill() {
        return isPoisonPill;
    }
}