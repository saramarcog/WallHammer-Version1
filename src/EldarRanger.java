import java.util.Random;

public class EldarRanger extends UnitBase {

    private int precision;
    private static final Random rnd = new Random();

    public EldarRanger(String name, int hp, int precision) {
        super(name, "Aeldari", hp);
        this.precision = precision;
    }

    public int getPrecision() {
        return precision;
    }

    @Override
    public int attack() {
        //20% mas critico si precision alta
        boolean critic= precision>=70 && rnd.nextInt(100)<20;
        return  critic? 22: 10;
    }

    @Override
    public void battleCry() {
        System.out.println(getName() + ": Silent as the void.");
    }
    private int clamp(int v, int min, int max) {
        return Math.max(min, Math.min(max, v));
    }

    @Override
    public String toString() {
        return "EldarRanger{" +
                "precision=" + precision +
                "} " + super.toString();
    }
}
