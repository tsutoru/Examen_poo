package School.hei;

import java.time.LocalDate;

public class LesMatchsOfficiels extends Match {
    private int SommeDesPoints1;
    private int SommeDesPoints2;
    private int NombreDePoints1;
    private int NombreDePoints2;
    private int NombreDePointsGagner1;
    private int NombreDePointsGagner2;

    public LesMatchsOfficiels(int id, Combattant combattants, String lieu, LocalDate date, int sommeDesPoints1, int nombreDePointsGagner1, int nombreDePointsGagner2) {
        super(id, combattants, lieu, date);
        SommeDesPoints1 = sommeDesPoints1;
        NombreDePointsGagner1 = nombreDePointsGagner1;
        NombreDePointsGagner2 = nombreDePointsGagner2;
    }

    public void finish(){
        SommeDesPoints1 = NombreDePointsGagner1 +NombreDePoints1;
        SommeDesPoints2 = NombreDePoints2 + NombreDePointsGagner2;


    }


}
