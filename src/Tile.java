public class Tile {
    private int x;
    private int y;
    private boolean walkable;
    private Entity entity;
    public Tile(int x, int y, boolean walkable, Entity entity) {
        this.x = x;
        this.y = y;
        this.walkable = walkable;
        this.entity = entity;
    }
    public int getX() {
        return x;
    }

    public int getY() {
        return y;
    }

    public boolean isWalkable() {
        return walkable;
    }
    public Entity getEntity() {
        return entity;
    }
    public void setEntity(Entity entity) {
        this.entity = entity;
    }
}
