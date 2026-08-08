public class Main {
    public static void main(String[] args) {
        GameEngine engine = new GameEngine();

        engine.initialize();

        ConsoleController controller = new ConsoleController(engine);

        controller.startInputLoop();
    }
}
