import java.util.ArrayList;

public class Inventory {
    private int money;
    private int maxCapacity;
    private ArrayList<Item> items;
    public Inventory(int money, int maxCapacity){
        this.money = money;
        this.maxCapacity = maxCapacity;
        this.items = new ArrayList<>(maxCapacity);
    }
    public ArrayList<Item> getItems(){
        return this.items;
    }
    public void addItem(Item item){
        this.items.add(item);
    }
    public void removeItem(Item item){
        this.items.remove(item);
    }
    public int getMaxCapacity(){
        return this.maxCapacity;
    }
    public int getMoney(){
        return this.money;
    }
    public void addMoney(int money){
        this.money += money;
    }
}
