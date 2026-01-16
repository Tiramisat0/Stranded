import java.awt.Color;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.event.KeyEvent;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;

import javax.imageio.ImageIO;

public class Astronaut {
	private BufferedImage imgAR1;
	private BufferedImage imgAR2;
	private BufferedImage imgAR3;
	private BufferedImage imgAL1;
	private BufferedImage imgAL2;
	private BufferedImage imgAL3;
	private BufferedImage img;
	private BufferedImage imgCurrentGun;
	private BufferedImage imgCurrentGunL;
	private BufferedImage[] images;
	private BufferedImage imgCurrentInd;
	private BufferedImage[] imgInds;
	private BufferedImage imgDistance;
	private BufferedImage imgHealth;
	private BufferedImage imgOxygen;
	private BufferedImage imgReloading;
	private BufferedImage imgLoaded;
	private BufferedImage imgCurrentLoad;

	private boolean powerUp;
	private boolean powerOx;
	private int ox;
	private int x;
	private int y;
	private int len;
	private int hig;
	private int move;
	private int movey;
	private int direc;
	private int health;
	private int damage;
	private int speed;
	private int oxyLost;
	private int distanceCounter;
	private int distanceLeft;
	private int lastChoice;
	private String typeOfDeath;
	private boolean r;
	private boolean l;
	private boolean u;
	private boolean d;
	private boolean inJump;
	private boolean isLeft;
	private boolean isShot;
	private boolean shotStagger;
	private int screenX;
	private int streak;
	private int timer;
	private String currentGun;
	private PlatformManager pM;

	public Astronaut(PlatformManager inPM) {
		x = 500;
		y = 520;
		len = 60;
		hig = 120;
		move = 7;
		movey = 0;
		direc = -1;
		health = 100;
		distanceCounter = 0;
		distanceLeft = 1360;
		isLeft = false;
		isShot = false;
		shotStagger = false;
		powerUp = false;
		powerOx = false;
		pM = inPM;
		screenX = 0;
		currentGun = "pistol";
		typeOfDeath = "";
		timer = 0;
		lastChoice = 1;
		speed = 10;
		ox = 2401;
		oxyLost = 1;
		images = new BufferedImage[8];
		imgInds = new BufferedImage[4];
		try {
			imgAR1 = ImageIO.read(new File("Assets/Astronaut/AR1.png"));
			imgAR2 = ImageIO.read(new File("Assets/Astronaut/AR2.png"));
			imgAR3 = ImageIO.read(new File("Assets/Astronaut/AR3.png"));
			imgAL1 = ImageIO.read(new File("Assets/Astronaut/AL1.png"));
			imgAL2 = ImageIO.read(new File("Assets/Astronaut/AL2.png"));
			imgAL3 = ImageIO.read(new File("Assets/Astronaut/AL3.png"));
			imgCurrentGun = ImageIO.read(new File("Assets/Astronaut/Pistol.png"));
			imgCurrentGunL = ImageIO.read(new File("Assets/Astronaut/PistolL.png"));
			images[0] = ImageIO.read(new File("Assets/Astronaut/AR.png"));
			images[1] = ImageIO.read(new File("Assets/Astronaut/Pistol.png"));
			images[2] = ImageIO.read(new File("Assets/Astronaut/Shot.png"));
			images[3] = ImageIO.read(new File("Assets/Astronaut/Snip.png"));
			images[4] = ImageIO.read(new File("Assets/Astronaut/ARL.png"));
			images[5] = ImageIO.read(new File("Assets/Astronaut/PistolL.png"));
			images[6] = ImageIO.read(new File("Assets/Astronaut/ShotL.png"));
			images[7] = ImageIO.read(new File("Assets/Astronaut/SnipL.png"));
			imgInds[0] = ImageIO.read(new File("Assets/Indicators/AR Indicator.png"));
			imgInds[1] = ImageIO.read(new File("Assets/Indicators/Pistol Indicator.png"));
			imgInds[2] = ImageIO.read(new File("Assets/Indicators/Sniper Indicator.png"));
			imgInds[3] = ImageIO.read(new File("Assets/Indicators/Shotgun Indicator.png"));
			imgDistance = ImageIO.read(new File("Assets/Backgrounds/Distance Text.png"));
			imgHealth = ImageIO.read(new File("Assets/Backgrounds/Health Text.png"));
			imgOxygen = ImageIO.read(new File("Assets/Backgrounds/Oxygen Text.png"));
			imgReloading = ImageIO.read(new File("Assets/Indicators/Reloading.png"));
			imgLoaded = ImageIO.read(new File("Assets/Indicators/Loaded.png"));
		} catch (IOException e) {
			System.out.println("Astronaut image error");
		}
		img = imgAR1;
		imgCurrentInd = imgInds[1];
		imgCurrentLoad = imgLoaded;
	}

