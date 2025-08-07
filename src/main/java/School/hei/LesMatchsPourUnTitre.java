package School.hei;

import java.time.LocalDate;

public class LesMatchsPourUnTitre extends Match {
    private int NombreDeVictoire;
    private int NombreDeDefaites;

    public LesMatchsPourUnTitre(int id, Combattant combattants, String lieu, LocalDate date, int nombreDeVictoire, int nombreDeDefaites) {
        super(id, combattants, lieu, date);
        NombreDeVictoire = nombreDeVictoire;
        NombreDeDefaites = nombreDeDefaites;
    }


}
