import java.awt.Color;
import java.awt.Graphics;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;

import javax.imageio.ImageIO;

public class Enemy {
	private int x;
	private int xa;
	private int y;
	private int ya;
	private int counter;
	private int frameCounter;
	private int regCounter;
	private int width;
	private int height;
	private int health;
	private int ii;
	private int tempX;
	private int tempY;
	private boolean isHit;
	private boolean inJump;
	private boolean isLeft;
	private boolean isFalling;
	private boolean dead;
	private boolean justReversed;
	private boolean isShot;
	private boolean shotStagger;
	private BufferedImage[] enemyDied;
	private BufferedImage[] enemyFrames;
	private BufferedImage[] enemyFramesLeft;
	private PlatformManager pM;
	private String state;

	public Enemy(int x, int y, PlatformManager pM) {
		this.x = x;
		this.y = y;
		xa = 3;
		ya = 0;
		ii = 0;
		width = 85;
		height = 120;
		counter = 0;
		regCounter = 0;
		tempX = x;
		tempY = y;
		isHit = false;
		inJump = false;
		isLeft = false;
		isFalling = false;
		this.pM = pM;
		state = "passive";
		dead = false;
		justReversed = false;
		isShot = false;
		shotStagger = false;
		health = 100;
		enemyFrames = new BufferedImage[7];
		enemyFramesLeft = new BufferedImage[7];
		enemyDied = new BufferedImage[7];
		try {
			enemyFrames[0] = ImageIO.read(new File("Assets/Enemies/FightoPlankton-1-5-9-13.png"));
			enemyFrames[1] = ImageIO.read(new File("Assets/Enemies/FightoPlankton-2-4.png"));
			enemyFrames[2] = ImageIO.read(new File("Assets/Enemies/FightoPlankton-3.png"));
			enemyFrames[3] = ImageIO.read(new File("Assets/Enemies/FightoPlankton-6-8-14-16.png"));
			enemyFrames[4] = ImageIO.read(new File("Assets/Enemies/FightoPlankton-7-15.png"));
			enemyFrames[5] = ImageIO.read(new File("Assets/Enemies/FightoPlankton-10-12.png"));
			enemyFrames[6] = ImageIO.read(new File("Assets/Enemies/FightoPlankton-11.png"));

			enemyFramesLeft[0] = ImageIO.read(new File("Assets/Enemies/FightoPlankton-1-5-9-13-Left.png"));
			enemyFramesLeft[1] = ImageIO.read(new File("Assets/Enemies/FightoPlankton-2-4-Left.png"));
			enemyFramesLeft[2] = ImageIO.read(new File("Assets/Enemies/FightoPlankton-3-Left.png"));
			enemyFramesLeft[3] = ImageIO.read(new File("Assets/Enemies/FightoPlankton-6-8-14-16-Left.png"));
			enemyFramesLeft[4] = ImageIO.read(new File("Assets/Enemies/FightoPlankton-7-15-Left.png"));
			enemyFramesLeft[5] = ImageIO.read(new File("Assets/Enemies/FightoPlankton-10-12-Left.png"));
			enemyFramesLeft[6] = ImageIO.read(new File("Assets/Enemies/FightoPlankton-11-Left.png"));

			enemyDied[0] = ImageIO.read(new File("Assets/Enemies/splattersplash_0.png"));
			enemyDied[1] = ImageIO.read(new File("Assets/Enemies/splattersplash_1.png"));
			enemyDied[2] = ImageIO.read(new File("Assets/Enemies/splattersplash_2.png"));
			enemyDied[3] = ImageIO.read(new File("Assets/Enemies/splattersplash_3.png"));
			enemyDied[4] = ImageIO.read(new File("Assets/Enemies/splattersplash_4.png"));
			enemyDied[5] = ImageIO.read(new File("Assets/Enemies/splattersplash_5.png"));
		} catch (IOException e) {
			System.out.println("Enemy image error");
		}
		frameCounter = 1;
	}

	public int getii() {
		return ii;
	}

	public int getX() {
		return x;
	}

	public void setX(int x) {
		this.x = x;
	}

	public int getY() {
		return y;
	}

	public void setY(int y) {
		this.y = y;
	}

	public int getXA() {
		return xa;
	}

	public void setXA(int xa) {
		this.xa = xa;
	}

	public int getYA() {
		return ya;
	}

	public void setYA(int ya) {
		this.ya = ya;
	}

	public int getWidth() {
		return width;
	}

	public void setWidth(int width) {
		this.width = width;
	}

	public int getHeight() {
		return height;
	}

	public void setHeight(int height) {
		this.height = height;
	}

	public boolean getIsLeft() {
		return isLeft;
	}

	public void setIsLeft(boolean isLeft) {
		this.isLeft = isLeft;
	}

