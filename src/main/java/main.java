public class main {

    public static void main(String[] args) {
        bonusService service = new bonusService();
        long bonus = service.calculate(5000, true);
        System.out.println(bonus);
    }
}
