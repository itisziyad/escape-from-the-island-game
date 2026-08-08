public class GameMap {
    private final int width;
    private final int height;
    private Tile[][] map;
    public GameMap(int width, int height) {
        this.width = width;
        this.height = height;
        map = new Tile[height][width];
        for (int y = 0; y < height; y++) {
            for (int x = 0; x < width; x++) {
                map[y][x] = new Tile(y,x,true,null);
            }
        }
    }
    public Tile getTile(int x, int y) {
        if (x < 0 || x >= width || y < 0 || y >= height) {
            return null;
        }
        return map[y][x];
    }
    public void setTile(int x, int y, Tile tile) {
        if (x < 0 || x >= width || y < 0 || y >= height) {
            return;
        }
        this.map[y][x] = tile;
    }
    public Tile[][] getMap() {
        return map;
    }
}
