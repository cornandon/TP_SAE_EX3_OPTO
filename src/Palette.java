import Norme.NormeBasique;
import Norme.NormeCouleurs;

import java.awt.*;

public class Palette {

    static final Color[] colors = new Color[] {
            Color.BLACK,
            Color.WHITE,
            Color.RED,
            Color.GREEN,
            Color.BLUE,
            Color.YELLOW,
            Color.CYAN,
            Color.MAGENTA,
            new Color(192,192,192),
            Color.GRAY,
            new Color(128,0,0),
            new Color(128,128,0),
            new Color(0,128,0),
            new Color(128,0,128),
            new Color(0,0,128)
    };

    NormeCouleurs norme;

    public Palette(NormeCouleurs norme) {
        this.norme = norme;
    }

    public Palette() {
        this.norme = new NormeBasique();
    }

    public Color getPlusProche(Color c){
        Color nearestColor = colors[0];
        double minDistance = norme.distanceCouleur(c, nearestColor);

        for (int i = 1; i < colors.length; i++) {
            Color c2 = colors[i];
            double distance = norme.distanceCouleur(c, c2);
            if (distance < minDistance) {
                nearestColor = c2;
                minDistance = distance;
            }
        }
        return nearestColor;
    }
}