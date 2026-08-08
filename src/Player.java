public class Player {
    private String name;
    private int healthPoints;
    private int baseAttackPower;
    private float baseCriticalChance;
    private int attackPower;
    private float criticalChance;
    private int xPos;
    private int yPos;
    private Inventory inventory;
    private Weapon equippedWeapon;

    public Player(String name, int healthPoints, int attackPower, float criticalChance, int xPos, int yPos) {
        this.name = name;
        this.healthPoints = healthPoints;
        this.baseAttackPower = attackPower;
        this.baseCriticalChance = criticalChance;
        this.attackPower = attackPower;
        this.criticalChance = criticalChance;
        this.xPos = xPos;
        this.yPos = yPos;
        inventory = new Inventory(0,10);
    }
    public String getName() {
        return name;
    }
    public void setName(String name) {
        this.name = name;
    }
    public int getHealthPoints() {
        return healthPoints;
    }
    public void updateHealth(int healthPoints) {
        this.healthPoints = healthPoints;
    }
    public int getAttackPower() {
        return attackPower;
    }
    public int getPositionX(){
        return this.xPos;
    }
    public int getPositionY(){
        return this.yPos;
    }
    public void updatePosition(int x,int y){
        this.xPos = x;
        this.yPos = y;
    }
    public float getCriticalChance() {
        return criticalChance;
    }
    public Inventory getInventory() {
        return inventory;
    }
    public Weapon getEquippedWeapon() {
        return equippedWeapon;
    }
    public void addItem(Item item){
        this.inventory.getItems().add(item);
    }
    public void removeItem(Item item){
        this.inventory.getItems().remove(item);
    }
    public void updateCombatCapability(Weapon weapon){
        this.equippedWeapon = weapon;
        this.attackPower = this.baseAttackPower + weapon.getAttackPower();
        this.criticalChance = this.baseCriticalChance + weapon.getCriticalChance();
    }
}
