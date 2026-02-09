import java.util.Objects;

public abstract class UnitBase implements Combatant{
    private String name;
    private String faction;
    private int hp;

    public UnitBase(String name, String faction, int hp) {
        this.name = name;
        this.faction = faction;
        this.hp = Math.max(0, hp);
    }

    public String getName() {
        return name;
    }
    public String getFaction() {
        return faction;
    }
    public void setHp(int hp) {
        this.hp = Math.max(0, hp);
    }

    public void receiveDamage(int damage) {
        if (damage<0) damage = 0;
        setHp(this.hp - damage);
    }

    @Override
    public boolean isAlive() {
        return hp>0;
    }

    @Override
    public boolean equals(Object o) {
        if (!(o instanceof UnitBase unitBase)) return false;
        return hp == unitBase.hp && Objects.equals(name, unitBase.name) && Objects.equals(faction, unitBase.faction);
    }

    public int getHp() {
        return hp;
    }

    @Override
    public int hashCode() {
        return Objects.hash(name, faction, hp);
    }

    @Override
    public String toString() {
        return "UnitBase{" +
                "name='" + name + '\'' +
                ", faction='" + faction + '\'' +
                ", hp=" + hp +
                '}';
    }

    public  abstract int attack();

    public  abstract void battleCry();
}
