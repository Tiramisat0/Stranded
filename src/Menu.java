import java.awt.Color;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.event.MouseEvent;
import java.awt.image.BufferedImage;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;

import javax.imageio.ImageIO;

public class Menu {

	private String type;
	private BufferedImage[] buttons = new BufferedImage[8];
	private BufferedImage background;
	private BufferedImage backButton;
	private boolean visibility = true;
	private BufferedImage titleText;
	private final Main m;
	private boolean clickB1, clickB2, clickB3, clickB4, clickLevelB1, clickLevelB2, clickBack, clickPlayAgain, clickEasy, clickMedium, clickHard;

	public boolean getClickB1() {
		return clickB1;
	}

	public void setClickB1(boolean a) {
		clickB1 = a;
	}

	public boolean getClickB2() {
		return clickB2;
	}

	public void setClickB2(boolean a) {
		clickB2 = a;
	}

	public boolean getClickB3() {
		return clickB3;
	}

	public void setClickB3(boolean a) {
		clickB3 = a;
	}

	public boolean getClickB4() {
		return clickB4;
	}

	public void setClickB4(boolean a) {
		clickB4 = a;
	}

	public boolean getLevelB1() {
		return clickLevelB1;
	}

	public void setLevelB1(boolean a) {
		clickLevelB1 = a;
	}

	public boolean getLevelB2() {
		return clickLevelB2;
	}

	public void setLevelB2(boolean a) {
		clickLevelB2 = a;
	}

	public boolean getClickBack() {
		return clickBack;
	}

	public void setClickBack(boolean a) {
		clickBack = a;
	}

	public boolean getClickPlayAgain() {
		return clickPlayAgain;
	}

	public void setClickPlayAgain(boolean a) {
		clickPlayAgain = a;
	}

	public boolean getVisibility() {
		return visibility;
	}

	public boolean getClickEasy() {
		return clickEasy;
	}

	public void setClickEasy(boolean a) {
		clickEasy = a;
	}

	public boolean getClickMedium() {
		return clickMedium;
	}

	public void setClickMedium(boolean a) {
		clickMedium = a;
	}

	public boolean getClickHard() {
		return clickHard;
	}

	public void setClickHard(boolean a) {
		clickHard = a;
	}

	public void setVisibility(boolean a) {
		visibility = a;
	}

	public void setType(String type, int index) {
		//
		if (getType().equals("title")) {
			if (index == 0) {
				setType("play");
			} else if (index == 1) {
				setType("options");
			} else if (index == 2) {
				setType("score");
			} else if (index == 3) {
				System.exit(0);
			}
		} else if (getType().equals("options")) {
			if (index == 4) {
				setType("title");
			}
		} else if (getType().equals("score")) {
			if (index == 4) {
				setType("title");
			}
		} else if (getType().equals("play") || getType().equals("playAgain")) {
			if (index == 4)
				setType("title");
			if (index == 5)
				setType("InfiniteMode");
		} else if (index == 7)
			setType("playAgain");
	}

	public Menu(Main m) {
		setType("title");
		try {
			this.buttons[0] = ImageIO.read(new File("Assets/Buttons/titleB1.png"));
			this.buttons[1] = ImageIO.read(new File("Assets/Buttons/titleB2.png"));
			this.buttons[2] = ImageIO.read(new File("Assets/Buttons/titleB3.png"));
			this.buttons[3] = ImageIO.read(new File("Assets/Buttons/titleB4.png"));
			this.background = ImageIO.read(new File("Assets/Backgrounds/titlebackground.png"));
		} catch (IOException e) {
			System.out.println("Image error");
		}
		this.m = m;
	}

	public void MouseClicked(MouseEvent e) {
		// This checks to see which key was pressed, and then sets the appropriate
		// Boolean to true
		if (e.getButton() == MouseEvent.BUTTON1) {
			System.out.println("OK");
		}
	}

	public String getType() {
		return type;
	}

	public void setType(String type) {
		this.type = type;
	}

