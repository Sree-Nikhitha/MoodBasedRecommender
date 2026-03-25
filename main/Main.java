package main;

import java.util.Scanner;
import dao.UserDAO;
import model.User;

public class Main {

    public static String suggest(String mood, int time) {

        if (mood.equalsIgnoreCase("sad")) {
            if (time < 30)
                return "listen to music";
            else
                return "go for a walk";
        }

        if (mood.equalsIgnoreCase("stressed")) {
            return "try meditation";
        }

        if (mood.equalsIgnoreCase("bored")) {
            return "learn something new";
        }

        return "do exercise";
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        UserDAO dao = new UserDAO();

        while (true) {

            System.out.println("\n1.Add  2.View  3.Exit");
            int ch = sc.nextInt();

            if (ch == 1) {
                sc.nextLine();

                System.out.print("Name: ");
                String name = sc.nextLine();

                System.out.print("Mood: ");
                String mood = sc.nextLine();

                System.out.print("Time: ");
                int time = sc.nextInt();

                String s = suggest(mood, time);

                User u = new User(name, mood, time, s);
                dao.add(u);
            }

            else if (ch == 2) {
                dao.viewAll();
            }

            else {
                break;
            }
        }
    }
}