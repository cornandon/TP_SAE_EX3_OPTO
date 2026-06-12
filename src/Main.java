import Norme.*;
import palette.ExtractionPalette;
import palette.Palette;
import palette.PaletteKmeans;
import palette.PaletteQuantification;

import javax.imageio.ImageIO;
import java.awt.*;
import java.awt.image.BufferedImage;
import java.io.File;

public class Main {
    public static void main(String[] args) throws Exception {
        if (args.length == 4) {
            File imgFile = new File(args[0]);
            BufferedImage image = ImageIO.read(imgFile);
            int nbCouleursPalette = Integer.parseInt(args[3]);
            String outputPrefixPalette = args[1];
            String outputPrefixCopie = args[2];

            NormeCouleurs[] normes = {
                new NormeBasique(),
                new NormeBetterCIELAB(),
                new NormeCIELAB(),
                new NormeRedmean()
            };

            ExtractionPalette[] methodes = {
                new PaletteKmeans(),
                new PaletteQuantification()
            };

            for (NormeCouleurs norme : normes) {
                for (ExtractionPalette extractionMethode : methodes) {
                    Color[] couleursExtraites = extractionMethode.extrairePalette(image, nbCouleursPalette, norme);
                    Palette palette = new Palette(couleursExtraites, norme);

                    double score = 0;
                    BufferedImage imageReconstruite = new BufferedImage(image.getWidth(), image.getHeight(), BufferedImage.TYPE_INT_RGB);

                    for (int y = 0; y < image.getHeight(); y++) {
                        for (int x = 0; x < image.getWidth(); x++) {
                            Color originalColor = new Color(image.getRGB(x, y));

                            Color closestColor = palette.getPlusProche(originalColor);
                            score += norme.distanceCouleur(originalColor, closestColor);
                            imageReconstruite.setRGB(x, y, closestColor.getRGB());
                        }
                    }
                    
                    System.out.println("Score pour " + extractionMethode.toString() + " avec " + norme.toString() +": " + score);

                    String fileNameReconstruite = String.format("%s_reconstruite_%s_%s.jpg", outputPrefixCopie, extractionMethode.toString(), norme.toString());
                    ImageIO.write(imageReconstruite, "jpg", new File(fileNameReconstruite));

                    // Création et sauvegarde de l'image de la palette
                    BufferedImage imgPalette = new BufferedImage(image.getWidth(), Math.max(50, image.getHeight() / 10), BufferedImage.TYPE_INT_RGB);
                    Graphics2D g2d = imgPalette.createGraphics();
                    int startX = 0;
                    int widthX = image.getWidth() / nbCouleursPalette;

                    for (int i = 0; i < couleursExtraites.length; i++) {
                        Color c = couleursExtraites[i];
                        if (c == null) continue;

                        g2d.setColor(c);
                        if (i == couleursExtraites.length - 1) {
                            g2d.fillRect(startX, 0, image.getWidth() - startX, imgPalette.getHeight());
                        } else {
                            g2d.fillRect(startX, 0, widthX, imgPalette.getHeight());
                        }

                        startX += widthX;
                    }
                    g2d.dispose();

                    String fileNamePalette = String.format("%s_palette_%s_%s.jpg", outputPrefixPalette, extractionMethode.toString(), norme.toString());
                    ImageIO.write(imgPalette, "jpg", new File(fileNamePalette));
                }
            }
        } else {
            throw new Exception("Quatre arguments nécessaires : fichier source | préfixe fichier palette | préfixe fichier destination copie | nombre de couleurs");
        }
    }
}
