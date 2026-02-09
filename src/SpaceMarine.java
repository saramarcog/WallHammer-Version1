

public class SpaceMarine extends UnitBase{

    private String chapter; // Ultramarines, Blood Angels...

    private int armor;

    public SpaceMarine(String name, int hp, String chapter, int armor) {
        super(name, "Imperium", hp);
        this.chapter = chapter;
        this.armor = clamp(armor, 0, 100);
    }

    public String getChapter() {
        return chapter;
    }

    public void setChapter(String chapter) {
        this.chapter = chapter;
    }

    public int getArmor() {
        return armor;
    }

    public void setArmor(int armor) {
        this.armor = armor;
    }

    @Override
    public int attack() {
        // daño base + pequeño bonus por armadura alta (ejemplo simple)
        return 12 + (armor >= 70 ? 3 : 0);
    }

    @Override
    public void battleCry() {
        System.out.println(getName()+ " ( "+ chapter+ " ): For the Emperor!");
    }

    public void bolterBurst(){
        System.out.println(getName()+ "dispara una ráfaga de bólter!!");
    }

    private int clamp(int v, int min, int max){
        return Math.max(min, Math.min(max, v));
    }

    @Override
    public String toString() {
        return "SpaceMarine{" +
                "chapter='" + chapter + '\'' +
                ", armor=" + armor +
                "} " + super.toString();
    }
}
