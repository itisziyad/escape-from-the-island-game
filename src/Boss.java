public class Boss extends Monster{
    private Treasure treasure=new Treasure("One Piece","This is the one piece, you've won",99);

    public Boss(String name,int healthPoints, int attackPower, int money){
        super(name,healthPoints,attackPower,money);
    }
    public Treasure getTreasure() {
        return treasure;
    }
}