	public boolean getIsFalling() {
		return isFalling;
	}

	public void setIsFalling(boolean isFalling) {
		this.isFalling = isFalling;
	}

	public String getState() {
		return state;
	}

	public void setState(String state) {
		this.state = state;
	}

	public boolean getDead() {
		return dead;
	}

	public void setDead(boolean dead) {
		this.dead = dead;
	}

	public boolean getJustReversed() {
		return justReversed;
	}

	public void setJustReversed(boolean justReversed) {
		this.justReversed = justReversed;
	}

	public boolean getIsShot() {
		return isShot;
	}

	public void setIsShot(boolean isShot) {
		this.isShot = isShot;
	}

	public boolean getShotStagger() {
		return shotStagger;
	}

	public void setShotStagger(boolean shotStagger) {
		this.shotStagger = shotStagger;
	}

	public int getCounter() {
		return counter;
	}

	public void setCounter(int counter) {
		this.counter = counter;
	}

	public int getFrameCounter() {
		return frameCounter;
	}

	public void setFrameCounter(int frameCounter) {
		this.frameCounter = frameCounter;
	}

	public int getRegCounter() {
		return regCounter;
	}

	public void setRegCounter(int regCounter) {
		this.regCounter = regCounter;
	}

	public int getHealth() {
		return health;
	}

	public void setHealth(int health) {
		this.health = health;
	}

	public int getTempX() {
		return tempX;
	}

	public void setTempX(int tempX) {
		this.tempX = tempX;
	}

	public int getTempY() {
		return tempY;
	}

	public void setTempY(int tempY) {
		this.tempY = tempY;
	}

	public boolean getIsHit() {
		return isHit;
	}

	public void setIsHit(boolean isHit) {
		this.isHit = isHit;
	}

	public boolean getShot() {
		if (getState().equals("attack")) {
			counter++;
			if (getCounter() >= 100) {
				setCounter(0);
				return true;
			}
		} else {
			setCounter(50);
		}
		return false;
	}

	public void move(int screenX) {
		x -= screenX;
		if (!this.getDead()) {

			if (getX() + getWidth() < screenX - 500) {
				setDead(true);
			} else if (getY() > 1080) {
				setDead(true);
			}

			int[] enemyPos = new int[4];

			if (!getIsLeft()) {
				enemyPos[0] = getX() + getWidth();
			} else {
				enemyPos[0] = getX() - getWidth();
			}
			enemyPos[1] = getY() + getYA();
			enemyPos[2] = getWidth();
			enemyPos[3] = getHeight();

			int[] enemyPos2 = new int[4];

			enemyPos2[0] = getX() + getXA();
			enemyPos2[1] = getY() + getYA();
			enemyPos2[2] = getWidth();
			enemyPos2[3] = getHeight();

			int[] enemyPos3 = new int[4];
			enemyPos3[0] = getX();
			enemyPos3[1] = getY() + getYA();
			enemyPos3[2] = getWidth();
			enemyPos3[3] = getHeight();

			if (getState().equals("passive") || Math.abs((getY() + getHeight()) - 910) == 0) {
				if (!pM.onPoint(enemyPos) && !getIsFalling()) {
					xa *= -1;
					setJustReversed(true);
					if (getIsLeft()) {
						setIsLeft(false);
					} else {
						setIsLeft(true);
					}
				}
			}

			if (pM.collisionHorizontal(enemyPos2)) {
				if (getJustReversed()) {
					xa *= -1;
					setJustReversed(true);
					if (getIsLeft()) {
						setIsLeft(false);
					} else {
						setIsLeft(true);
					}
				} else {
					setJustReversed(false);
				}

			}

			if (!getIsFalling() && !pM.onPoint(enemyPos3)) {
				setIsFalling(true);
			}

			if (getIsFalling()) {
				ya += 1;
			}

			while (pM.collisionVertical(enemyPos2) && getYA() > 0) {
				setYA(0);
			}

			if (pM.onPoint(enemyPos2)) {
				setIsFalling(false);
				setYA(0);
			}
			x += xa;
			y += ya;
		}
	}

