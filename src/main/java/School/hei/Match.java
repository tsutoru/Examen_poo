package School.hei;

import java.time.LocalDate;

public class Match {
    private int id;
    private LocalDate date;
    private String lieu;
    private Combattant combattants;

    public Match(int id, Combattant combattants, String lieu, LocalDate date) {
        this.id = id;
        this.combattants = combattants;
        this.lieu = lieu;
        this.date = date;
    }

    public int getId() {
        return id;
    }

    public Combattant getCombattants() {
        return combattants;
    }

    public String getLieu() {
        return lieu;
    }

    public LocalDate getDate() {
        return date;
    }
}
