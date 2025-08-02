public class Main {
    public static void main(String[] args) {
        BonusMilesService service = new BonusMilesService();

        int price1 = 10000;
        int bonusMiles1 = service.calculate(price1);
        System.out.println("Количество бонусных миль: " + bonusMiles1 );

        int price2 = 22222222;
        int bonusMiles2 = service.calculate(price2);
        System.out.println("Количество бонусных миль: " + bonusMiles2 );

        int price3 = -366;
        int bonusMiles3 = service.calculate(price3);
        System.out.println("Количество бонусных миль: " + bonusMiles3 );
    }
}