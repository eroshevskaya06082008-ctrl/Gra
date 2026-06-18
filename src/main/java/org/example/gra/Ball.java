package org.example.gra;

import javafx.scene.canvas.GraphicsContext;

import javafx.geometry.Point2D;
import javafx.scene.paint.Color;


public class Ball extends GraphicsItem{

    private Point2D moveVector;
    private double velocity;
    @Override
    public void draw(GraphicsContext gc) {
        double pixelX = x * canvasWidth;
        double pixelY = y * canvasHeight;
        double pixelWidth = width * canvasWidth;
        double pixelHeight = height * canvasHeight;
        gc.setFill(Color.LIGHTGRAY);
        gc.fillOval(pixelX, pixelY, pixelWidth, pixelHeight);
        gc.save();
    }

    public Ball(){
        this.width = 0.04;
        this.height = 0.05;
        this.x = 0.5 - (this.width/2);
        this.y = 0.5 - (this.height/2);
        this.velocity = 0.6;
        double angleRad = Math.toRadians(45);
        this.moveVector = new Point2D(Math.cos(angleRad), -Math.sin(angleRad));
    }


    public Point2D getMoveVector() {
        return moveVector;
    }

    public void setMoveVector(Point2D moveVector) {
        this.moveVector = moveVector;
    }

    public void setPosition(Point2D point){
        double relativeCenterX = point.getX()/ canvasWidth;
        double relativeCenterY = point.getY()/canvasHeight;
        this.x = relativeCenterX - (this.width/2);
        this.y = relativeCenterY - (this.height/2);
    }
    public void updatePosition(double dt){
         this.x += this.moveVector.getX() * velocity * dt;
         this.y += this.moveVector.getY() * velocity * dt;
    }

    public void bounceHorizontally(){
        this.moveVector = new Point2D(-this.moveVector.getX(), this.moveVector.getY());
    }
    public void bounceVertically(){
        this.moveVector = new Point2D(this.moveVector.getX(), -this.moveVector.getY());
    }

    public Point2D getTopPoint() {
        return new Point2D(this.getX() + this.width / 2.0, this.getY());
    }
    public Point2D getBottomPoint() {
        return new Point2D(this.getX() + this.width / 2.0, this.getY() + this.height);
    }
    public Point2D getLeftPoint() {
        return new Point2D(this.getX(), this.getY() + this.height / 2.0);
    }
    public Point2D getRightPoint() {
        return new Point2D(this.getX() + this.width, this.getY() + this.height / 2.0);
    }

    public void bounceFromPaddle(double offset) {
        double newX = offset * 0.8;
        double newY = -1.0;
        Point2D newVec = new Point2D(newX, newY);
        this.moveVector = newVec.normalize();
    }

}
