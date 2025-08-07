package School.hei;

import java.time.LocalDate;

public class LesMatchsPourUnTitre extends Match {
    private int SommeDesPoints1;
    private int SommeDesPoints2;
    private int NombreDePoints1;
    private int NombreDePoints2;
    private int NombreDePointsGagner1;
    private int NombreDePointsGagner2;
    private String titre;

    public LesMatchsPourUnTitre(int id, Combattant combattants, String lieu, LocalDate date, int sommeDesPoints1, String titre, int sommeDesPoints2) {
        super(id, combattants, lieu, date);
        SommeDesPoints1 = sommeDesPoints1;
        this.titre = titre;
        SommeDesPoints2 = sommeDesPoints2;
    }

    public void Finish(){
        if (SommeDesPoints1 == SommeDesPoints2){
            System.out.println("Egaliter");
        }
        if (SommeDesPoints1 > SommeDesPoints2){
            System.out.println("le combattant1 a gagner");

        }
        if (SommeDesPoints2 > SommeDesPoints1){
            System.out.println("le combattant2 a gagner");

        }
    }
}
