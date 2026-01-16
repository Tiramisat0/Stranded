import java.awt.Color;
import java.awt.Graphics;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;

import javax.imageio.ImageIO;

public class PlatformManager {
	private int[] lg = { 1920, 910, 240, 60 };
	private int[] l1 = { 1920, 670, 240, 60 };
	private int[] l2 = { 1920, 430, 240, 60 };
	private int[] l3 = { 1920, 190, 240, 60 };
	private int rightMost = 1920;
	private BufferedImage imgPowerUp;
	private BufferedImage imgOx;
	private BufferedImage platform;
	private EnemyList enemies = new EnemyList();
	private double oxySpawnRate;
	// Create new Queue for platforms
	PlatformQueue pQ = new PlatformQueue();
	private int g = 0;
	private int lev1 = 0;
	private int lev2 = 0;

	public double getOxySpawnRate() {
		return oxySpawnRate;
	}

	public void setOxySpawnRate(double a) {
		oxySpawnRate = a;
	}

	public EnemyList getEnemies() {
		return enemies;
	}

	public void setEnemies(EnemyList enemies) {
		this.enemies = enemies;
	}

	// Constructor for platforms
	public class Platform {
		// Variables for left coordinate, top coordinate, length, width
		public int x = 0;
		public int y = 570;
		public int len = 5;
		public int hig = -1;
		public int box = 0;
		public int ox = 0;

		// Constructor that takes the 4 inputs
		public Platform(int x, int y, int len, int wid) {
			this.x = x;
			this.y = y;
			this.len = len;
			this.hig = wid;
			if (Math.random() < getOxySpawnRate()) {
				box = 1;
			} else if (Math.random() < getOxySpawnRate()) {
				ox = 1;
			}
		}

		// Constructor that takes an array
		public Platform(int[] fields) {
			this.x = fields[0];
			this.y = fields[1];
			this.len = fields[2];
			this.hig = fields[3];
		}

		// Return the dimensions of an instance
		public int[] getDimensions() {
			int[] retDim = new int[4];
			retDim[0] = x;
			retDim[1] = y;
			retDim[2] = len;
			retDim[3] = hig;
			return (retDim);
		}

		// Paint method
		public void paint(Graphics g) {
			// g.setColor(Color.pink.darker());
			g.setColor(Color.magenta.darker());
			g.drawImage(platform, x, y, len, hig, null);
			if (box == 1) {
				g.setColor(Color.black);
				g.fillRect(x + 98, y - 92, 44, 44);
				g.drawImage(imgPowerUp, x + 100, y - 90, 40, 40, null);
			} else if (ox == 1) {
				g.drawImage(imgOx, x + 100, y - 90, 60, 60, null);
			}
		}
	}

	// Queue to store instances of platforms
	public class PlatformQueue {
		// Node for front and end of list
		private Node front;
		private Node rear;

		class Node {
			Platform info;
			int box = 0;
			Node link;

			Node(Platform i, Node n) {
				info = i;
				link = n;
			}
		}

		// Attach platform to the end of the list
		public void enque(Platform info) {
			Node temp = new Node(info, null);
			if (rear == null) {
				front = rear = temp;
			} else {
				rear = rear.link = temp;
			}
		}

		// Remove platform from the list
		public Platform deque() {
			Platform infoRet = front.info;
			front = front.link;
			return (infoRet);
		}

		// Check front of list
		public Platform peek() {
			return (front.info);
		}

		public Platform peekPos(int pos) {
			Node temp = front;
			for (int i = 0; i != pos; i += 1) {
				temp = temp.link;
			}
			return (temp.info);
		}

		// Test if line is empty
		public boolean isEmpty() {
			return (front == null);
		}

		// Print platforms
		public void printList() {
			for (Node temp = front; temp != null; temp = temp.link) {
			}
		}

		public boolean collisionVertical(int[] posList) {
			boolean colission = false;
			for (Node temp = front; temp != null; temp = temp.link) {
				int inX = posList[0];
				int inY = posList[1];
				int inLen = posList[2];
				int inHig = posList[3];
				Platform plat = temp.info;
				if (!((inX + inLen <= plat.x) || (inX >= plat.x + plat.len)) && ((inY > plat.y && inY < plat.y + plat.hig) || (inY + inHig > plat.y && inY + inHig < plat.y + plat.hig))) {
					colission = (true);
				}
			}
			boolean ret = colission;
			return (ret);
		}

