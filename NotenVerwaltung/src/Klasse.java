import java.util.ArrayList;

public class Klasse {

    private String bezeichnung;
    private ArrayList<Schueler> schuelerliste;

    public Klasse(String bezeichnung) {
        this.bezeichnung = bezeichnung;
        this.schuelerliste = new ArrayList<>();
    }

    public void addSchueler(Schueler s) {
        schuelerliste.add(s);
        System.out.println("Schüler hinzugefügt: " + s.getName());
    }

    public void showSchueler(){
        if(schuelerliste.isEmpty()){
            System.out.println("Keine Schüler vorhanden");
        } else {
            System.out.println("Schülerliste " + bezeichnung);
            for (Schueler s : schuelerliste) {
                System.out.println(s);
            }
        }
    }

    public double getDurchschnitt() {
        if  (schuelerliste.isEmpty()) {
            return 0.0;
        }
        int sum = 0;
        for (Schueler s : schuelerliste) {
            sum += s.getNote();
        }
        return (double) sum / this.schuelerliste.size();
    }
}
