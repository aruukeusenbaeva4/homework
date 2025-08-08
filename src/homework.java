import java.util.Random;

public class homework {
    public static void main(String[] args) {

        System.out.println(permission(generateRandomAge(), 30));
        System.out.println(permission(generateRandomAge(), 15));
        System.out.println(permission(generateRandomAge(), 20));
        System.out.println(permission(generateRandomAge(), -15));
        System.out.println(permission(generateRandomAge(), -5));
    }

    public static int generateRandomAge() {
        Random random = new Random();
        return random.nextInt(101);
    }

    public static String permission(int age, int temperature) {
        System.out.println("Age: " + age + ", Temperature: " + temperature);

        if (age >= 20 && age <= 45 && temperature >= -20 && temperature <= 30) {
            return "You can go for a walk";
        } else if (age < 20 && temperature >= 0 && temperature <= 28) {
            return "You can go for a walk";
        } else if (age > 45 && temperature >= -10 && temperature <= 25) {
            return "You can go for a walk";
        } else {
            return "Stay at home";
        }
    }
}


