package org.example.gra;

import javafx.scene.canvas.GraphicsContext;
import javafx.scene.paint.Color;

public class Paddle extends GraphicsItem{
    @Override
    public void draw(GraphicsContext gc) {
        double pixelX = this.x * canvasWidth;
        double pixelY = this.y * canvasHeight;
        double pixelWidth = this.width * canvasWidth;
        double pixelHeight = this.height * canvasHeight;
        gc.setFill(Color.web("#225522"));
        gc.fillRect(pixelX, pixelY, pixelWidth, pixelHeight);
        gc.save();
    }
    public Paddle(){
        this.width = 0.2;
        this.height = 0.03;
        this.x = (1 - this.width)/2.0;
        this.y = 1 - this.height - 0.05;
    }
    public void move(double mouseX){
        double relativeMouseX = mouseX/canvasWidth;
        this.x = relativeMouseX - (this.width /2);
        if(this.x < 0.0){
            this.x = 0.0;
        }
        if(this.x > 1 - this.width){
            this.x = 1 - this.width;
        }
    }
}
