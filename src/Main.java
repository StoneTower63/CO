
public class Main {
    public static void main(String[] args) {

        System.out.println("Задача 1");
        int age = 8;
        if (age >= 18) {
            System.out.println("Если возраст человека равен " + age + " он совершеннолетний");
        } else {
            System.out.println("Если возраст человека равен " + age + " он не достиг совершеннолетия, нужно немного подождать");
        }
        System.out.println("Задача 2");
        int temperature = 8;
        if (temperature <= 5) {
            System.out.println("На улице " + temperature + " градусов, нужно надеть шапку");
        } else {
            System.out.println("На улице " + temperature + " градусов, можно идти без шапки");
        }
        System.out.println("Задача 3");
        int speed = 8;
        if (speed > 60) {
            System.out.println("Если скорость " + speed + ", то придется заплатить штраф");
        } else {
            System.out.println("Если скорость " + speed + ", то можно ездить спокойно");
        }
        System.out.println("Задача 4");
        int years = 8;
        if (years >= 2 && years <= 6) {
            System.out.println("Если возраст человека равен " + years + ", то ему нужно ходить в детский сад");
        } else if (years >= 7 && years <= 17) {
            System.out.println("Если возраст человека равен " + years + ", то ему нужно ходить в школу");
        } else if (years >= 18 && years <= 24) {
            System.out.println("Если возраст человека равен " + years + ", то ему нужно ходить в университет");
        } else if (years > 24) {
            System.out.println("Если возраст человека равен " + years + ", то ему нужно ходить на работу");
        }
        System.out.println("Задача 5");
        int shildsAge = 8;
        if (shildsAge < 5) {
            System.out.println("Если возраст ребенка равен " + shildsAge + ", то ему нельзя кататься на аттракционе");
        } else if (shildsAge >= 5 && shildsAge <= 14) {
            System.out.println("Если возраст ребенка равен " + shildsAge + ", то ему можно кататься в сопровождении взрослого");
        } else if (shildsAge > 14) {
            System.out.println("Если возраст ребенка равен " + shildsAge + ", то ему можно кататься без сопровождения взрослого");
        }
        System.out.println("Задача 6");
        int tiket = 8;
        int totalNumberOfSeatsInTheCarriage = 120;
        int seating = 60;
        int standingRoom = totalNumberOfSeatsInTheCarriage - seating;
        if (tiket <= 60) {
            System.out.println("В вагоне есть сидячие и стоячие места");
        } else if (tiket > 60 && tiket <= 120) {
            System.out.println("В вагоне остались только стоячие места");
        } else if (tiket > 120) {
            System.out.println("В вагоне нет свободных мест");
        }
        System.out.println("Задача 7");
        int one = 800;
        int two = 80;
        int three = 8;
        if (one > two && one > three) {
            System.out.println("Большее число " + one);
        } else if (two > one && two > three) {
            System.out.println("Большее число " + two);
        } else if (three > one && three > two) {
            System.out.println("Большее число " + three);
        }
    }
}