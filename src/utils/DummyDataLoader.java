package utils;

import model.Sportif;

import java.util.ArrayList;
import java.util.List;

public class DummyDataLoader {

    public static ArrayList<Sportif> loadDummyData() {
        ArrayList<Sportif> sportifs = new ArrayList<>();

        Sportif s1 = new Sportif("Usain Bolt", "Athlétisme", 1986, "Jamaïque", "usain.jpeg");
        Sportif s2 = new Sportif("Serena Williams", "Tennis", 1981, "USA", "serena.jpeg");
        Sportif s3 = new Sportif("Lionel Messi", "Football", 1987, "Argentine", "messi.jpeg");
        Sportif s4 = new Sportif("Neymar Jr", "Football", 1992, "Brésil", "neymar.jpeg");
        Sportif s5 = new Sportif("LeBron James", "Basketball", 1984, "USA", "lebron.jpeg");
        Sportif s6 = new Sportif("Stephen Curry", "Basketball", 1988, "USA", "curry.jpeg");
        Sportif s7 = new Sportif("Michael Phelps", "Natation", 1985, "USA", "phelps.jpeg");
        Sportif s8 = new Sportif("Tiger Woods", "Golf", 1975, "USA", "tiger.jpeg");
        Sportif s9 = new Sportif("Simone Biles", "Gymnastique", 1997, "USA", "biles.jpeg");

        s1.setMotsCles(new ArrayList<>(List.of("JO", "vitesse", "record", "Athlétisme", "Jamaïque", "1986")));
        s2.setMotsCles(new ArrayList<>(List.of("Grand Chelem", "Tennis", "USA", "1981", "championne", "légende")));
        s3.setMotsCles(new ArrayList<>(List.of("Ballon d'Or", "Football", "Argentine", "1987", "Barça", "GOAT")));
        s4.setMotsCles(new ArrayList<>(List.of("dribble", "Football", "Brésil", "1992", "PSG", "talent")));
        s5.setMotsCles(new ArrayList<>(List.of("NBA", "Basketball", "USA", "1984", "MVP", "Cleveland", "Lakers")));
        s6.setMotsCles(new ArrayList<>(List.of("3 points", "Basketball", "USA", "1988", "Golden State", "précision")));
        s7.setMotsCles(new ArrayList<>(List.of("JO", "Natation", "USA", "1985", "médailles", "record")));
        s8.setMotsCles(new ArrayList<>(List.of("Masters", "Golf", "USA", "1975", "PGA", "champion")));
        s9.setMotsCles(new ArrayList<>(List.of("JO", "Gymnastique", "USA", "1997", "acrobaties", "or")));


        sportifs.add(s1);
        sportifs.add(s2);
        sportifs.add(s3);
        sportifs.add(s4);
        sportifs.add(s5);
        sportifs.add(s6);
        sportifs.add(s7);
        sportifs.add(s8);
        sportifs.add(s9);

        return sportifs;
    }
}