	public void collision(Bullet b, Astronaut a) {
		if (a.getX() <= this.getX() && b.getX() <= this.getX() + this.getWidth()) { // Checks if astronaut is to the
			// left of enemies and if bullet is
			// to the left of
			// enemy
			if (b.getX() + b.getDiameter() >= this.getX() + 10 && b.getY() + b.getDiameter() >= this.getY() && b.getY() <= this.getY() + this.getHeight()) { // Checks if bullet hits the left of the enemy and
				// is within its height
				if (b.getBulletType().equals("pistol")) {
					health -= 35;
				} else if (b.getBulletType().equals("ar")) {
					health -= 15;
				} else if (b.getBulletType().equals("sniper")) {
					health -= 100;
				} else if (b.getBulletType().equals("shotgun")) {
					health -= 35;
				}

				if (!b.getBulletType().equals("sniper")) {
					b.setDestroy(true);
				}
			}
		} else if (a.getX() >= this.getX() && b.getX() - b.getDiameter() >= this.getX()) { // Checks if astronaut is to the right of enemies and if bullet is to the left of enemy
			if (b.getX() <= this.getX() + this.getWidth() + this.getWidth() / 2 && b.getY() + b.getDiameter() >= this.getY() && b.getY() <= this.getY() + this.getHeight()) { // Checks if bullet hits the right of the enemy and is within its height
				if (a.getCurrentGun().equals("pistol")) {
					health -= 35;
				} else if (a.getCurrentGun().equals("ar")) {
					health -= 15;
				} else if (a.getCurrentGun().equals("sniper")) {
					health -= 100;
				} else if (a.getCurrentGun().equals("shotgun")) {
					health -= 35;
				}

				if (!a.getCurrentGun().equals("sniper")) {
					b.setDestroy(true);
				}
			}
		}
		if (getHealth() <= 0) {
			setDead(true);
		}
	}

	public void collision(Astronaut a) {
		// Checks if astronaut is close enough for the enemy to go into attack mode. If
		// too far, goes back into passive mode
		if (a.getX() + a.getLen() < this.getX()) { // If astronaut is left of enemy
			if (Math.abs(this.getX() - (a.getX() + a.getLen())) < 400 && (Math.abs((a.getY() - this.getY())) < 50 || this.getState().equals("attack"))) {
				if (!getState().equals("attack") || getXA() == 0) {
					this.setXA(-6);
					this.setIsLeft(true);
				}
				this.setState("attack");
			}
			if (this.getX() - (a.getX() + a.getLen()) > 500 || (Math.abs((a.getY() - this.getY())) > 50 && !a.getInJump())) {
				if (!getState().equals("passive") || getXA() == 0) {
					if (!getIsLeft()) {
						this.setXA(3);
					} else {
						this.setXA(-3);
					}
				}
				this.setState("passive");
			}
		} else if (a.getX() > this.getX() + this.getWidth()) { // If astronaut is right of enemy
			if (Math.abs(a.getX() - (this.getX() + this.getWidth())) < 400 && (Math.abs((a.getY() - this.getY())) < 50 || this.getState().equals("attack"))) {
				if (!getState().equals("attack") || getXA() == 0) {
					this.setXA(6);
					this.setIsLeft(false);
				}
				this.setState("attack");
			}
			if (a.getX() - (this.getX() + this.getWidth()) > 500 || (Math.abs((a.getY() - this.getY())) > 50 && !a.getInJump())) {
				if (!getState().equals("passive") || getXA() == 0) {
					if (!getIsLeft()) {
						this.setXA(3);
					} else {
						this.setXA(-3);
					}
				}
				this.setState("passive");
			}
		} else if (Math.abs((a.getY() - this.getY())) > 1 && !a.getInJump()) {
			if (!getIsLeft()) {
				this.setXA(3);
			} else {
				this.setXA(-3);
			}
		} else {
			this.setXA(0);
			this.setState("standing");
		}

		if (a.getMoveY() > 0 && (this.getY() >= a.getY() && this.getY() <= a.getY() + a.getHig() - 60) && (this.getX() + 10 <= a.getX() + a.getLen() && this.getX() + this.getWidth() - 10 >= a.getX())) {
			this.setHealth(0);
		} else if (a.getMoveY() < 0 && (this.getY() >= a.getY() && this.getY() <= a.getY() + a.getHig() - 60) && (this.getX() + 10 <= a.getX() + a.getLen() && this.getX() + this.getWidth() - 10 >= a.getX())) {
			setIsHit(true);
			a.setHealth(a.getHealth() - 5);
			this.setHealth(this.getHealth() - 10);
			a.setTypeOfDeath("EnemyKill");
		} else if (!this.getDead() && this.getState().equals("standing") && !a.getInJump() && (this.getY() >= a.getY() && this.getY() <= a.getY() + a.getHig()) && (this.getX() <= a.getX() + a.getLen() && this.getX() + this.getWidth() >= a.getX())) {
			setIsHit(true);
			a.setHealth(a.getHealth() - 5);
			this.setHealth(this.getHealth() - 10);
			a.setTypeOfDeath("EnemyKill");
		} else {
			if (getXA() >= 85 || getXA() <= -85 || getYA() > 0) {
				if (getIsHit()) {
					setXA(0);
					setIsHit(false);
				}
			}
		}

		if (getIsHit()) {
			if (this.getIsLeft()) {
				setXA(getXA() + 25);
			} else {
				setXA(getXA() - 25);
			}
		}

		setTempX(getX());
		setTempY(getY());

		if (getHealth() <= 0) {
			setDead(true);
		}
	}