		public boolean collisionHorizontal(int[] posList) {
			boolean colission = false;
			for (Node temp = front; temp != null; temp = temp.link) {
				int inX = posList[0];
				int inY = posList[1];
				int inLen = posList[2];
				int inHig = posList[3];
				Platform plat = temp.info;
				if (!((inY >= plat.y + plat.hig) || (inY + inHig <= plat.y)) && (((inX + inLen > plat.x) && (inX + inLen < plat.x + plat.len)) || ((inX < plat.x + plat.len) && (inX > plat.x)))) {
					colission = (true);
				}
			}
			boolean ret = colission;
			return (ret);
		}

		public boolean collisionVerticalBox(int[] posList) {
			boolean colission = false;
			for (Node temp = front; temp != null; temp = temp.link) {
				int inX = posList[0];
				int inY = posList[1];
				int inLen = posList[2];
				int inHig = posList[3];
				Platform plat = temp.info;
				if (plat.box == 1 && !((inX + inLen <= plat.x + 98) || (inX >= plat.x + 98 + 44)) && ((inY > plat.y - 92 && inY < plat.y - 92 + 44) || (inY + inHig > plat.y - 92 && inY + inHig < plat.y - 92 + 44))) {
					colission = (true);
					plat.box = 0;
				}
			}
			boolean ret = colission;
			return (ret);
		}

		public boolean collisionHorizontalBox(int[] posList) {
			boolean colission = false;
			for (Node temp = front; temp != null; temp = temp.link) {
				int inX = posList[0];
				int inY = posList[1];
				int inLen = posList[2];
				int inHig = posList[3];
				Platform plat = temp.info;
				if (plat.box == 1 && !((inY >= plat.y - 92 + 44) || (inY + inHig <= plat.y - 92)) && (((inX + inLen >= plat.x + 98) && (inX + inLen <= plat.x + 98 + 44)) || ((inX <= plat.x + 98 + 44) && (inX >= plat.x + 98)))) {
					colission = (true);
					plat.box = 0;
				}
			}
			boolean ret = colission;
			return (ret);
		}

		public boolean collisionVerticalOx(int[] posList) {
			boolean colission = false;
			for (Node temp = front; temp != null; temp = temp.link) {
				int inX = posList[0];
				int inY = posList[1];
				int inLen = posList[2];
				int inHig = posList[3];
				Platform plat = temp.info;
				if (plat.ox == 1 && !((inX + inLen <= plat.x + 98) || (inX >= plat.x + 98 + 44)) && ((inY > plat.y - 92 && inY < plat.y - 92 + 44) || (inY + inHig > plat.y - 92 && inY + inHig < plat.y - 92 + 44))) {
					colission = (true);
					plat.ox = 0;
				}
			}
			boolean ret = colission;
			return (ret);
		}

		public boolean collisionHorizontalOx(int[] posList) {
			boolean colission = false;
			for (Node temp = front; temp != null; temp = temp.link) {
				int inX = posList[0];
				int inY = posList[1];
				int inLen = posList[2];
				int inHig = posList[3];
				Platform plat = temp.info;
				if (plat.ox == 1 && !((inY >= plat.y - 92 + 44) || (inY + inHig <= plat.y - 92)) && (((inX + inLen >= plat.x + 98) && (inX + inLen <= plat.x + 98 + 44)) || ((inX <= plat.x + 98 + 44) && (inX >= plat.x + 98)))) {
					colission = (true);
					plat.ox = 0;
				}
			}
			boolean ret = colission;
			return (ret);
		}

		public boolean onPoint(int[] posList) {
			boolean onPoint = false;
			for (Node temp = front; temp != null; temp = temp.link) {
				int inX = posList[0];
				int inY = posList[1];
				int inLen = posList[2];
				int inHig = posList[3];
				Platform plat = temp.info;
				if (!((inX + inLen <= plat.x) || (inX >= plat.x + plat.len)) && (inY + inHig == plat.y)) {
					onPoint = (true);
				}
			}
			return (onPoint);
		}

