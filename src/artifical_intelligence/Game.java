package artifical_intelligence;

import java.awt.BasicStroke;
import java.awt.Color;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.Image;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.ConcurrentModificationException;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.Random;

import javax.swing.ImageIcon;
import javax.swing.JFrame;
import javax.swing.JLayeredPane;
import javax.swing.JPanel;

public class Game {

    static JFrame gameFrame;
    static JLayeredPane layeredPane;

    static JPanel backgroundPanel;
    static JPanel streetPanel;
    static JPanel[] street = new JPanel[3];

    // Ressourcen
    static Image playerImg;
    static Image[] carImg = new Image[6];
    static Image[] treeImg = new Image[6];
    String dir = "C:\\Users\\jonas\\Documents\\Cars\\";

    // Spieler
    static int playerPos = 1;
    static int targetLane = 1;
    static boolean isChangingLane = false;

    // Game
    static long score = 1;
    static int gameSpeed = 5;

    // Straßenlinien
    static int roadOffset = 0;

    //KI
    static int KIGeneration = 1;
    static long topScore = 0;
    static int generationLeader = 1;
    
    // Objekte
    static List<Obstacle> obstacles = new ArrayList<>();
    static List<Tree> trees = new ArrayList<>();

    static Random random = new Random();
    
    static LocalTime startTime;
    
    static long totalScore = 0;

    public void startGame() {
    	
        startTime = LocalTime.now();
    	
        loadRes();

        gameFrame = new GameFrame();

        layeredPane = new JLayeredPane();
        layeredPane.setBounds(0, 0, 800, 1050);
        gameFrame.setContentPane(layeredPane);

        addPanels();

        gameFrame.setVisible(true);

        new Thread(new UpdateGame()).start();
    }

    private void loadRes() {

        playerImg = new ImageIcon(dir + "Bike.png").getImage();

        for (int i = 0; i < carImg.length; i++) {
            carImg[i] = new ImageIcon(dir + "Car" + (i + 1) + ".png").getImage();
            treeImg[i] = new ImageIcon(dir + "Tree" + (i + 1) + ".png").getImage();
        }
    }

    private void addPanels() {

        // ---------------- BACKGROUND ----------------
        backgroundPanel = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);

                try {
                	try {
	                    for (Tree t : Game.trees) {
	                        g.drawImage(
	                                Game.treeImg[t.type],
	                                t.x,
	                                t.y,
	                                90,
	                                120,
	                                null
	                        );
	                    }
	                } catch (ConcurrentModificationException e1) {
	                    System.err.println(e1);
	                }
                } catch (NoSuchElementException e2) {
                    System.err.println(e2);
                }
            }
        };

        backgroundPanel.setBounds(0, 0, 784, 1050);
        backgroundPanel.setBackground(new Color(0, 50, 0));
        backgroundPanel.setLayout(null);

        // ---------------- STREET ----------------
        streetPanel = new JPanel();
        streetPanel.setBounds(98, 0, 588, 1050);
        streetPanel.setLayout(null);
        streetPanel.setBackground(Color.DARK_GRAY);

        for (int i = 0; i < street.length; i++) {

            final int lane = i;

            street[i] = new JPanel() {

                @Override
                protected void paintComponent(Graphics g) {
                    super.paintComponent(g);
                    Graphics2D g2 = (Graphics2D) g;

                    drawRoadLines(g2);

                    if (Game.playerPos == lane) {
                        g.drawImage(playerImg, 74, 900, 49, 98, null);
                    }
                    
                    try {
	                    for (Obstacle o : Game.obstacles) {
	                        if (o.row == lane) {
	                            g.drawImage(
	                                    Game.carImg[o.carType],
	                                    55,
	                                    o.yPos,
	                                    80,
	                                    130,
	                                    null
	                            );
	                        }
	                    }
                    } catch(ConcurrentModificationException e) {
                    	System.err.println(e);
                    }
                }

                private void drawRoadLines(Graphics2D g2) {

                    g2.setColor(Color.WHITE);
                    g2.setStroke(new BasicStroke(8));

                    if (lane == 0) g2.drawLine(0, 0, 0, 1050);
                    if (lane == 2) g2.drawLine(196, 0, 196, 1050);

                    float[] dash = {40, 40};
                    g2.setStroke(new BasicStroke(6, BasicStroke.CAP_BUTT,
                            BasicStroke.JOIN_BEVEL, 0, dash, 0));

                    for (int y = -200 + Game.roadOffset; y < getHeight(); y += 200) {
                        if (lane <= 1) {
                            g2.drawLine(196, y, 196, y + 100);
                        }
                    }
                }
            };

            street[i].setBounds(i * 196, 0, 196, 1050);
            street[i].setBackground(Color.DARK_GRAY);
            streetPanel.add(street[i]);
        }

        // ---------------- LAYERING ----------------
        layeredPane.add(backgroundPanel, JLayeredPane.DEFAULT_LAYER);
        layeredPane.add(streetPanel, JLayeredPane.PALETTE_LAYER);
    }
}