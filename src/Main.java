import java.awt.Color;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;
import java.awt.image.BufferedImage;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;

import javax.imageio.ImageIO;
import javax.swing.JFrame;
import javax.swing.JPanel;

public class Main extends JPanel {

	Menu m = new Menu(this);

	PlatformManager platMan = new PlatformManager();
	Astronaut a = new Astronaut(platMan);
	List bullets = new List();
	List enemyBullets = new List();
	EnemyList enemies = platMan.getEnemies();
	BufferedImage imgBack;
	boolean scoreLogged = false;
	String gamemode = "easy";

	public void setGamemode(String a) {
		gamemode = a;
	}

	public String getGamemode() {
		return gamemode;
	}

	public void resetGame() {
		platMan = new PlatformManager();
		a = new Astronaut(platMan);
		if (a.getHealth() >= 0) {
			bullets = new List();
			enemyBullets = new List();
			enemies = platMan.getEnemies();
			enemies.addAtBack(new Enemy(1000, 750, platMan)); // 790
		}
		if (this.getGamemode().equals("easy")) {
			a.setDamage(5);
			platMan.setOxySpawnRate(0.1);
		}
		if (this.getGamemode().equals("medium")) {
			a.setDamage(10);
			platMan.setOxySpawnRate(0.08);
		}
		if (this.getGamemode().equals("hard")) {
			a.setDamage(15);
			platMan.setOxySpawnRate(0.04);
		}

		m.setVisibility(false);
	}

	public Main() {
		try {
			imgBack = ImageIO.read(new File("Assets/Backgrounds/GameBackground.jpg"));
		} catch (IOException e) {
		}
		addKeyListener(new KeyListener() {
			public void keyTyped(KeyEvent e) {
			}

			public void keyReleased(KeyEvent e) {
				a.keyReleased(e);
			}

			public void keyPressed(KeyEvent e) {
				a.keyPressed(e);
			}
		});
		setFocusable(true);
		addMouseListener(new MouseListener() {

			@Override
			public void mouseClicked(MouseEvent e) {

			}

			@Override
			public void mousePressed(MouseEvent e) {
				if (e.getX() > 810 && e.getX() < 1010 && e.getY() > 250 && e.getY() < 350 && (m.getType().equals("title"))) {
					m.setClickB1(true);
				}
				if (e.getX() > 810 && e.getX() < 1010 && e.getY() > 400 && e.getY() < 500 && (m.getType().equals("title"))) {
					m.setClickB2(true);
				}
				if (e.getX() > 810 && e.getX() < 1010 && e.getY() > 550 && e.getY() < 650 && (m.getType().equals("title"))) {
					m.setClickB3(true);
				}
				if (e.getX() > 810 && e.getX() < 1010 && e.getY() > 700 && e.getY() < 800 && (m.getType().equals("title"))) {
					m.setClickB4(true);
				}
				if (e.getX() > 860 && e.getX() < 1060 && e.getY() > 920 && e.getY() < 1020 && (m.getType().equals("options"))) {
					m.setClickBack(true);
				}
				if (e.getX() > 400 && e.getX() < 640 && e.getY() > 875 && e.getY() < 935 && (m.getType().equals("play"))) {
					m.setClickEasy(true);
				}
				if (e.getX() > 800 && e.getX() < 1150 && e.getY() > 875 && e.getY() < 935 && (m.getType().equals("play"))) {
					m.setClickMedium(true);
				}
				if (e.getX() > 1310 && e.getX() < 1550 && e.getY() > 875 && e.getY() < 935 && (m.getType().equals("play"))) {
					m.setClickHard(true);
				}
				if (e.getX() > 860 && e.getX() < 1060 && e.getY() > 900 && e.getY() < 1000 && (m.getType().equals("score"))) {
					m.setClickBack(true);
				}
				if (e.getX() > 260 && e.getX() < 460 && e.getY() > 950 && e.getY() < 1050 && (m.getType().equals("play"))) {
					m.setClickBack(true);
				}
				if (e.getX() > 1460 && e.getX() < 1660 && e.getY() > 950 && e.getY() < 1050 && (m.getType().equals("play"))) {
					m.setLevelB1(true);
				}

				if (e.getX() > 860 && e.getX() < 1060 && e.getY() > 750 && e.getY() < 850 && (m.getType().equals("playAgain"))) {
					m.setClickBack(true);
				}
				if (e.getX() > 760 && e.getX() < 1160 && e.getY() > 600 && e.getY() < 700 && (m.getType().equals("playAgain"))) {
					m.setClickPlayAgain(true);
					resetGame();
				}
			}

			@Override
			public void mouseReleased(MouseEvent e) {
				// Mouse release changes type and also changes what is painted based on the type
				if (m.getClickB1()) {
					m.setClickB1(false);
					m.setType(m.getType(), 0);
				}
				if (m.getClickB2()) {
					m.setClickB2(false);
					m.setType(m.getType(), 1);
				}
				if (m.getClickB3()) {
					m.setClickB3(false);
					m.setType(m.getType(), 2);
				}
				if (m.getClickB4()) {
					m.setClickB4(false);
					m.setType(m.getType(), 3);
				}
				if (m.getClickBack()) {
					m.setClickBack(false);
					m.setType(m.getType(), 4);
				}
				if (m.getLevelB1()) {
					m.setLevelB1(false);
					m.setType(m.getType(), 5);
					resetGame();
				}
				if (m.getClickPlayAgain()) {
					m.setClickPlayAgain(false);
					m.setType(m.getType(), 5);
					resetGame();
				}
				if (m.getClickEasy()) {
					m.setClickEasy(false);
					setGamemode("easy");
				}
				if (m.getClickMedium()) {
					m.setClickMedium(false);
					setGamemode("medium");
				}
				if (m.getClickHard()) {
					m.setClickHard(false);
					setGamemode("hard");
				}
			}

			@Override
			public void mouseEntered(MouseEvent e) {

			}

			@Override
			public void mouseExited(MouseEvent e) {

			}
		});
	}

