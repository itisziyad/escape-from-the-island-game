public class Weapon extends Item{
    private int attackPower;
    private float criticalChance;
    public Weapon(String name,String description,int value,int attackPower, float criticalChance){
        super(name,description,value);
        this.attackPower = attackPower;
        this.criticalChance = criticalChance;
    }
    public int getAttackPower(){
        return this.attackPower;
    }
    public float getCriticalChance(){
        return this.criticalChance;
    }
}