	public void paint(Graphics g, Astronaut a) throws IOException {

		Graphics g2d = (Graphics2D) g;

		if (getType().equals("title")) {
			setVisibility(true);
			g2d.drawImage(background = ImageIO.read(new File("Assets/Backgrounds/titleBackground.png")), 0, 0, 1920, 1080, null);
			g2d.setColor(Color.lightGray);
			g2d.fillRect(410, 50, 1000, 160);
			g2d.setColor(Color.black);
			g2d.drawRect(410, 50, 1000, 160);
			g2d.drawImage(buttons[0], 810, 200, 200, 200, null);
			g2d.drawImage(buttons[1], 810, 350, 200, 200, null);
			g2d.drawImage(buttons[2], 810, 500, 200, 200, null);
			g2d.drawImage(buttons[3], 810, 650, 200, 200, null);
			if (getClickB1()) {
				g2d.drawImage(buttons[0] = ImageIO.read(new File("Assets/Buttons/titleB1Click.png")), 810, 200, 200, 200, null);
			} else {
				g2d.drawImage(buttons[0] = ImageIO.read(new File("Assets/Buttons/titleB1.png")), 810, 200, 200, 200, null);
			}
			if (getClickB2()) {
				g2d.drawImage(buttons[1] = ImageIO.read(new File("Assets/Buttons/titleB2Click.png")), 810, 350, 200, 200, null);
			} else {
				g2d.drawImage(buttons[1] = ImageIO.read(new File("Assets/Buttons/titleB2.png")), 810, 350, 200, 200, null);
			}
			if (getClickB3()) {
				g2d.drawImage(buttons[2] = ImageIO.read(new File("Assets/Buttons/titleB3Click.png")), 810, 500, 200, 200, null);
			} else {
				g2d.drawImage(buttons[2] = ImageIO.read(new File("Assets/Buttons/titleB3.png")), 810, 500, 200, 200, null);
			}
			if (getClickB4()) {
				g2d.drawImage(buttons[3] = ImageIO.read(new File("Assets/Buttons/titleB4Click.png")), 810, 650, 200, 200, null);
			} else {
				g2d.drawImage(buttons[3] = ImageIO.read(new File("Assets/Buttons/titleB4.png")), 810, 650, 200, 200, null);
			}
			g2d.drawImage(titleText, 510, 60, 800, 140, null);
			try {
				titleText = ImageIO.read(new File("Assets/Backgrounds/titleText.png"));
			} catch (IOException e) {
				System.out.println("Image error");
			}

		} else if (getType().equals("play")) {
			setVisibility(true);
			g2d.drawImage(background = ImageIO.read(new File("Assets/Backgrounds/TutorialBackground.png")), 0, 0, 1920, 1080, null);
			if (getLevelB1()) {
				g2d.drawImage(buttons[5] = ImageIO.read(new File("Assets/Buttons/titleB1Click.png")), 1460, 900, 200, 200, null);
			} else {
				g2d.drawImage(buttons[5] = ImageIO.read(new File("Assets/Buttons/titleB1.png")), 1460, 900, 200, 200, null);
			}
			if (getClickBack()) {
				g2d.drawImage(buttons[4] = ImageIO.read(new File("Assets/Buttons/backClick.png")), 260, 900, 200, 200, null);
			} else {
				g2d.drawImage(buttons[4] = ImageIO.read(new File("Assets/Buttons/back.png")), 260, 900, 200, 200, null);
			}
			if (m.getGamemode().equals("easy")) {
				g2d.setColor(Color.green.darker());
				g2d.fillRect(400, 875, 240, 60);
				g2d.setColor(Color.gray);
				g2d.fillRect(800, 875, 350, 60);
				g2d.fillRect(1310, 875, 240, 60);
			}
			if (m.getGamemode().equals("medium")) {
				g2d.setColor(Color.yellow.darker());
				g2d.fillRect(800, 875, 350, 60);
				g2d.setColor(Color.gray);
				g2d.fillRect(400, 875, 240, 60);
				g2d.fillRect(1310, 875, 240, 60);
			}
			if (m.getGamemode().equals("hard")) {
				g2d.setColor(Color.red.darker());
				g2d.fillRect(1310, 875, 240, 60);
				g2d.setColor(Color.gray);
				g2d.fillRect(800, 875, 350, 60);
				g2d.fillRect(400, 875, 240, 60);
			}
			if (getClickEasy()) {
				g2d.setColor(Color.darkGray);
				g2d.fillRect(400, 875, 240, 60);
			}
			if (getClickMedium()) {
				g2d.setColor(Color.darkGray);
				g2d.fillRect(800, 875, 350, 60);
			}
			if (getClickHard()) {
				g2d.setColor(Color.darkGray);
				g2d.fillRect(1310, 875, 240, 60);
			}
			g2d.drawImage(background = ImageIO.read(new File("Assets/Backgrounds/TutorialBackground2.png")), 0, 0, 1920, 1080, null);

		} else if (getType().equals("options")) {
			setVisibility(true);
			g2d.drawImage(background = ImageIO.read(new File("Assets/Backgrounds/InformationMenu.png")), 0, 0, 1920, 1080, null);
			if (getClickBack()) {
				g2d.drawImage(buttons[4] = ImageIO.read(new File("Assets/Buttons/backClick.png")), 860, 870, 200, 200, null);
			} else {
				g2d.drawImage(buttons[4] = ImageIO.read(new File("Assets/Buttons/back.png")), 860, 870, 200, 200, null);
			}

		} else if (getType().equals("score")) {
			// Draw Background
			setVisibility(true);
			g2d.drawImage(background = ImageIO.read(new File("Assets/Backgrounds/scorebackground.png")), 0, 0, 1920, 1080, null);

			// Get high scores
			FileReader fr = new FileReader("High Scores.txt");
			BufferedReader br = new BufferedReader(fr);
			String line;

			for (int i = 0; i < 5; i++) {
				Font scoreFont = new Font("Monospaced", Font.BOLD, 50);
				g.setFont(scoreFont);
				g2d.drawString((i + 1) + ". " + br.readLine() + " points", 780, 300 + (i * 125));
			}

			br.close();

			// Back button
			if (getClickBack()) {
				g2d.drawImage(buttons[4] = ImageIO.read(new File("Assets/Buttons/backClick.png")), 860, 850, 200, 200, null);
			} else {
				g2d.drawImage(buttons[4] = ImageIO.read(new File("Assets/Buttons/back.png")), 860, 850, 200, 200, null);
			}
		} else if (getType().equals("InfiniteMode")) {
			setVisibility(false);
		} else if (getType().equals("playAgain")) {
			setVisibility(true);
			if (m.a.getTypeOfDeath().equals("EnemyKill")) {
				g2d.drawImage(background = ImageIO.read(new File("Assets/Backgrounds/EnemyKill.png")), 0, 0, 1920, 1080, null);

				g2d.setColor(Color.green);
				Font scoreFont = new Font("Monospaced", Font.BOLD, 50);
				g.setFont(scoreFont);
				g2d.drawString("Score: " + a.getDistanceCounter() + " points", 720, 950);
			} else if (m.a.getTypeOfDeath().equals("FellOffEdge")) {
				g2d.drawImage(background = ImageIO.read(new File("Assets/Backgrounds/FellOffEdge.png")), 0, 0, 1920, 1080, null);

				g2d.setColor(Color.green);
				Font scoreFont = new Font("Monospaced", Font.BOLD, 50);
				g.setFont(scoreFont);
				g2d.drawString("Score: " + a.getDistanceCounter() + " points", 720, 950);
			} else if (m.a.getTypeOfDeath().equals("OxyRanOut")) {
				g2d.drawImage(background = ImageIO.read(new File("Assets/Backgrounds/OxyRanOut.png")), 0, 0, 1920, 1080, null);

				g2d.setColor(Color.green);
				Font scoreFont = new Font("Monospaced", Font.BOLD, 50);
				g.setFont(scoreFont);
				g2d.drawString("Score: " + a.getDistanceCounter() + " points", 720, 950);
			}

			if (getClickBack()) {
				g2d.drawImage(buttons[4] = ImageIO.read(new File("Assets/Buttons/backClick.png")), 860, 700, 200, 200, null);
			} else {
				g2d.drawImage(buttons[4] = ImageIO.read(new File("Assets/Buttons/back.png")), 860, 700, 200, 200, null);
			}

			if (getClickPlayAgain()) {
				g2d.drawImage(buttons[7] = ImageIO.read(new File("Assets/Buttons/PlayAgainClick.png")), 760, 450, 400, 400, null);
			} else {
				g2d.drawImage(buttons[7] = ImageIO.read(new File("Assets/Buttons/PlayAgain.png")), 760, 450, 400, 400, null);
			}
		}
	}
}