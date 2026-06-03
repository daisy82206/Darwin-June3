package environment;

import main.GamePanel;

public class Stage1Seaside extends Stage {

    public Stage1Seaside(GamePanel gp) {
        super(gp); 
        
        // ✨ DITO INADJUST ANG END POINT NG MAPA!
        // Binanat natin sa 100 columns (100 * 64 = 6400 pixels) para maabot ang Flag mo sa 5700!
        gp.maxWorldCol = 100; 
        
        setStaticBackground("/background/stage1/bg_static.png"); 
        setMovingBackground("/background/stage1/sand_and_ocean.png"); 
    }
}