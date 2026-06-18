package org.example.gra;
import javafx.animation.Animation;
import javafx.animation.AnimationTimer;
import javafx.geometry.Point2D;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.canvas.Canvas;
import javafx.scene.paint.Color;
import javafx.scene.input.MouseEvent;

import java.util.ArrayList;
import java.util.List;


public class GameCanvas extends Canvas{

    private final GraphicsContext gc;
    private final Paddle paddle = new Paddle();
    private final Ball ball = new Ball();
    private final List<Brick> bricks = new ArrayList<>();
    private boolean isGameStarted = false;

    public GameCanvas(double width, double height){
        super(width, height);
        this.gc = this.getGraphicsContext2D();
        GraphicsItem.setCanvasSize(width, height);
        //Brick.setGridSize(2, 4);
        loadLevel();

        this.setOnMouseMoved((MouseEvent e) -> {
            paddle.move(e.getX());
        });
        this.setOnMouseClicked((MouseEvent e) -> {
            isGameStarted = true;
        });
        AnimationTimer timer = new AnimationTimer() {
            private long lastTime = 0;
            @Override
            public void handle(long l) {
                if(lastTime == 0){
                    lastTime = l;
                    return;
                }
                long nanoDiff = l - lastTime;
                double dt = nanoDiff/ 1_000_000_000.0;
                lastTime = l;
                if(isGameStarted == true) {
                    ball.updatePosition(dt);
                    if (shouldBallBounceHorizontally()) {
                        ball.bounceHorizontally();
//                        Point2D currVector = ball.getMoveVector();
//                        ball.setMoveVector(new Point2D(-currVector.getX(), currVector.getY()));
                    }
                    if (shouldBallBounceVertically()) {
                        ball.bounceVertically();
//                        Point2D currvector = ball.getMoveVector();
//                        ball.setMoveVector(new Point2D(currvector.getX(), -currvector.getY()));
                    }
                    if (shouldBallBounceFromPaddle()) {
//                        Point2D currVec= ball.getMoveVector();
//                        ball.setMoveVector(new Point2D(currVec.getX(), -currVec.getY()));
//                        ball.bounceVertically();
//                        ball.setY(paddle.getY() - ball.getHeight());

                        double ballCenterX = ball.getX() + ball.getWidth() / 2.0;
                        double paddleCenterX = paddle.getX() + paddle.getWidth() / 2;
                        double distance = ballCenterX - paddleCenterX;
                        double offset = distance / (paddle.getWidth() / 2.0);
                        if (offset < -1.0) {
                            offset = -1.0;
                        }
                        if (offset > 1) {
                            offset = 1.0;
                        }
                        ball.bounceFromPaddle(offset);
                        ball.setY(paddle.getY() - ball.getHeight());
                    }
                    Brick brickToDestroy = null;
                    Point2D top = ball.getTopPoint();
                    Point2D bottom = ball.getBottomPoint();
                    Point2D left = ball.getLeftPoint();
                    Point2D right = ball.getRightPoint();

                    java.util.Iterator<Brick> iterator = bricks.iterator();
                    while (iterator.hasNext()) {
                        Brick b = iterator.next();
                        Brick.CrushType crush = b.checkCrush(top, bottom, left, right);

                        if (crush == Brick.CrushType.VerticalCrush) {
                            ball.bounceVertically();
                            iterator.remove();
                            break;
                        } else if (crush == Brick.CrushType.HorizontalCrush) {
                            ball.bounceHorizontally();
                            iterator.remove();
                            break;
                        }
                    }
                } else {
                    double paddleCenterX = (paddle.getX() + paddle.getWidth() / 2) * getWidth();
                    double paddleTopY = paddle.getY() * getHeight() - (ball.getHeight() / 2.0) * getHeight();
                    ball.setPosition(new Point2D(paddleCenterX, paddleTopY));
                }
                draw();
            }
        };
        timer.start();
    }
    private void loadLevel(){
        Brick.setGridSize(20, 10);
        Color[] colors = {
                Color.web("#C2E1C2"), // 1. Ряд 2: Светло-шалфейный (очень нежный, пастельный топ)
                Color.web("#A3D1A3"), // 2. Ряд 3: Мягкий мятно-зелёный
                Color.web("#80B780"), // 3. Ряд 4: Приглушённый лиственный
                Color.web("#5C9C5C"), // 4. Ряд 5: Спокойный травяной
                Color.web("#3B7A3B"), // 5. Ряд 6: Глубокий лесной
                Color.web("#225522")
        };

        for (int i = 0; i <= 5; i++) {
            Color currentRowColor = colors[i];
            for (int j = 0; j < 10; j++) {
                bricks.add(new Brick(i, j, currentRowColor));
            }}
    }

    public void draw(){
        gc.setFill(Color.BLACK);
        gc.fillRect(0, 0, this.getWidth(), this.getHeight());
        paddle.draw(gc);
        ball.draw(gc);
        for(Brick brick1 : bricks){
            brick1.draw(gc);
        }
    }

    private boolean shouldBallBounceHorizontally(){
        return ball.getX() <= 0.0 || (ball.getX() + ball.getWidth()) >= 1.0;
    }

    private boolean shouldBallBounceVertically(){
        return ball.getY() <= 0;
    }

    private boolean shouldBallBounceFromPaddle(){
        return (ball.getX() + ball.getWidth() >= paddle.getX()) &&
                (ball.getX() <= paddle.getX() + paddle.getWidth()) &&
                (ball.getY() + ball.getHeight() >= paddle.getY()) &&
                (ball.getY() <= paddle.getY() + paddle.getHeight());
    }



}
