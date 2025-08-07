package School.hei;

import java.time.LocalDate;

public class LesMacthsAmicaux extends Match {

    public LesMacthsAmicaux(int id, LocalDate date, String lieu, Combattant combattants) {
        super(id, combattants, lieu, date);
    }

    public void finish(){
        System.out.println("LesMacthsAmicaux finish");
    }

}
