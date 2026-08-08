import java.util.Scanner;

public class ConsoleController {

    private GameEngine engine;
    private Scanner scanner;

    public ConsoleController(GameEngine engine) {
        this.engine = engine;
        this.scanner = new Scanner(System.in);
    }

    public void startInputLoop() {
        engine.notifyView();

        while (scanner.hasNextLine()) {
            String command = scanner.nextLine().toUpperCase();
            interpretCommand(command);
        }
    }

    public void interpretCommand(String command) {
        if (command.equals("QUIT") || command.equals("EXIT")) {
            System.out.println("Game closed.");
            System.exit(0);
        }
        if (command.equals("HELP")) {
            engine.getConsoleView().displayHelp();
            return;
        }
        if (command.equals("STATUS")) {
            engine.getConsoleView().displayStatus();
            engine.getConsoleView().displayMenu();
            return;
        }

        Entity interaction = engine.getActiveEntity();

        if (interaction != null) {
            if (interaction instanceof Monster) {
                if (command.equals("ATTACK") || command.equals("POWER") || command.equals("DEFEND") || command.equals("RUN")) {
                    engine.resolveInteraction(command);
                } else {
                    System.out.println("Invalid command. Type ATTACK, POWER, DEFEND, or RUN.");
                }
            }
            else if (interaction instanceof Item) {
                if (command.equals("PICK") || command.equals("LEAVE")) {
                    engine.resolveInteraction(command);
                } else {
                    System.out.println("Invalid command. Type PICK or LEAVE.");
                }
            }
        }
        else {
            if (command.startsWith("INSPECT ")) {
                String itemName = command.substring(8).trim();
                Item obj = engine.findItemInInventory(itemName);
                engine.getConsoleView().displayInspection(obj, itemName);
                engine.getConsoleView().displayMenu();
            }
            else if (command.startsWith("DROP ")) {
                String itemName = command.substring(5).trim();
                Item obj = engine.findItemInInventory(itemName);

                if (engine.dropItem(obj)) {
                    engine.getConsoleView().displayMessage("\nDropped: " + obj.getName());
                } else {
                    engine.getConsoleView().displayMessage("\nNo item named '" + itemName + "' in inventory.");
                }
                engine.notifyView();
            }
            else if (command.startsWith("EQUIP ")) {
                String itemName = command.substring(6).trim();
                Item obj = engine.findItemInInventory(itemName);

                if (obj == null) {
                    engine.getConsoleView().displayMessage("\nNo item named '" + itemName + "' in inventory.");
                }
                else if (engine.equipWeapon(obj)) {
                    engine.getConsoleView().displayMessage("\nEquipped: " + obj.getName() + ". Combat stats increased.");
                }
                else {
                    engine.getConsoleView().displayMessage("\nCannot equip '" + obj.getName() + "'. It is not a weapon.");
                }
                engine.notifyView();
            }
            else {
                switch (command) {
                    case "W": engine.updatePlayerPosition(0, -1); break;
                    case "Z": engine.updatePlayerPosition(0, -1); break;
                    case "S": engine.updatePlayerPosition(0, 1); break;
                    case "A": engine.updatePlayerPosition(-1, 0); break;
                    case "Q": engine.updatePlayerPosition(-1, 0); break;
                    case "D": engine.updatePlayerPosition(1, 0); break;
                    default: System.out.println("Invalid command. Type HELP to see available commands.");
                }
            }
        }
    }
}
