package org.example.gra;

import javafx.scene.canvas.GraphicsContext;

public abstract class GraphicsItem {
    //Krok 2.
    //
    //Zdefiniuj abstrakcyjną klasę GraphicsItem posiadającą chronione, statyczne pola canvasWidth, canvasHeight,
    // oraz publiczny setter do nich. Pola te posłużą do przeliczania rzeczywistego rozmiaru kanwy na przedział
    // 0 - 1. W klasie powinny znaleźć się także chronione, zmiennoprzecinkowe pola x, y, width i height oraz publiczne akcesory do nich.
    //
    //Klasa powinna posiadać czysto wirtualną metodę draw(), przyjmującą GraphicsContext jako argument.
    protected static double canvasWidth;
    protected static double canvasHeight;
    protected double x;
    protected double y;

    protected double width;
    protected double height;

    public static void setCanvasSize(double width, double height) {
        canvasWidth = width;
        canvasHeight = height;
    }

    public double getX() {
        return x;
    }

    public double getY() {
        return y;
    }

    public double getHeight() {
        return height;
    }

    public double getWidth() {
        return width;
    }

    public void setX(double x) {
        this.x = x;
    }

    public void setY(double y) {
        this.y = y;
    }

    public void setWidth(double width) {
        this.width = width;
    }

    public void setHeight(double height) {
        this.height = height;
    }

    public abstract void draw(GraphicsContext gc);
}
