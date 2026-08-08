public class Monster extends NPC{
    private int healthPoints;
    private int attackPower;
    private int money;
    public Monster(String name,int healthPoints, int attackPower, int money) {
        super(name);
        this.healthPoints = healthPoints;
        this.attackPower = attackPower;
        this.money = money;

    }
    public int getHealthPoints() {
        return healthPoints;
    }
    public int getAttackPower() {
        return attackPower;
    }
    public int getMoney() {
        return money;
    }
    public void setHealthPoints(int healthPoints) {
        this.healthPoints = healthPoints;
    }
}
