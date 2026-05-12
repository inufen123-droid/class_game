import java.awt.*;

public class Asteroid {

    int x, y;
    int speed = 4;
    int size = 30;

    public Asteroid(int x, int y) {
        this.x = x;
        this.y = y;
    }

    public void update() {
        y += speed;
    }

    public void draw(Graphics g) {
        g.setColor(Color.GRAY);
        g.fillOval(x, y, size, size);
    }
}