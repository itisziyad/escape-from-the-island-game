public class ConsoleView {

    private GameEngine engine;

    public ConsoleView(GameEngine engine) {
        this.engine = engine;
    }

    public void display() {
        System.out.println("\n=========================================");

        Entity interaction = engine.getActiveEntity();

        if (interaction != null) {
            displayMap();
            displayEntityEvent(interaction);
        } else {
            displayMap();
            displayInventory();
            displayMenu();
        }
    }

    public void displayMap() {
        GameMap map = engine.getMap();
        Player player = engine.getPlayer();

        for (int y = 0; y < 8; y++) {
            for (int x = 0; x < 8; x++) {
                Tile tile = map.getTile(x, y);

                if (player.getPositionX() == x && player.getPositionY() == y) {
                    System.out.print("[P]");
                } else if (!tile.isWalkable()) {
                    System.out.print("[#]");
                } else if (tile.getEntity() != null) {
                    if (tile.getEntity() instanceof Boss){
                        System.out.print("[B]");
                    }
                    else if (tile.getEntity() instanceof Monster) {
                        System.out.print("[M]");
                    } else if (tile.getEntity() instanceof Item) {
                        System.out.print("[I]");
                    }
                } else {
                    System.out.print("[ ]");
                }
            }
            System.out.println();
        }
    }

    public void displayInventory() {
        Inventory inv = engine.getPlayer().getInventory();
        System.out.print("Inventory (" + inv.getItems().size() + "/" + inv.getMaxCapacity() + ") | Coins: " + inv.getMoney() + " : ");

        if (inv.getItems().isEmpty()) {
            System.out.println("Empty");
        } else {
            for (int i = 0; i < inv.getItems().size(); i++) {
                if (i > 0) {
                    System.out.print(" | ");
                }
                System.out.print(inv.getItems().get(i).getName());
            }
            System.out.println();
        }
    }

    public void displayMenu() {
        Player player = engine.getPlayer();
        System.out.println("-----------------------------------------");
        System.out.println("Player: " + player.getName() + " | HP: " + player.getHealthPoints() + " | Attack: " + player.getAttackPower() + " | Critical: " + formatPercent(player.getCriticalChance()));
        System.out.println("Weapon: " + getEquippedWeaponName(player));
        System.out.println("-----------------------------------------");
        System.out.println("AVAILABLE ACTIONS:");
        System.out.println("- Movement: W/Z (up) | S (down) | A/Q (left) | D (right)");
        System.out.println("- Inventory: INSPECT [name] | DROP [name] | EQUIP [name]");
        System.out.println("- Combat: ATTACK | POWER | DEFEND | RUN");
        System.out.println("- Info: STATUS | HELP");
        System.out.println("- Quit: QUIT or EXIT");
        System.out.println("Legend: P=player, #=wall, I=item, M=monster, B=final boss/treasure");
        System.out.print("> ");
    }

    public void displayEntityEvent(Entity entity) {
        System.out.println("-----------------------------------------");
        if (entity instanceof Monster monster) {
            System.out.println("A " + monster.getName() + " blocks the path.");
            System.out.println("Enemy HP: " + monster.getHealthPoints() + " | Enemy attack: " + monster.getAttackPower());
            System.out.println("Choose ATTACK, POWER, DEFEND, or RUN.");
        } else if (entity instanceof Item) {
            System.out.println("You found: " + entity.getName());
            System.out.println("Type PICK or LEAVE.");
        }
        System.out.print("> ");
    }

    public void displayInspection(Item obj, String typedName) {
        System.out.println("\n-----------------------------------------");
        if (obj != null) {
            System.out.println("INSPECTION: " + obj.getName().toUpperCase());
            System.out.println("   Description: " + obj.getDescription());
            System.out.println("   Market value: " + obj.getValue() + " coins");

            if (obj instanceof Weapon weapon) {
                System.out.println("   Power: " + weapon.getAttackPower());
                System.out.println("   Critical chance: " + formatPercent(weapon.getCriticalChance()));
            }
        } else {
            System.out.println("Cannot inspect: no item named '" + typedName + "' in inventory.");
        }
        System.out.println("-----------------------------------------");
    }

    public void displayStatus() {
        Player player = engine.getPlayer();
        Inventory inventory = player.getInventory();

        System.out.println("\n-----------------------------------------");
        System.out.println("STATUS");
        System.out.println("HP: " + player.getHealthPoints());
        System.out.println("Attack: " + player.getAttackPower());
        System.out.println("Critical chance: " + formatPercent(player.getCriticalChance()));
        System.out.println("Weapon: " + getEquippedWeaponName(player));
        System.out.println("Coins: " + inventory.getMoney());
        System.out.println("Inventory slots: " + inventory.getItems().size() + "/" + inventory.getMaxCapacity());
        System.out.println("Position: (" + player.getPositionX() + ", " + player.getPositionY() + ")");
        System.out.println("-----------------------------------------");
    }

    public void displayHelp() {
        System.out.println("\n-----------------------------------------");
        System.out.println("HELP");
        System.out.println("Move with W/Z, S, A/Q, or D.");
        System.out.println("Use PICK or LEAVE when standing next to an item event.");
        System.out.println("Use ATTACK, POWER, DEFEND, or RUN when a monster blocks the path.");
        System.out.println("Use INSPECT [item], EQUIP [item], or DROP [item] to manage inventory.");
        System.out.println("Use STATUS to show player stats.");
        System.out.println("Use QUIT or EXIT to close the game.");
        System.out.println("-----------------------------------------");
        System.out.print("> ");
    }

    public void displayMessage(String message) {
        System.out.println(message);
    }

    private String getEquippedWeaponName(Player player) {
        Weapon weapon = player.getEquippedWeapon();
        if (weapon == null) {
            return "none";
        }
        return weapon.getName();
    }

    private String formatPercent(float value) {
        return String.format("%.1f%%", value * 100);
    }
}
