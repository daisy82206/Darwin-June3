package main;

import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;

public class KeyHandler implements KeyListener {
    
    GamePanel gp;
    public boolean upPressed, downPressed, leftPressed, rightPressed;

    public KeyHandler(GamePanel gp) {
        this.gp = gp;
    }

    @Override
    public void keyTyped(KeyEvent e) {}

    @Override
    public void keyPressed(KeyEvent e) {
        int code = e.getKeyCode();

        if (gp.gameState == gp.playState) {
            if (code == KeyEvent.VK_W || code == KeyEvent.VK_UP) upPressed = true;
            if (code == KeyEvent.VK_S || code == KeyEvent.VK_DOWN) downPressed = true;
            if (code == KeyEvent.VK_A || code == KeyEvent.VK_LEFT) leftPressed = true;
            if (code == KeyEvent.VK_D || code == KeyEvent.VK_RIGHT) rightPressed = true;
            
            if (code == KeyEvent.VK_P || code == KeyEvent.VK_ESCAPE) {
                gp.gameState = gp.pauseState;
                gp.ui.commandNum = 0; 
            }
        }
        else if (gp.gameState == gp.pauseState) {
            if (code == KeyEvent.VK_W || code == KeyEvent.VK_UP) {
                gp.ui.commandNum--;
                if (gp.ui.commandNum < 0) gp.ui.commandNum = 1;
            }
            if (code == KeyEvent.VK_S || code == KeyEvent.VK_DOWN) {
                gp.ui.commandNum++;
                if (gp.ui.commandNum > 1) gp.ui.commandNum = 0;
            }
            if (code == KeyEvent.VK_ENTER) {
                if (gp.ui.commandNum == 0) {
                    gp.gameState = gp.playState; 
                }
                else if (gp.ui.commandNum == 1) {
                    // ✨ Patayin ang music kapag nag-QUIT
                    gp.stopMusic(); 
                    gp.gameThread = null; 
                    java.awt.Window win = javax.swing.SwingUtilities.getWindowAncestor(gp);
                    if (win != null) win.dispose();
                    new MainMenu().setVisible(true); 
                }
            }
            if (code == KeyEvent.VK_P || code == KeyEvent.VK_ESCAPE) {
                gp.gameState = gp.playState; 
            }
        }
        else if (gp.gameState == gp.finishState) {
            if (code == KeyEvent.VK_W || code == KeyEvent.VK_UP) {
                gp.ui.commandNum--;
                if (gp.ui.commandNum < 0) gp.ui.commandNum = 1;
            }
            if (code == KeyEvent.VK_S || code == KeyEvent.VK_DOWN) {
                gp.ui.commandNum++;
                if (gp.ui.commandNum > 1) gp.ui.commandNum = 0;
            }
            if (code == KeyEvent.VK_ENTER) {
                if (gp.ui.commandNum == 0) {
                    gp.accumulatedTotalScore += gp.currentStageScore; 
                    gp.currentStageScore = 0; 
                    gp.aSetter.setObjects(2); 
                    gp.player1.setDefaultValues(); 
                    gp.gameState = gp.playState; 
                }
                else if (gp.ui.commandNum == 1) {
                    // ✨ Patayin ang music kapag nag-EXIT TO MAIN MENU
                    gp.stopMusic(); 
                    gp.gameThread = null; 
                    java.awt.Window win = javax.swing.SwingUtilities.getWindowAncestor(gp);
                    if (win != null) win.dispose();
                    new MainMenu().setVisible(true); 
                }
            }
        }
        else if (gp.gameState == gp.gameOverState) {
            if (code == KeyEvent.VK_W || code == KeyEvent.VK_UP) {
                gp.ui.commandNum--;
                if (gp.ui.commandNum < 0) gp.ui.commandNum = 1;
            }
            if (code == KeyEvent.VK_S || code == KeyEvent.VK_DOWN) {
                gp.ui.commandNum++;
                if (gp.ui.commandNum > 1) gp.ui.commandNum = 0;
            }
            if (code == KeyEvent.VK_ENTER) {
                if (gp.ui.commandNum == 0) {
                    gp.player1.resetAll(); 
                    gp.currentStageScore = 0; 
                    gp.aSetter.setObjects(1); 
                    gp.gameState = gp.playState; 
                }
                else if (gp.ui.commandNum == 1) {
                    // ✨ Patayin ang music kapag piniling 'NO' sa game over
                    gp.stopMusic(); 
                    gp.gameThread = null; 
                    java.awt.Window win = javax.swing.SwingUtilities.getWindowAncestor(gp);
                    if (win != null) win.dispose(); 
                    new MainMenu().setVisible(true); 
                }
            }
        }
    }

    @Override
    public void keyReleased(KeyEvent e) {
        int code = e.getKeyCode();
        if (code == KeyEvent.VK_W || code == KeyEvent.VK_UP) upPressed = false;
        if (code == KeyEvent.VK_S || code == KeyEvent.VK_DOWN) downPressed = false;
        if (code == KeyEvent.VK_A || code == KeyEvent.VK_LEFT) leftPressed = false;
        if (code == KeyEvent.VK_D || code == KeyEvent.VK_RIGHT) rightPressed = false;
    }
}