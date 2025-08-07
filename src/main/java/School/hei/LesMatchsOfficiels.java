package School.hei;

import java.time.LocalDate;

public class LesMatchsOfficiels extends Match {
    private int NombreDeMatchGagner;
    private int NombreDeMatchPerdue;

    public LesMatchsOfficiels(int id, Combattant combattants,LocalDate date, String lieu,  int nombreDeMatchGagner, int nombreDeMatchPerdue) {
        super(id, combattants , lieu,date );
        NombreDeMatchGagner = nombreDeMatchGagner;
        NombreDeMatchPerdue = nombreDeMatchPerdue;
    }




}
