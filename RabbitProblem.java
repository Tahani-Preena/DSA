public class RabbitProblem {

    public static void main(String[] args) {

        int rabbits = 2;

        System.out.println("Rabbit Population:");

        for (int month = 1; month <= 9; month++) {
            System.out.println("Month " + month + ": " + rabbits);
            rabbits = rabbits * 2;
        }
    }
}
