import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;

import javax.imageio.ImageIO;

public class Bullet {

	private int x;
	private int y;
	private int tempX;
	private int shotY;
	private Astronaut astronaut;
	private Enemy enemy;
	private boolean bulletLeft;
	private boolean hitEdge;
	private boolean destroy;
	private boolean isAstronaut;
	private PlatformManager pM;
	private String bulletType;
	final private int DIAMETER;
	private BufferedImage bulletImg;

	public int getX() {
		return x;
	}

	public int getY() {
		return y;
	}

	public void setX(int x) {
		this.x = x;
	}

	public void setY(int y) {
		this.y = y;
	}

	public boolean getBulletLeft() {
		return bulletLeft;
	}

	public void setBulletLeft(boolean bulletLeft) {
		this.bulletLeft = bulletLeft;
	}

	public boolean getHitEdge() {
		return hitEdge;
	}

	public void setHitEdge(boolean hitEdge) {
		this.hitEdge = hitEdge;
	}

	public boolean getDestroy() {
		return destroy;
	}

	public void setDestroy(boolean destroy) {
		this.destroy = destroy;
	}

	public int getDiameter() {
		return DIAMETER;
	}

	public boolean getIsAstronaut() {
		return isAstronaut;
	}

	public void setIsAstronaut(boolean isAstronaut) {
		this.isAstronaut = isAstronaut;
	}

	public int getShotY() {
		return shotY;
	}

	public void setShotY(int shotY) {
		this.shotY = shotY;
	}

	public int getTempX() {
		return tempX;
	}

	public void setTempX(int tempX) {
		this.tempX = tempX;
	}

	public String getBulletType() {
		return bulletType;
	}

	public void setBulletType(String bulletType) {
		this.bulletType = bulletType;
	}

	public Bullet(Astronaut astronaut, Enemy enemy, boolean isAstronaut, int shotY, PlatformManager pM) {
		this.astronaut = astronaut;
		this.enemy = enemy;
		this.isAstronaut = isAstronaut;
		this.shotY = shotY;
		this.pM = pM;
		if (isAstronaut) {
			this.x = astronaut.getX() + 59;
			this.y = astronaut.getY() + 30 + shotY;
			bulletLeft = astronaut.getIsLeft();
			bulletType = astronaut.getCurrentGun();
		} else {
			this.x = enemy.getX();
			this.y = enemy.getY();
			bulletLeft = enemy.getIsLeft();
			bulletType = "enemy";
		}
		hitEdge = false;
		destroy = false;
		if (isAstronaut) {
			if (getBulletType().equals("ar")) {
				DIAMETER = 10;
			} else if (getBulletType().equals("pistol")) {
				DIAMETER = 15;
			} else if (getBulletType().equals("shotgun")) {
				DIAMETER = 20;
			} else if (getBulletType().equals("sniper")) {
				DIAMETER = 10;
			} else {
				DIAMETER = 15;
			}
		} else {
			DIAMETER = 20;
		}

		try {
			if (isAstronaut) {
				bulletImg = ImageIO.read(new File("Assets/Astronaut/Player Bullet.png"));
			} else {
				bulletImg = ImageIO.read(new File("Assets/Enemies/Enemy Bullet.png"));
			}
		} catch (IOException e) {
			System.out.println("Player bullet image error");
		}
		tempX = x;
	}

	public void move() {
		if (getBulletLeft()) {
			if (getIsAstronaut()) {
				if (getBulletType().equals("sniper")) {
					x -= 30;
				} else {
					x -= 20;
				}
			} else {
				x -= 20;
			}

		} else {
			if (getIsAstronaut()) {
				if (getBulletType().equals("sniper")) {
					x += 30;
				} else {
					x += 20;
				}
			} else {
				x += 20;
			}
		}

		if (getIsAstronaut()) {
			if (getBulletType().equals("shotgun")) {
				if (Math.abs(getX() - getTempX()) > 300) {
					setHitEdge(true);
				}
			}
		}

		int[] bulletPosition = new int[4];

		bulletPosition[0] = getX();
		bulletPosition[1] = getY();
		bulletPosition[2] = getDiameter() + 20;
		bulletPosition[3] = getDiameter() + 20;

		if (getX() > 1920 || getX() < 0 || pM.collisionHorizontal(bulletPosition)) {
			setHitEdge(true);
		}
	}

	public void paint(Graphics g) {

		Graphics g2d = (Graphics2D) g;

		if (getIsAstronaut()) {
			if (getBulletLeft()) {
				g2d.drawImage(bulletImg, getX() - 80, getY() + 22 + getShotY(), getDiameter(), getDiameter(), null);
			} else {
				g2d.drawImage(bulletImg, getX() + 10, getY() + 22 + getShotY(), getDiameter(), getDiameter(), null);
			}
		} else {
			if (getBulletLeft()) {
				g2d.drawImage(bulletImg, getX() + 30, getY() + 35, getDiameter(), getDiameter(), null);
			} else {
				g2d.drawImage(bulletImg, getX() + 50, getY() + 35, getDiameter(), getDiameter(), null);
			}
		}

	}
}
