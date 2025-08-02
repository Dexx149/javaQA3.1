public class BonusMilesService {
    public int calculate(int ticketPrice) {
        int amountPerMile = 20;
        return ticketPrice / amountPerMile;
    }
}