public class Exercise {
    public static void main(String[] args) {
        Machine fan = new Fan("Fan");
        Machine washer = new WashingMachine("Washing Machine");

        System.out.println(fan.start());
        System.out.println(washer.start());
    }
}