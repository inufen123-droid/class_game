import java.awt.*;

public class Enemy {

    int x, y;
    int speed = 2;

    public Enemy(int x, int y) {
        this.x = x;
        this.y = y;
    }

    public void moveToward(int px, int py) {

        if (px > x) x += speed;
        if (px < x) x -= speed;

        if (py > y) y += speed;
        if (py < y) y -= speed;
    }

    public void draw(Graphics g) {
        g.setColor(Color.RED);
        g.fillRect(x, y, 40, 40);
    }
}