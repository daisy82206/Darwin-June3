package environment;

import main.GamePanel;

public class Stage2Forest extends Stage {

    public Stage2Forest(GamePanel gp) {
        super(gp); 
        
        // Kasing haba ng Stage 1 (69 columns)
        gp.maxWorldCol = 69; 
        
        // ✨ Gagamitin muna natin ang Seaside BG para iwas-error.
        // Palitan mo na lang ng "/background/stage2/forest.png" kapag nakagawa ka na!
        setStaticBackground("/background/stage1/.png"); 
        setMovingBackground("/background/stage1/.png"); 
    }
}