package main;

import java.awt.Color;
import java.awt.Dimension;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.Toolkit;
import javax.swing.JPanel;
import darwin1.player;
import object.Box;
import tile.TileManager; 

public class GamePanel extends JPanel implements Runnable {

    public final int originalTileSize = 16; 
    public final int scale = 4;
    public final int tileSize = originalTileSize * scale; 
    public final int maxScreenCol = 16;
    public final int maxScreenRow = 12; 
    public final int screenWidth = tileSize * maxScreenCol; 
    public final int screenHeight = tileSize * maxScreenRow; 

    public int maxWorldCol = 100; 
    public final int maxWorldRow = 12;  

    public Thread gameThread; 
    public KeyHandler keyH = new KeyHandler(this);
    
    public environment.Stage currentStage; 
    
    public TileManager tileM; 
    public player player1; 
    public UI ui = new UI(this);
    
    // ✨ Idinagdag ang Sound Engine
    public Sound music = new Sound();
    public Sound se = new Sound();
    
    public Box objBox[] = new Box[10]; 
    public object.Umbrella objUmb[] = new object.Umbrella[10];
    public object.Coin objCoin[] = new object.Coin[50]; 
    public object.Flag objFlag[] = new object.Flag[5]; 
    
    public int currentStageScore = 0;     
    public int accumulatedTotalScore = 0; 
    
    public AssetSetter aSetter = new AssetSetter(this);

    public int cameraX = 0;
    public int cameraY = 0; 
    
    public int gameState;
    public final int titleState = 0; 
    public final int playState = 1;  
    public final int finishState = 2; 
    public final int gameOverState = 3; 
    public final int pauseState = 4; 
    
    public GamePanel() {
        Dimension screenSize = Toolkit.getDefaultToolkit().getScreenSize();
        this.setPreferredSize(new Dimension(screenSize.width, screenSize.height));
        
        this.setBackground(Color.black);
        this.setDoubleBuffered(true); 
        this.addKeyListener(keyH);
        this.setFocusable(true);
        
        gameState = playState; 
        
        this.currentStage = new environment.Stage1Seaside(this);
        this.tileM = new TileManager(this); 
        this.player1 = new player(this, keyH); 
        
        aSetter.setObjects(1); 
    }

    public void startGameThread() {
        if (gameThread == null) {
            gameThread = new Thread(this);
            gameThread.start();
        }
    }

    @Override
    public void run() {
        double drawInterval = 1000000000 / 60;
        double delta = 0;
        long lastTime = System.nanoTime();
        long currentTime;

        while (gameThread != null) {
            currentTime = System.nanoTime();
            delta += (currentTime - lastTime) / drawInterval;
            lastTime = currentTime;

            if (delta >= 1) {
                update();
                repaint(); 
                delta--;
            } else {
                try {
                    Thread.sleep(1); 
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
            }
        }
    }
    
    public void update() {
        if (gameState == pauseState || gameState == finishState || gameState == gameOverState) {
            return; 
        }

        if (player1 != null) {
            player1.update();
        }
        
        for (int i = 0; i < objCoin.length; i++) {
            if (objCoin[i] != null) {
                objCoin[i].update();
            }
        }
        
        if (player1 != null && player1.worldX > (screenWidth / 3)) {
            cameraX = (int)player1.worldX - (screenWidth / 3);
        } else {
            cameraX = 0;
        }
        
        if (cameraX < 0) cameraX = 0;
        
        if (currentStage != null && currentStage.worldWidth > 0) {
            if (cameraX > currentStage.worldWidth - screenWidth) {
                cameraX = currentStage.worldWidth - screenWidth;
            }
        }
        cameraY = 0;
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D g2 = (Graphics2D)g;
        
        g2.setRenderingHint(java.awt.RenderingHints.KEY_INTERPOLATION, java.awt.RenderingHints.VALUE_INTERPOLATION_NEAREST_NEIGHBOR);
        g2.setRenderingHint(java.awt.RenderingHints.KEY_ANTIALIASING, java.awt.RenderingHints.VALUE_ANTIALIAS_OFF);
        
        double scaleX = (double) getWidth() / screenWidth;
        double scaleY = (double) getHeight() / screenHeight;
        g2.scale(scaleX, scaleY);
        
        if (gameState == playState || gameState == finishState || gameState == pauseState) {
            if (currentStage != null) currentStage.draw(g2); 
            if (tileM != null) tileM.draw(g2);

            for (int i = 0; i < objFlag.length; i++) { if (objFlag[i] != null) objFlag[i].draw(g2); }
            for (int i = 0; i < objBox.length; i++) { if (objBox[i] != null) objBox[i].draw(g2, this); }
            for (int i = 0; i < objCoin.length; i++) { if (objCoin[i] != null) objCoin[i].draw(g2); }
            for (int i = 0; i < objUmb.length; i++) { if (objUmb[i] != null) objUmb[i].draw(g2, this); }

            if (player1 != null) player1.draw(g2);
        }
        
        if (ui != null) ui.draw(g2);

        g2.dispose();
    }
    
    // ✨ MUSIC AND SOUND EFFECTS METHODS
    public void playMusic(int i) {
        music.setFile(i);
        music.play();
        music.loop();
    }
    
    public void stopMusic() {
        music.stop();
    }
    
    public void playSE(int i) {
        se.setFile(i);
        se.play();
    }
}