		public void move(int move) {
			for (Node temp = front; temp != null; temp = temp.link) {
				Platform plat = temp.info;
				plat.x -= move;
			}
			rightMost -= move;
		}

		public void paint(Graphics g) {
			for (Node temp = front; temp != null; temp = temp.link) {
				temp.info.paint(g);
			}
		}

		public int onEdge() {
			return (rear.info.y + rear.info.len);
		}

		public void prune() {
			for (Node temp = front; temp != null; temp = temp.link) {
				if (temp.info.x + temp.info.len < 0) {
					front = temp.link;
				}
			}
		}
	}

	public PlatformQueue getPlatQueue() {
		return (pQ);
	}

	public void levelMaker(int rM) {
		if (g == 3) {
			pQ.enque(new Platform(rM, lg[1], lg[2], lg[3]));
			g = 0;
		} else if (0.3 < Math.random()) {
			pQ.enque(new Platform(rM, lg[1], lg[2], lg[3]));
			g = 0;
			if (Math.random() > 0.7) {
				enemies.addAtFront(new Enemy(rM + 160, lg[1] - 120, this));
			}
		} else {
			g += 1;
		}
		if (g >= 2) {
			pQ.enque(new Platform(rM, l1[1], l1[2], l1[3]));
			lev1 = 1;
		} else if (0.5 < Math.random()) {
			pQ.enque(new Platform(rM, l1[1], l1[2], l1[3]));
			lev1 = 1;
			if (Math.random() > 0.7) {
				enemies.addAtFront(new Enemy(rM + 160, l1[1] - 120, this));
			}
		} else {
			lev1 = 0;
		}
		if (0.5 < Math.random() && lev1 == 1) {
			pQ.enque(new Platform(rM, l2[1], l2[2], l2[3]));
			lev2 = 1;
			if (Math.random() > 0.7) {
				enemies.addAtFront(new Enemy(rM + 160, l2[1] - 120, this));
			}

		} else {
			lev2 = 0;
		}
		if (0.5 < Math.random() && lev2 == 1) {
			pQ.enque(new Platform(rM, l3[1], l3[2], l3[3]));
			if (Math.random() > 0.7) {
				enemies.addAtFront(new Enemy(rM + 160, l3[1] - 120, this));
			}
		}
		rightMost += 240;
	}

	public PlatformManager() {
		try {
			imgPowerUp = ImageIO.read(new File("Assets/Question.jpg"));
			imgOx = ImageIO.read(new File("Assets/Ox.png"));
			platform = ImageIO.read(new File("Assets/Platform Full.png"));
		} catch (IOException e) {
			System.out.println("There's an issue at hand");
		}
		pQ.enque(new Platform(0, 910, 240, 60));
		pQ.enque(new Platform(240, 910, 240, 60));
		pQ.enque(new Platform(480, 910, 240, 60));
		pQ.enque(new Platform(720, 910, 240, 60));
		pQ.enque(new Platform(960, 910, 240, 60));
		pQ.enque(new Platform(1200, 910, 240, 60));
		pQ.enque(new Platform(1440, 910, 240, 60));
		pQ.enque(new Platform(1680, 910, 240, 60));
	}

	public boolean collisionVertical(int[] posList) {
		return (pQ.collisionVertical(posList));
	}

	public boolean collisionHorizontal(int[] posList) {
		return (pQ.collisionHorizontal(posList));
	}

	public boolean collisionVerticalBox(int[] posList) {
		return (pQ.collisionVerticalBox(posList));
	}

	public boolean collisionHorizontalBox(int[] posList) {
		return (pQ.collisionHorizontalBox(posList));
	}

	public boolean collisionVerticalOx(int[] posList) {
		return (pQ.collisionVerticalOx(posList));
	}

	public boolean collisionHorizontalOx(int[] posList) {
		return (pQ.collisionHorizontalOx(posList));
	}

	public boolean onPoint(int[] posList) {
		return (pQ.onPoint(posList));
	}

	public void paint(Graphics g) {
		pQ.paint(g);
	}

	public void move(int move) {
		if (rightMost <= 1940) {
			levelMaker(rightMost);
		}
		pQ.move(move);
	}
}
