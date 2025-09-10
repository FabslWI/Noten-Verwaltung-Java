public class Schueler {
    private String name;
    private int note;

    public Schueler(String name, int note) {
        this.name = name;
        this.note = note;
    }

    public String getName() {
        return name;
    }
    public int getNote() {
        return note;
    }

    @Override
    public String toString() {
        return name + "/ Note: " + note;
    }
}
