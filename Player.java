import java.awt.*;

public class Player {

    int x, y;
    int speed = 5;

    public Player(int x, int y) {
        this.x = x;
        this.y = y;
    }

    public void draw(Graphics g) {
        g.setColor(Color.CYAN);
        g.fillRect(x, y, 40, 40);
    }
}