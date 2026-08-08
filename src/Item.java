public class Item extends Entity{
    private String  description;
    private int value;
    public Item(String name,String description, int value) {
        super(name);
        this.description = description;
        this.value = value;

    }
    public String getDescription() {
        return description;
    }
    public int getValue() {
        return value;
    }
}
