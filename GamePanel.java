import javax.swing.*;  
import java.awt.*;
import java.awt.event.*;
import java.util.ArrayList;

 public class GamePanel extends JPanel implements Runnable, KeyListener {
  
      final int WIDTH = 800;
      final int HEIGHT = 600;
  
      Thread gameThread;
  
      Player player;
      ArrayList<Bullet> bullets = new ArrayList<>();
      ArrayList<Enemy> enemies = new ArrayList<>();
  
      boolean up, down, left, right;
  
      int score = 0;
  
      public GamePanel() {
          setPreferredSize(new Dimension(WIDTH, HEIGHT));
          setBackground(Color.BLACK);
          setFocusable(true);
          addKeyListener(this);
  
          player = new Player(400, 500);
  
          enemies.add(new Enemy(100, 100));
          enemies.add(new Enemy(700, 100));
      }
  
      public void startGame() {
          gameThread = new Thread(this);
          gameThread.start();
      }
  
      @Override
      public void run() {
          while (true) {
              update();
              repaint();
  
              try {
                  Thread.sleep(16);
              } catch (InterruptedException e) {
                  e.printStackTrace();
              }
          }
      }
  
          for (Bullet b : bullets) {
              b.update();
          }
  
          for (Enemy e : enemies) {
              e.moveToward(player.x, player.y);
          }
  
          checkCollision();
      }
  
      public void checkCollision() {
  
          ArrayList<Enemy> removeEnemy = new ArrayList<>();
          ArrayList<Bullet> removeBullet = new ArrayList<>();
  
          for (Bullet b : bullets) {
              Rectangle br = new Rectangle(b.x, b.y, 5, 10);
  
              for (Enemy e : enemies) {
                  Rectangle er = new Rectangle(e.x, e.y, 40, 40);
  
                  if (br.intersects(er)) {
                      removeEnemy.add(e);
                      removeBullet.add(b);
                      score += 100;
                  }
              }
          }
  
          enemies.removeAll(removeEnemy);
          bullets.removeAll(removeBullet);
      }
  
      @Override
      protected void paintComponent(Graphics g) {
          super.paintComponent(g);
  
          player.draw(g);
  
          for (Bullet b : bullets) {
              b.draw(g);
          }
  
          for (Enemy e : enemies) {
              e.draw(g);
          }
  
          g.setColor(Color.WHITE);
          g.setFont(new Font("Arial", Font.BOLD, 24));
          g.drawString("Score: " + score, 20, 30);
      }
  
      @Override
      public void keyPressed(KeyEvent e) {
  
          int key = e.getKeyCode();
  
          if (key == KeyEvent.VK_UP) up = true;
          if (key == KeyEvent.VK_DOWN) down = true;
          if (key == KeyEvent.VK_LEFT) left = true;
          if (key == KeyEvent.VK_RIGHT) right = true;
  
          if (key == KeyEvent.VK_SPACE) {
              bullets.add(new Bullet(player.x + 18, player.y));
          }
      }
  
      @Override
      public void keyReleased(KeyEvent e) {
  
          int key = e.getKeyCode();
  
          if (key == KeyEvent.VK_UP) up = false;
          if (key == KeyEvent.VK_DOWN) down = false;
          if (key == KeyEvent.VK_LEFT) left = false;
          if (key == KeyEvent.VK_RIGHT) right = false;
      }
  
      @Override
      public void keyTyped(KeyEvent e) {}
  