	public void paint(Graphics g, int screenX) {
		if (!this.getDead()) {
			BufferedImage currentImg = enemyFrames[0];
			if (!getState().equals("standing")) { // If the enemy is not standing, the frames will cycle
				if (getRegCounter() < 10 || (getRegCounter() < 6 && getState().equals("attack"))) { // If it's passive, the frames cycle more slowly
					regCounter++;
				} else {
					setRegCounter(0);
				}
				if (getRegCounter() == 10 || (getRegCounter() == 6 && getState().equals("attack"))) { // Each cycle of 10 for passive, or 6 for attack will update the frame to the next
					frameCounter++;
				}
				if (getFrameCounter() == 16) { // Resets to first frame
					setFrameCounter(1);
				}

				if (!getIsLeft()) { // Updates to the next frame (some frames in the cycle are the same, hence the multiple or conditions)
					if (getFrameCounter() == 1 || getFrameCounter() == 5 || getFrameCounter() == 9 || getFrameCounter() == 13) {
						currentImg = enemyFrames[0];
					} else if (getFrameCounter() == 2 || getFrameCounter() == 4) {
						currentImg = enemyFrames[1];
					} else if (getFrameCounter() == 3) {
						currentImg = enemyFrames[2];
					} else if (getFrameCounter() == 6 || getFrameCounter() == 8 || getFrameCounter() == 14 || getFrameCounter() == 16) {
						currentImg = enemyFrames[3];
					} else if (getFrameCounter() == 7 || getFrameCounter() == 15) {
						currentImg = enemyFrames[4];
					} else if (getFrameCounter() == 10 || getFrameCounter() == 12) {
						currentImg = enemyFrames[5];
					} else if (getFrameCounter() == 11) {
						currentImg = enemyFrames[6];
					}
				}

				else { // Left frames
					if (getFrameCounter() == 1 || getFrameCounter() == 5 || getFrameCounter() == 9 || getFrameCounter() == 13) {
						currentImg = enemyFramesLeft[0];
					} else if (getFrameCounter() == 2 || getFrameCounter() == 4) {
						currentImg = enemyFramesLeft[1];
					} else if (getFrameCounter() == 3) {
						currentImg = enemyFramesLeft[2];
					} else if (getFrameCounter() == 6 || getFrameCounter() == 8 || getFrameCounter() == 14 || getFrameCounter() == 16) {
						currentImg = enemyFramesLeft[3];
					} else if (getFrameCounter() == 7 || getFrameCounter() == 15) {
						currentImg = enemyFramesLeft[4];
					} else if (getFrameCounter() == 10 || getFrameCounter() == 12) {
						currentImg = enemyFramesLeft[5];
					} else if (getFrameCounter() == 11) {
						currentImg = enemyFramesLeft[6];
					}
				}
			} else {
				if (!getIsLeft()) {
					currentImg = enemyFrames[0];
				} else {
					currentImg = enemyFramesLeft[0];
				}
			}
			g.drawImage(currentImg, getX(), getY(), getWidth(), getHeight(), null);

			g.setColor(Color.black);
			g.fillRect(getX() - 2, getY() - 22, getWidth() + 4, 14);
			g.setColor(Color.gray);
			g.fillRect(getX(), getY() - 20, getWidth(), 10);

			if (health <= 50)
				g.setColor(Color.yellow.darker());
			else if (health < 20)
				g.setColor(Color.red.darker());
			else
				g.setColor(Color.green.darker());

			g.fillRect(getX(), getY() - 20, (int) Math.round(health * 0.85), 10);

		} else {
			ii++;
			tempX -= screenX;
			setTempY(getY());
			if (ii > 0 && ii < 3) {
				g.drawImage(enemyDied[0], getTempX(), getTempY() - 20, 150, 150, null);
			} else if (ii > 2 && ii < 6) {
				g.drawImage(enemyDied[1], getTempX(), getTempY() - 20, 150, 150, null);
			} else if (ii > 5 && ii < 9) {
				g.drawImage(enemyDied[2], getTempX(), getTempY() - 20, 150, 150, null);
			} else if (ii > 8 && ii < 12) {
				g.drawImage(enemyDied[3], getTempX(), getTempY() - 20, 150, 150, null);
			} else if (ii > 11 && ii < 15) {
				g.drawImage(enemyDied[4], getTempX(), getTempY() - 20, 150, 150, null);
			} else if (ii > 14 && ii < 18) {
				g.drawImage(enemyDied[5], getTempX(), getTempY() - 20, 150, 150, null);
			}
		}
	}
}