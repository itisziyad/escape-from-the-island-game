
public class GameEngine {
    private Player player;
    private GameMap map;
    private ConsoleView consoleView;
    private Entity activeEntity;
    private Tile activeTile;

    public void initialize(){
        this.player=new Player("Annie",30,2, 0.1F,0,0);
        this.map=new GameMap(8,8);

        this.consoleView=new ConsoleView(this);
        this.map.setTile(0,1,new Tile(0,1,true,new Weapon("knife",
                "A sharp knife",
                5,3,0.05F)));
        this.map.setTile(0,3,new Tile(0,3,true,new Weapon("gun",
                "A heavy-duty weapon",
                7,4,0.1F)));
        this.map.setTile(2,2,new Tile(2,2,true,new Monster("wolf",
                9,2,5)));
        this.map.setTile(3,3,new Tile(3,3,true,new Monster("rat",
                4,
                1,3)));
        this.map.setTile(1,1,new Tile(1,1,false,null));
        this.map.setTile(1,0,new Tile(1,0,false,null));
        this.map.setTile(0,7,new Tile(0,7,true,new Boss("Freddy",18,
                4,
                10)));
    }
    public GameMap getMap() {
        return map;
    }
    public Player getPlayer() {
        return player;
    }

    public void updatePlayerPosition(int dx,int dy){
        int newX=dx+this.player.getPositionX();
        int newY=dy+this.player.getPositionY();

        Tile targetTile = map.getTile(newX, newY);
        if (targetTile==null || !targetTile.isWalkable()){
            notifyView();
            return;
        }

        Entity entityOnTile = targetTile.getEntity();
        if (entityOnTile!=null){
            this.activeEntity = entityOnTile;
            this.activeTile = targetTile;
        }
        else {
            this.activeEntity = null;
            this.activeTile = null;
            this.player.updatePosition(newX, newY);
        }
        notifyView();
    }
    public Entity getActiveEntity() {
        return activeEntity;
    }

    public void resolveInteraction(String choice){
        Entity entityOnTile = activeEntity;

        if (entityOnTile instanceof Monster monster) {
            if (choice.equals("ATTACK") || choice.equals("POWER") || choice.equals("DEFEND")){
                resolveCombatTurn(monster, choice);
            }
            else if (choice.equals("RUN")) {
                System.out.println("You run away from the " + monster.getName() + ".");
                this.activeEntity = null;
                this.activeTile = null;
            }
        }
        else if (entityOnTile instanceof Item item) {
            if (choice.equals("PICK")){
                Inventory inventory = player.getInventory();
                if (inventory.getItems().size() == inventory.getMaxCapacity()){
                    System.out.println("Inventory full. You cannot pick up this item.");
                    this.activeEntity = null;
                    this.activeTile = null;
                }
                else {
                    inventory.addItem(item);
                    System.out.println("Picked up: " + item.getName());

                    this.activeTile.setEntity(null);
                    this.player.updatePosition(this.activeTile.getX(), this.activeTile.getY());
                    this.activeEntity = null;
                    this.activeTile = null;
                }
            }
            else if (choice.equals("LEAVE")) {
                System.out.println("You leave " + item.getName() + " on the ground.");
                this.player.updatePosition(this.activeTile.getX(), this.activeTile.getY());
                this.activeEntity = null;
                this.activeTile = null;
            }
        }
        notifyView();
    }

    private void resolveCombatTurn(Monster monster, String choice) {
        int damage = calculatePlayerDamage(choice);

        if (choice.equals("DEFEND")) {
            System.out.println("You brace for the next hit.");
        }
        else if (damage == 0) {
            System.out.println("Power strike missed.");
        }
        else {
            monster.setHealthPoints(monster.getHealthPoints() - damage);
            System.out.println("You deal " + damage + " damage to " + monster.getName() + ".");
        }

        if (monster.getHealthPoints() <= 0) {
            finishCombat(monster);
            return;
        }

        int incomingDamage = calculateIncomingDamage(monster, choice);
        this.player.updateHealth(this.player.getHealthPoints() - incomingDamage);
        System.out.println(monster.getName() + " hits back for " + incomingDamage + " damage.");

        if (this.player.getHealthPoints() <= 0){
            System.out.println("You died.");
            System.exit(0);
        }
        System.out.println("Enemy HP: " + monster.getHealthPoints() + " | Player HP: " + player.getHealthPoints());
    }

    private int calculatePlayerDamage(String choice) {
        if (choice.equals("DEFEND")) {
            return 0;
        }
        if (choice.equals("POWER") && Math.random() > 0.65) {
            return 0;
        }

        int damage = player.getAttackPower();
        if (choice.equals("POWER")) {
            damage *= 2;
        }
        else if (Math.random() < player.getCriticalChance()) {
            damage *= 2;
            System.out.println("Critical hit!");
        }
        return damage;
    }

    private int calculateIncomingDamage(Monster monster, String choice) {
        if (choice.equals("DEFEND")) {
            return Math.max(0, monster.getAttackPower() / 2);
        }
        if (choice.equals("POWER")) {
            return monster.getAttackPower() + 1;
        }
        return monster.getAttackPower();
    }

    private void finishCombat(Monster monster) {
        if (monster instanceof Boss){
            System.out.println("Boss defeated. You found the treasure.");
            System.exit(0);
        }
        System.out.println("Monster defeated. You earned " + monster.getMoney() + " coins.");
        this.player.getInventory().addMoney(monster.getMoney());

        this.activeTile.setEntity(null);
        this.player.updatePosition(this.activeTile.getX(), this.activeTile.getY());
        this.activeEntity = null;
        this.activeTile = null;
    }

    public void notifyView(){
        consoleView.display();
    }

    public Item findItemInInventory(String itemName) {
        for (Item o : player.getInventory().getItems()) {
            if (o.getName().equalsIgnoreCase(itemName)) {
                return o;
            }
        }
        return null;
    }

    public boolean dropItem(Item itemToDrop) {
        if (itemToDrop != null) {
            player.getInventory().removeItem(itemToDrop);
            return true;
        }
        return false;
    }

    public ConsoleView getConsoleView() {
        return consoleView;
    }

    public boolean equipWeapon(Item itemToEquip) {
        if (itemToEquip != null && itemToEquip instanceof Weapon weapon) {
            player.updateCombatCapability(weapon);

            player.getInventory().removeItem(itemToEquip);
            return true;
        }
        return false;
    }

}
