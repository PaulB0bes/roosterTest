package org.rosterleague.entities;

import java.io.Serial;
import java.io.Serializable;
import java.util.Collection;
import java.util.List;
import java.util.stream.Collectors;
import java.util.List;
public class Player implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;
    public static String position;
    public static String name;
    public static String teams;
    public static String salary;
    public static String id;


    private  int age;
    private  List<String> addresses;

    public Player(String name, int age, List<String> addresses) {
        this.name = name;
        this.age = age;
        this.addresses = addresses;
    }

    public String getName() {
        return name;
    }

    public int getAge() {
        return age;
    }

    public List<String> getAddresses() {
        return addresses;
    }

    private String formatSortedAddresses() {
        return addresses.stream()
                .sorted()
                .map(addr -> "" + addr + "")
                .collect(Collectors.joining(" ", "{", "}"));
    }

    @Override
    public String toString() {
        return "Player{" +
                "name='" + name + '\'' +", age=" + age +", addresses=" + formatSortedAddresses() + '}';
    }

    public Collection<Team> getTeams() {
        return List.of();
    }

    public void dropTeam(Team team) {
    }

    public String getPosition() {
        return "positon";
    }

    public String getId() {
        return "id";
    }


    public class PlayerTest {

        public static void main(String[] args) {

            Player lakshmeSingh = new Player(
                    "L Singh",
                    28,
                    List.of("NewDelhi","London","NeYork")
            );

            Player marielaPrieto = new Player(
                    "M Prieto",
                    25,
                    List.of("Rome", "Paris")
            );

            Player sorenJohannsen = new Player(
                    "S Johannsen",
                    30,
                    List.of("Oslo", "Stockholm")
            );

            Player andreGerson = new Player(
                    "A G ",
                    27,
                    List.of("Copen", "Riga")
            );

            Player zoriaLepsius = new Player(
                    "Zoria Lepsius",
                    24,
                    List.of("Vilnius")
            );

            Player hobieJackson = new Player(
                    "Hobie Jackson",
                    29,
                    List.of("Londra")
            );

            Player melindaKendall = new Player(
                    "Melinda Kendall",
                    26,
                    List.of("Dublin", "Limerick")
            );

            Player constanceAdams = new Player(
                    "Constance Adams",
                    31,
                    List.of("Manchester","London")
            );

            System.out.println(lakshmeSingh);
              System.out.println(marielaPrieto);
             System.out.println(sorenJohannsen);
             System.out.println(andreGerson);
            System.out.println(zoriaLepsius);
            System.out.println(hobieJackson);
             System.out.println(melindaKendall);
            System.out.println(constanceAdams);
        }
    }


    public void addTeam(Team team) {
    }

    
}
