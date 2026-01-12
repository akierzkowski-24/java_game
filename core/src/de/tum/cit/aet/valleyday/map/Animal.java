package de.tum.cit.aet.valleyday.map;

import java.util.Random;

import com.badlogic.gdx.graphics.g2d.TextureRegion;
import com.badlogic.gdx.math.Vector2;

import de.tum.cit.aet.valleyday.texture.Drawable;
import de.tum.cit.aet.valleyday.texture.Textures;

public abstract class Animal implements Drawable {
    private int x;
    private int y;
    private float elapsedTime;
    Player player;
    // checks if the snail is alive
    private boolean isAlive;
    private boolean goRight = false;;

    public Animal(int x, int y, Player player) {
        this.x = x;
        this.y = y;
        this.player = player;
        isAlive = true;
    }

    // Generates a random int between 0-3 and moves in one of the directions
    public void moveRandomDirection() {
        int Direction = (int) (Math.random() * 4);
        switch (Direction) {
            case 0:
                x++;
                break;
            case 1:
                x--;
                break;
            case 2:
                y++;
                break;
            case 3:
                y--;
                break;
        }
    }
    /*
     * public void moveRight(){
     * for (int i = 0; i < 100; i++) {
     * x++;
     * }
     * }
     */

    public void moveTowardsPlayer() {
        float x_distance = (int) player.getX() - x;
        float y_distance = (int) player.getY() - y;
        if (x_distance > 0 && y_distance > 0) {
            if (Math.abs(x_distance) > Math.abs(y_distance)) {
                x++;
            } else if (Math.abs(x_distance) < Math.abs(y_distance)) {
                y++;
            } else if (Math.abs(x_distance) == Math.abs(y_distance)) {
                int Direction = (int) (Math.random() * 2);
                switch (Direction) {
                    case 0:
                        x++;
                        break;
                    case 1:
                        y++;
                        break;
                }
            }
        } else if (x_distance < 0 && y_distance < 0) {
            if (Math.abs(x_distance) > Math.abs(y_distance)) {
                x--;
            } else if (Math.abs(x_distance) < Math.abs(y_distance)) {
                y--;
            } else if (Math.abs(x_distance) == Math.abs(y_distance)) {
                int Direction = (int) (Math.random() * 2);
                switch (Direction) {
                    case 0:
                        x--;
                        break;
                    case 1:
                        y--;
                        break;
                }
            }
        } else if (x_distance > 0 && y_distance < 0) {
            if (Math.abs(x_distance) > Math.abs(y_distance)) {
                x++;
            } else if (Math.abs(x_distance) < Math.abs(y_distance)) {
                y--;
            } else if (Math.abs(x_distance) == Math.abs(y_distance)) {
                int Direction = (int) (Math.random() * 2);
                switch (Direction) {
                    case 0:
                        x++;
                        break;
                    case 1:
                        y--;
                        break;
                }
            }
        }

        else if (x_distance < 0 && y_distance > 0) {
            if (Math.abs(x_distance) > Math.abs(y_distance)) {
                x--;
            } else if (Math.abs(x_distance) < Math.abs(y_distance)) {
                y++;
            } else if (x_distance == y_distance) {
                int Direction = (int) (Math.random() * 2);
                switch (Direction) {
                    case 0:
                        x--;
                        break;
                    case 1:
                        y++;
                        break;
                }
            }
        }

        else if (x_distance > 0 && y_distance == 0) {
            x++;
        } else if (x_distance == 0 && y_distance > 0) {
            y++;
        } else if (x_distance < 0 && y_distance == 0) {
            x--;
        } else if (x_distance == 0 && y_distance < 0) {
            y--;
        }
    }

    // Makes the Snail move in random direction every 1.3 seconds
    public void tick(float frameTime) {
        this.elapsedTime += frameTime;

        if (goRight) {
            x++;
        }

        if (elapsedTime >= 1.3) {

            if (Math.abs((int) player.getX() - x) + Math.abs((int) player.getY() - y) < 9) {
                moveTowardsPlayer();
            } else {
                moveRandomDirection();
            }
            elapsedTime = 0;
        }

    }

    @Override
    public abstract TextureRegion getCurrentAppearance();

    @Override
    public float getX() {
        return x;
    }

    @Override
    public float getY() {
        return y;
    }

    public boolean isAlive() {
        return isAlive;
    }

    public void setAlive(boolean isAlive) {
        this.isAlive = isAlive;
    }

    public void setGoRight(boolean goRight) {
        this.goRight = goRight;
    }

    public boolean isGoRight() {
        return goRight;
    }

}