	public void move() {
		Bullet[] bulletsArray = bullets.getBullets();
		Bullet[] enemyBulletsArray = enemyBullets.getBullets();
		Enemy[] enemiesArray = enemies.getEnemies();
		if (!m.getVisibility()) {
			a.move();
			a.shotTimer();
			platMan.move(a.getScreenX());
			if (a.justShot()) {
				if (a.getCurrentGun().equals("shotgun")) {
					bullets.addAtBack(new Bullet(a, null, true, 0, platMan));
					bullets.addAtBack(new Bullet(a, null, true, 10, platMan));
					bullets.addAtBack(new Bullet(a, null, true, -10, platMan));
				} else {
					bullets.addAtBack(new Bullet(a, null, true, 0, platMan));
				}
			}
			if (!bullets.isEmpty()) {
				bullets.deleteItem();
				for (int i = 0; i < bulletsArray.length; i++) {
					bulletsArray[i].move();
				}
			}
			if (!enemyBullets.isEmpty()) {
				enemyBullets.deleteItem();
				for (int i = 0; i < enemyBulletsArray.length; i++) {
					enemyBulletsArray[i].move();
				}
			}
			if (!enemies.isEmpty() && !enemyBullets.isEmpty()) {
				for (int i = 0; i < enemyBulletsArray.length; i++) {
					a.enemyCollision(enemiesArray[i], enemyBulletsArray[i]);
					enemyBullets.deleteItem();
				}
			}
			if (!enemies.isEmpty()) {
				if (!bullets.isEmpty()) {
					for (int i = 0; i < enemiesArray.length; i++) {
						for (int j = 0; j < bulletsArray.length; j++) {
							enemiesArray[i].collision(bulletsArray[j], a);
							bullets.deleteItem();
						}
					}
				}
				for (int i = 0; i < enemiesArray.length; i++) {
					enemiesArray[i].collision(a);
					enemiesArray[i].move(a.getScreenX());

				}
				enemies.deleteItem();
				for (int i = 0; i < enemiesArray.length; i++) {
					if (enemiesArray[i].getShot()) {
						enemyBullets.addAtBack(new Bullet(null, enemiesArray[i], false, 0, platMan));
					}
				}
			}
		}
	}

	public void paint(Graphics g) {
		super.paint(g);
		Graphics2D g2d = (Graphics2D) g;

		g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
		if (m.getVisibility())
			try {
				m.paint(g2d, a);
			} catch (IOException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
		if (!m.getVisibility()) {
			g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
			g2d.setColor(Color.orange.brighter().brighter().brighter());
			g.drawImage(imgBack, 0, 0, 1920, 1080, null);
			platMan.paint(g);
			if (!bullets.isEmpty()) {
				Bullet[] bulletsArray = bullets.getBullets();
				for (int i = 0; i < bulletsArray.length; i++) {
					bulletsArray[i].paint(g);
				}
			}
			if (!enemies.isEmpty()) {
				Enemy[] enemiesArray = enemies.getEnemies();
				for (int i = 0; i < enemiesArray.length; i++) {
					enemiesArray[i].paint(g, a.getScreenX());
				}
			}
			Bullet[] enemyBulletsArray = enemyBullets.getBullets();
			if (!enemyBullets.isEmpty()) {
				for (int i = 0; i < enemyBulletsArray.length; i++) {
					enemyBulletsArray[i].paint(g);
				}
			}
			a.paint(g);
		}
	}

	public void isDead() {
		if (a.getHealth() <= 0) {
			m.setVisibility(true);
			m.setType(m.getType(), 7);
			int distanceCounter = a.getDistanceCounter();
			int[] highScores = new int[5];
			boolean higherScore = false;
			if (!scoreLogged) {
				try {

					// Reading high scores
					FileReader fr = new FileReader("High Scores.txt");
					BufferedReader br = new BufferedReader(fr);
					String line;

					for (int i = 0; i < 5; i++) {
						highScores[i] = Integer.parseInt(br.readLine());
					}

					int j = 0;
					while (!higherScore && j < 5) {
						if (distanceCounter > highScores[j]) {
							higherScore = true;
						} else {
							j++;
						}
					}

					if (higherScore) {
						for (int k = 0; k < (5 - j); k++) {
							if (4 - k == j) {
								highScores[4 - k] = distanceCounter;
							} else {
								highScores[4 - k] = highScores[4 - (k + 1)];
							}
						}
					}
					br.close();

					// Writing high scores
					FileWriter fw = new FileWriter("High Scores.txt");
					PrintWriter pw = new PrintWriter(fw);

					for (int i = 0; i < 5; i++) {
						pw.println(highScores[i] + "");
					}

					pw.close();

					scoreLogged = true;
				} catch (IOException e) {
					System.out.println("High score file reading/writing error");
				}
			}
		} else {
			scoreLogged = false;
		}
	}

	public static void main(String[] args) throws InterruptedException {
		JFrame f = new JFrame("Stranded");
		Main mn = new Main();
		f.add(mn);
		f.setExtendedState(JFrame.MAXIMIZED_BOTH);
		f.setUndecorated(true);
		f.setVisible(true);
		f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		while (true) {
			mn.isDead();
			mn.move();
			mn.repaint();
			Thread.sleep(10);
		}
	}

}