	public void setX(int x) {
		this.x = x;
	}

	public int getOxyLost() {
		return oxyLost;
	}

	public void setOxyLost(int a) {
		oxyLost = a;
	}

	public int getDamage() {
		return damage;
	}

	public void setDamage(int a) {
		damage = a;
	}

	public int getSpeed() {
		return speed;
	}

	public void setSpeed(int a) {
		speed = a;
	}

	public String getTypeOfDeath() {
		return typeOfDeath;
	}

	public void setTypeOfDeath(String x) {
		typeOfDeath = x;
	}

	public int getX() {
		return x;
	}

	public int getY() {
		return y;
	}

	public boolean getIsLeft() {
		return isLeft;
	}

	public void setIsLeft(boolean isLeft) {
		this.isLeft = isLeft;
	}

	public int getHealth() {
		return health;
	}

	public void setHealth(int h) {
		this.health = h;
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

	public boolean getL() {
		return l;
	}

	public void setL(boolean l) {
		this.l = l;
	}

	public boolean getR() {
		return r;
	}

	public void setR(boolean r) {
		this.r = r;
	}

	public boolean getU() {
		return u;
	}

	public void setU(boolean u) {
		this.u = u;
	}

	public int getDirec() {
		return direc;
	}

	public void setDirec(int direc) {
		this.direc = direc;
	}

	public boolean getInJump() {
		return inJump;
	}

	public void setInJump(boolean inJump) {
		this.inJump = inJump;
	}

	public int getMove() {
		return move;
	}

	public void setMove(int move) {
		this.move = move;
	}

	public int getMoveY() {
		return movey;
	}

	public void setMoveY(int movey) {
		this.movey = movey;
	}

	public int getLen() {
		return len;
	}

	public void setLen(int len) {
		this.len = len;
	}

	public int getHig() {
		return hig;
	}

	public void setHig(int hig) {
		this.hig = hig;
	}

	public boolean getD() {
		return d;
	}

	public void setD(boolean d) {
		this.d = d;
	}

	public int getScreenX() {
		return screenX;
	}

	public void setScreenX(int screenX) {
		this.screenX = screenX;
	}

	public int getDistanceCounter() {
		return distanceCounter;
	}

	public void setDistanceCounter(int distanceCounter) {
		this.distanceCounter = distanceCounter;
	}

	public String getCurrentGun() {
		return currentGun;
	}

	public void setCurrentGun(String currentGun) {
		this.currentGun = currentGun;
	}

	public int getTimer() {
		return timer;
	}

	public void setTimer(int timer) {
		this.timer = timer;
	}

	public int getLastChoice() {
		return lastChoice;
	}

	public void setLastChoice(int lastChoice) {
		this.lastChoice = lastChoice;
	}

	public int getDistanceLeft() {
		return distanceLeft;
	}

	public void setDistanceLeft(int distanceLeft) {
		this.distanceLeft = distanceLeft;
	}

	public int getStreak() {
		return streak;
	}

	public void setStreak(int streak) {
		this.streak = streak;
	}

	public BufferedImage getImg() {
		return img;
	}

	public void setImg(BufferedImage img) {
		this.img = img;
	}

	public BufferedImage getImgAR1() {
		return imgAR1;
	}

	public void setImgAR1(BufferedImage imgAR1) {
		this.imgAR1 = imgAR1;
	}

	public BufferedImage getImgAR2() {
		return imgAR2;
	}

	public void setImgAR2(BufferedImage imgAR2) {
		this.imgAR2 = imgAR2;
	}

	public BufferedImage getImgAR3() {
		return imgAR3;
	}

	public void setImgAR3(BufferedImage imgAR3) {
		this.imgAR3 = imgAR3;
	}

	public BufferedImage getImgAL1() {
		return imgAL1;
	}

	public void setImgAL1(BufferedImage imgAL1) {
		this.imgAL1 = imgAL1;
	}

	public BufferedImage getImgAL2() {
		return imgAL2;
	}

	public void setImgAL2(BufferedImage imgAL2) {
		this.imgAL2 = imgAL2;
	}

	public BufferedImage getImgAL3() {
		return imgAL3;
	}

	public void setImgAL3(BufferedImage imgAL3) {
		this.imgAL3 = imgAL3;
	}

	public BufferedImage getImgCurrentGun() {
		return imgCurrentGun;
	}

	public void setImgCurrentGun(BufferedImage imgCurrentGun) {
		this.imgCurrentGun = imgCurrentGun;
	}

	public BufferedImage getImgCurrentGunL() {
		return imgCurrentGunL;
	}

	public void setImgCurrentGunL(BufferedImage imgCurrentGunL) {
		this.imgCurrentGunL = imgCurrentGunL;
	}

	public boolean getPowerUp() {
		return powerUp;
	}

	public void setPowerUp(boolean powerUp) {
		this.powerUp = powerUp;
	}

	public boolean getPowerOx() {
		return powerOx;
	}

	public void setPowerOx(boolean powerOx) {
		this.powerOx = powerOx;
	}

	public int getOx() {
		return ox;
	}

	public void setOx(int ox) {
		this.ox = ox;
	}

	public void keyPressed(KeyEvent e) {
		if (e.getKeyCode() == KeyEvent.VK_SHIFT) {
			this.setSpeed(14);
			this.setOxyLost(4);
		}
		if (e.getKeyCode() == KeyEvent.VK_LEFT) {
			setL(true);
		}
		if (e.getKeyCode() == KeyEvent.VK_RIGHT) {
			setR(true);
		}
		if (e.getKeyCode() == KeyEvent.VK_UP) {
			setU(true);
		}
		if (e.getKeyCode() == KeyEvent.VK_F) {
			setIsShot(true);
		}

	}

	public void keyReleased(KeyEvent e) {
		if (e.getKeyCode() == KeyEvent.VK_SHIFT) {
			this.setSpeed(10);
			this.setOxyLost(1);
		}
		if (e.getKeyCode() == KeyEvent.VK_LEFT) {
			setL(false);
		}
		if (e.getKeyCode() == KeyEvent.VK_RIGHT) {
			setR(false);
		}
		if (e.getKeyCode() == KeyEvent.VK_UP) {
			setU(false);
		}
		if (e.getKeyCode() == KeyEvent.VK_F) {
			setIsShot(false);
			if (!getCurrentGun().equals("ar")) {
				setShotStagger(false);
			}
		}
	}

	public boolean justShot() {
		if (getCurrentGun().equals("sniper") || getCurrentGun().equals("shotgun")) {
			if (getIsShot() && (!getShotStagger()) && getTimer() == 50) {
				setShotStagger(true);
				setTimer(0);
				return true;
			}
		} else {
			if (getIsShot() && (!getShotStagger())) {
				setShotStagger(true);
				return true;
			}
		}
		return false;
	}

	public void shotTimer() {
		if (getIsShot() && getCurrentGun().equals("ar")) {
			if (getTimer() < 4) {
				timer++;
			} else {
				setShotStagger(false);
				setTimer(0);
			}
		} else if (getCurrentGun().equals("sniper") || getCurrentGun().equals("shotgun")) {
			if (getTimer() < 50) {
				timer++;
			}
		}
	}

	public void enemyCollision(Enemy e, Bullet b) {
		if (b.getX() + 45 >= this.getX() && b.getX() + 105 <= this.getX() + this.getLen() + this.getLen() && b.getY() + b.getDiameter() >= this.getY() && b.getY() <= this.getY() + this.getHig()) {
			health -= getDamage();
			b.setDestroy(true);
			this.setTypeOfDeath("EnemyKill");
		}
	}

	public void move() {
		if (getHealth() > 0) {
			if (getR() && getL()) {
				setMove(0);
				setStreak(0);
			} else if (getR() && getX() < 1920 - getLen()) {
				setMove(getSpeed());
				setIsLeft(false);
				if (getStreak() <= 0) {
					setStreak(0);
				}
				streak += 1;
			} else if (getL() && 0 < getX()) {
				setMove(-1 * getSpeed());
				setIsLeft(true);
				if (getStreak() >= 0) {
					streak = 0;
				}
				streak -= 1;
			} else {
				setMove(0);
				setStreak(0);
			}
			if (getU() && getD()) {
				setMoveY(0);
			} else if (getU() && getY() > 0 && !getInJump()) {
				setInJump(true);
				setMoveY(-30);
			} else if (!getInJump() && !onPoint()) {
				setInJump(true);
				setMoveY(1);
			}
			if (getInJump()) {
				movey += 1;
			}

			while (collisionVertical()) {
				if (getMoveY() < 0) {
					movey += 1;
				} else if (getMoveY() > 0) {
					movey -= 1;
				}
			}
			if (onPoint()) {
				setInJump(false);
				y += getMoveY();
				setMoveY(0);
			}
			if (getMove() == 0) {
				setStreak(0);
			}
			while (collisionHorizontal()) {
				if (getMove() < 0) {
					move += 1;
				} else if (getMove() > 0) {
					move -= 1;
				}
			}
			if (getX() < 960 || getMove() < 0) {
				x += getMove();
				setScreenX(0);
			} else {
				setScreenX(getMove());
				if (getMove() > 0) {
					distanceCounter++;
				}
			}
			y += getMoveY();
			if (this.getY() > 1080) {
				setHealth(0);
				this.setTypeOfDeath("FellOffEdge");
			}
		}
		powerUp = (collisionVerticalBox() || collisionHorizontalBox());
		powerOx = (collisionVerticalOx() || collisionHorizontalOx());
	}

	private boolean collisionVertical() {
		int[] playerPos = { getX(), getY() + getMoveY(), getLen(), getHig() };
		return (pM.collisionVertical(playerPos));
	}

	private boolean collisionHorizontal() {
		int[] playerPos = { getX() + getMove(), getY() + getMoveY(), getLen(), getHig() };
		return (pM.collisionHorizontal(playerPos));
	}

	private boolean collisionVerticalBox() {
		int[] playerPos = { getX(), getY() + getMoveY(), getLen(), getHig() };
		return (pM.collisionVerticalBox(playerPos));
	}

	private boolean collisionHorizontalBox() {
		int[] playerPos = { getX() + getMove(), getY() + getMoveY(), getLen(), getHig() };
		return (pM.collisionHorizontalBox(playerPos));
	}

	private boolean collisionVerticalOx() {
		int[] playerPos = { getX(), getY() + getMoveY(), getLen(), getHig() };
		return (pM.collisionVerticalOx(playerPos));
	}

	private boolean collisionHorizontalOx() {
		int[] playerPos = { getX() + getMove(), getY() + getMoveY(), getLen(), getHig() };
		return (pM.collisionHorizontalOx(playerPos));
	}

	private boolean onPoint() {
		int[] playerPos = { getX() + getMove(), getY() + getMoveY(), getLen(), getHig() };
		return (pM.onPoint(playerPos));
	}

	public void paint(Graphics g) {
		// Astronaut sprites
		if (getStreak() == 0 && (getImg() == getImgAR2() || getImg() == getImgAR3() || getImg() == getImgAR1())) {
			setImg(getImgAR1());
			g.drawImage(getImgCurrentGun(), getX() + getLen(), getY() + 50, 40, 20, null);
		} else if (getStreak() % 30 <= 15 && getStreak() > 0) {
			setImg(getImgAR2());
			g.drawImage(getImgCurrentGun(), getX() + getLen(), getY() + 50 + 5, 40, 20, null);
		} else if (getStreak() % 30 > 15 && getStreak() > 0) {
			setImg(getImgAR3());
			g.drawImage(getImgCurrentGun(), getX() + getLen(), getY() + 50 + 5, 40, 20, null);
		} else if (getStreak() == 0) {
			setImg(getImgAL1());
			g.drawImage(getImgCurrentGunL(), getX() - 40, getY() + 50, 40, 20, null);
		} else if (getStreak() % 30 <= -15) {
			setImg(getImgAL2());
			g.drawImage(getImgCurrentGunL(), getX() - 40, getY() + 50 + 5, 40, 20, null);
		} else {
			setImg(getImgAL3());
			g.drawImage(getImgCurrentGunL(), getX() - 40, getY() + 50 + 5, 40, 20, null);
		}
		g.drawImage(getImg(), getX(), getY(), getLen(), getHig(), null);

		// Bottom bar
		g.setColor(Color.black);
		g.fillRect(-2, 958, 1924, 124);
		g.setColor(Color.gray);
		g.fillRect(0, 960, 1920, 120);

		// Oxygen bar
		g.drawImage(imgOxygen, 225, 968, 170, 30, null);
		g.setColor(Color.black);
		g.fillRect(18, 1008, 604, 54);
		g.setColor(Color.gray);
		g.fillRect(20, 1010, 600, 50);
		ox -= this.getOxyLost();
		// int[] current = colors[ox/70];
		// g.setColor(new Color(colors[ox][0],colors[ox][1],colors[ox][2]));
		g.setColor(Color.cyan.darker());
		g.fillRect(20, 1010, (int) Math.round(getOx() / 4.0), 50);
		if (getPowerUp()) {
			setPowerUp(false);
			int choice;
			do {
				choice = (int) (Math.random() * 4);
			} while (choice == getLastChoice());
			setLastChoice(choice);
			setImgCurrentGun(images[choice]);
			setImgCurrentGunL(images[choice + 4]);
			if (choice == 0) {
				setCurrentGun("ar");
			} else if (choice == 1) {
				setCurrentGun("pistol");
			} else if (choice == 2) {
				setCurrentGun("shotgun");
			} else if (choice == 3) {
				setCurrentGun("sniper");
			}
		} else if (getPowerOx()) {
			setPowerOx(false);
			ox += 1200;
			if (getOx() > 2401) {
				setOx(2401);
			}
		}

		// Health bar
		g.drawImage(imgHealth, 795, 968, 170, 30, null);
		g.setColor(Color.black);
		g.fillRect(673, 1008, 404, 54);
		g.setColor(Color.gray);
		g.fillRect(675, 1010, 400, 50);
		if (getHealth() <= 50)
			g.setColor(Color.yellow.darker());
		if (getHealth() <= 25)
			g.setColor(Color.red.darker());
		if (getHealth() > 50)
			g.setColor(Color.green.darker());

		g.fillRect(675, 1010, (int) (getHealth() * 4.0), 50);

		// Oxygen death
		if (getOx() <= 1) {
			this.setHealth(this.getHealth() - 5);
			this.setTypeOfDeath("OxyRanOut");
		}

		// Distance counter

		g.drawImage(imgDistance, 1275, 968, 200, 30, null);

		if (getDistanceCounter() > 9 && getDistanceCounter() < 100) {
			setDistanceLeft(1340);
		} else if (getDistanceCounter() > 99 && getDistanceCounter() < 1000) {
			setDistanceLeft(1325);
		} else if (getDistanceCounter() > 999 && getDistanceCounter() < 10000) {
			setDistanceLeft(1310);
		} else if (getDistanceCounter() > 9999 && getDistanceCounter() < 100000) {
			setDistanceLeft(1297);
		} else if (getDistanceCounter() > 99999 && getDistanceCounter() < 1000000) {
			setDistanceLeft(1282);
		}

		g.setColor(Color.black);
		Font f = new Font("Monospaced", Font.BOLD, 50);
		g.setFont(f);
		g.drawString("" + getDistanceCounter(), getDistanceLeft(), 1050);

		// Weapon indicator
		if (getCurrentGun().equals("ar")) {
			imgCurrentInd = imgInds[0];
		} else if (getCurrentGun().equals("pistol")) {
			imgCurrentInd = imgInds[1];
		} else if (getCurrentGun().equals("sniper")) {
			imgCurrentInd = imgInds[2];
		} else if (getCurrentGun().equals("shotgun")) {
			imgCurrentInd = imgInds[3];
		}
		g.drawImage(imgCurrentInd, 1798, 958, 122, 122, null);

		// Loaded indicator

		if (getCurrentGun().equals("ar") || getCurrentGun().equals("pistol")) {
			imgCurrentLoad = imgLoaded;
		} else {
			if (getTimer() == 49 || getTimer() == 50) {
				imgCurrentLoad = imgLoaded;
			} else {
				imgCurrentLoad = imgReloading;
			}
		}

		g.drawImage(imgCurrentLoad, 1657, 958, 142, 122, null);
	}

}
