package com.cgvsu.rasterization;

import javafx.scene.canvas.GraphicsContext;
import javafx.scene.image.PixelWriter;
import javafx.scene.paint.Color;

public class Rasterization {

    public static void drawLine(GraphicsContext gc, int x1, int y1, int x2, int y2, Color color1, Color color2) {
        PixelWriter pw = gc.getPixelWriter();

        //разница между точками
        int dx = Math.abs(x2 - x1);
        int dy = Math.abs(y2 - y1);

        //направление
        int sx;
        if (x1 < x2) {
            sx = 1;
        } else {
            sx = -1;
        }

        int sy;
        if (y1 < y2) {
            sy = 1;
        } else {
            sy = -1;
        }

        int error = dx - dy;
        int x = x1;
        int y = y1;


        double lineLength = Math.sqrt(dx * dx + dy * dy);
        while (true) {
            double drawnPart = Math.sqrt((x - x1) * (x - x1) + (y - y1) * (y - y1));
            double t = drawnPart / lineLength;

            //смешивание цветов
            double r = color1.getRed() + (color2.getRed() - color1.getRed()) * t;
            double g = color1.getGreen() + (color2.getGreen() - color1.getGreen()) * t;
            double b = color1.getBlue() + (color2.getBlue() - color1.getBlue()) * t;
            Color mixedColor = new Color(r, g, b, 1.0);

            //точка
            pw.setColor(x, y, mixedColor);

            //выход
            if (x == x2 && y == y2) {
                break;
            }


            int error2 = 2 * error;


            if (error2 > -dy) {
                error = error - dy;
                x = x + sx;
            }


            if (error2 < dx) {
                error = error + dx;
                y = y + sy;
            }
        }
    }
}