package artifical_intelligence;

import java.awt.BasicStroke;
import java.awt.Color;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.Image;
import java.awt.RenderingHints;
import java.awt.image.BufferedImage;
import java.io.File;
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
    // Ordner mit den Grafiken, relativ zum Projektordner
    static final String dir = "res";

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

        Color[] carColors = {
                new Color(30, 60, 200), new Color(30, 30, 30), new Color(235, 235, 235),
                new Color(120, 200, 80), new Color(140, 140, 150), new Color(200, 30, 30)
        };

        playerImg = loadImage("Bike.png", 49, 98, new Color(240, 130, 40), false);

        for (int i = 0; i < carImg.length; i++) {
            carImg[i] = loadImage("Car" + (i + 1) + ".png", 80, 130, carColors[i], false);
            treeImg[i] = loadImage("Tree" + (i + 1) + ".png", 90, 120, new Color(40, 110 + i * 15, 40), true);
        }
    }

    // Lädt eine Grafik aus dem Ordner res. Fehlt sie, wird eine einfache Ersatzgrafik gezeichnet,
    // damit das Spiel auch ohne die Bilddateien läuft.
    private static Image loadImage(String name, int width, int height, Color color, boolean isTree) {

        File file = new File(dir, name);
        if (file.isFile()) {
            return new ImageIcon(file.getPath()).getImage();
        }

        BufferedImage img = new BufferedImage(width, height, BufferedImage.TYPE_INT_ARGB);
        Graphics2D g = img.createGraphics();
        g.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

        if (isTree) {
            g.setColor(new Color(90, 60, 30));
            g.fillRect(width / 2 - 6, height * 2 / 3, 12, height / 3);
            g.setColor(color);
            g.fillOval(0, 0, width, height * 3 / 4);
        } else {
            int w = width * 3 / 4;
            int x = (width - w) / 2;
            g.setColor(color);
            g.fillRoundRect(x, 0, w, height, w / 2, w / 2);
            g.setColor(new Color(40, 40, 50));
            g.fillRoundRect(x + w / 6, height / 4, w * 2 / 3, height / 5, 8, 8);
        }

        g.dispose();
        return img;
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