package palette;

import Norme.NormeCouleurs;
import Norme.OutilsCouleur;

import java.awt.*;
import java.awt.image.BufferedImage;
import java.util.HashMap;
import java.util.Map;

public class PaletteQuantification implements ExtractionPalette{
    public  Color[] extrairePalette(BufferedImage image, int nbCouleurs, NormeCouleurs normeCouleurs) {
        final int RANGE = 64;
        Color[] palette = new Color[nbCouleurs];
        Map<Color, Integer> occurrences = new HashMap<>();

        for (int x = image.getWidth() - 1; x >= 0; x--) {
            for (int y = image.getHeight() - 1; y >= 0; y--) {
                int pixel = image.getRGB(x, y);
                int[] rgb = OutilsCouleur.getTabColor(pixel);
                int r = (rgb[0] / RANGE) * RANGE;
                int g = (rgb[1] / RANGE) * RANGE;
                int b = (rgb[2] / RANGE) * RANGE;
                Color color = new Color(r, g, b);

                occurrences.put(color, occurrences.getOrDefault(color, 0) + 1);
            }
        }

        for (int i = 0; i < nbCouleurs; i++) {
            if (occurrences.isEmpty()) break;

            Map.Entry<Color, Integer> maxEntry = null;
            for (Map.Entry<Color, Integer> entry : occurrences.entrySet()) {
                if (maxEntry == null || entry.getValue().compareTo(maxEntry.getValue()) > 0) {
                    maxEntry = entry;
                }
            }

            palette[i] = maxEntry.getKey();
            occurrences.remove(maxEntry.getKey());
        }
        return palette;
    }

    @Override
    public String toString() {
        return  "PaletteQuantification";
    }
}
