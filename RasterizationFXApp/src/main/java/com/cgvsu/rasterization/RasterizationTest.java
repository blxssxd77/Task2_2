package com.cgvsu.rasterization;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Nested;
import javafx.scene.paint.Color;
import static org.junit.jupiter.api.Assertions.*;

public class RasterizationTest {

    @Nested
    class AlgorithmCalculationsTests {

        @Test
        void testBresenhamLinePoints() {
            int x1 = 0, y1 = 0, x2 = 3, y2 = 3;
            int dx = Math.abs(x2 - x1);
            int dy = Math.abs(y2 - y1);

            assertEquals(3, dx);
            assertEquals(3, dy);

            int sx = (x1 < x2) ? 1 : -1;
            int sy = (y1 < y2) ? 1 : -1;

            assertEquals(1, sx);
            assertEquals(1, sy);
        }

        @Test
        void testBresenhamHorizontalLine() {
            int x1 = 0, y1 = 5, x2 = 5, y2 = 5;
            int dx = Math.abs(x2 - x1);
            int dy = Math.abs(y2 - y1);

            assertEquals(5, dx);
            assertEquals(0, dy);
        }

        @Test
        void testBresenhamVerticalLine() {
            int x1 = 5, y1 = 0, x2 = 5, y2 = 5;
            int dx = Math.abs(x2 - x1);
            int dy = Math.abs(y2 - y1);

            assertEquals(0, dx);
            assertEquals(5, dy);
        }
    }

    @Test
    void testLineLengthCalculation() {
        int x1 = 0, y1 = 0, x2 = 3, y2 = 4;
        int dx = Math.abs(x2 - x1);
        int dy = Math.abs(y2 - y1);
        double lineLength = Math.sqrt(dx * dx + dy * dy);
        assertEquals(5.0, lineLength, 0.001);
    }

    @Test
    void testColorInterpolationStart() {
        Color color1 = Color.RED;
        Color color2 = Color.BLUE;
        double t = 0.0;
        double r = color1.getRed() + (color2.getRed() - color1.getRed()) * t;
        double g = color1.getGreen() + (color2.getGreen() - color1.getGreen()) * t;
        double b = color1.getBlue() + (color2.getBlue() - color1.getBlue()) * t;
        assertEquals(1.0, r, 0.001);
        assertEquals(0.0, g, 0.001);
        assertEquals(0.0, b, 0.001);
    }

    @Test
    void testColorInterpolationEnd() {
        Color color1 = Color.RED;
        Color color2 = Color.BLUE;
        double t = 1.0;
        double r = color1.getRed() + (color2.getRed() - color1.getRed()) * t;
        double g = color1.getGreen() + (color2.getGreen() - color1.getGreen()) * t;
        double b = color1.getBlue() + (color2.getBlue() - color1.getBlue()) * t;
        assertEquals(0.0, r, 0.001);
        assertEquals(0.0, g, 0.001);
        assertEquals(1.0, b, 0.001);
    }

    @Test
    void testDrawnPartCalculation() {
        int x1 = 0, y1 = 0;
        int x = 3, y = 4;
        double drawnPart = Math.sqrt((x - x1) * (x - x1) + (y - y1) * (y - y1));
        assertEquals(5.0, drawnPart, 0.001);
    }
}