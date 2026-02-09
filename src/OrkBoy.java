public class OrkBoy extends  UnitBase{

    private int rage;
    private int waaagh;  //Contador de gritos/energia

    public OrkBoy(String name, int hp, int rage, int waaagh) {
        super(name, "Orks", hp);
        this.rage = rage;
        this.waaagh = waaagh;
    }

    public int getRage() {
        return rage;
    }

    public int getWaaagh() {
        return waaagh;
    }


    public void getAngrier(){
        rage= clamp(rage + 15, 0, 100);
    }
    @Override
    public int attack() {
        // cuanto más rage, más pega
        return 8 + (rage / 20); // 0..5 extra

    }

    public OrkBoy(String name, String faction, int hp) {
        super(name, faction, hp);
    }

    @Override
    public void battleCry() {

        waaagh++;
        System.out.println(getName() + ": WAAAGH!!! (" + waaagh + ")");
        getAngrier();
    }
    private int clamp(int v, int min, int max) {
        return Math.max(min, Math.min(max, v));
    }

    @Override
    public String toString() {
        return "OrkBoy{" +
                "rage=" + rage +
                ", waaagh=" + waaagh +
                "} " + super.toString();
    }
}
