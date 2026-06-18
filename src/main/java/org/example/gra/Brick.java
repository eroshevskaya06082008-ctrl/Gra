package org.example.gra;

import javafx.scene.canvas.GraphicsContext;
import javafx.scene.paint.Color;
import javafx.geometry.Point2D;
import java.awt.*;

public class Brick extends GraphicsItem{
    @Override
    public void draw(GraphicsContext gc) {
        double pixelX = this.x * canvasWidth;
        double pixelY = this.y * canvasHeight;
        double pixelWidth = this.width * canvasWidth;
        double pixelHeight = this.height * canvasHeight;
         gc.setFill(this.color);
         gc.fillRect(pixelX, pixelY, pixelWidth, pixelHeight);

        gc.setStroke(this.color.brighter());
        gc.setLineWidth(2.0);
        gc.strokeLine(pixelX, pixelY, pixelX + pixelWidth, pixelY);
        gc.strokeLine(pixelX, pixelY, pixelX, pixelY + pixelHeight);

        gc.setStroke(this.color.darker());
        gc.strokeLine(pixelX, pixelY + pixelHeight, pixelX + pixelWidth, pixelY + pixelHeight);
        gc.strokeLine(pixelX + pixelWidth, pixelY, pixelX + pixelWidth, pixelY + pixelHeight);
        gc.setStroke(Color.BLACK);
        gc.setLineWidth(1.0);
        gc.strokeRect(pixelX, pixelY, pixelWidth, pixelHeight);
    }

    private static int gridRows;
    private static int gridCols;
    private Color color;
    public Brick(int row, int col, Color color) {
        this.color = color;
        this.width = 1.0/ gridCols;
        this.height = 1.0/ gridRows;
        this.x = col * this.width;
        this.y = row * this.height;
    }

    public static void setGridSize(int row, int col){
        gridRows = row;
        gridCols = col;

    }
    public enum CrushType {
        noCrush,
        HorizontalCrush,
        VerticalCrush
    }

    public CrushType checkCrush(Point2D top, Point2D bottom, Point2D left, Point2D right){
        if(isPointInside(top) || isPointInside(bottom)){
            return CrushType.VerticalCrush;
        }
        if(isPointInside(left)|| isPointInside(right)){
            return  CrushType.HorizontalCrush;
        }
        return  CrushType.noCrush;
    }
    private boolean isPointInside(Point2D point) {
        return point.getX() >= this.x && point.getX() <= this.x + this.width &&
                point.getY() >= this.y && point.getY() <= this.y + this.height;
    }

}
