package artifical_intelligence;

public class Tree {

    public int x;
    public int y;
    public int type;

    public Tree(int x, int y) {
        this.x = x;
        this.y = y;
        this.type = Game.random.nextInt(Game.treeImg.length);
    }

    public void update(int speed) {
        y += speed;
    }
}
