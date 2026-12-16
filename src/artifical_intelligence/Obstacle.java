package artifical_intelligence;

public class Obstacle {

    public int row;
    public int yPos;
    public int carType;

    public Obstacle(int row, int yPos) {
        this.row = row;
        this.yPos = yPos;
        this.carType = Game.random.nextInt(Game.carImg.length); // zufälliges Auto
    }

    public void update(double speed) {
        yPos += speed;
    }
}
