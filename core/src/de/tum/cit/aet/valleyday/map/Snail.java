package de.tum.cit.aet.valleyday.map;

import java.util.Random;

import com.badlogic.gdx.graphics.g2d.TextureRegion;
import com.badlogic.gdx.math.Vector2;

import de.tum.cit.aet.valleyday.texture.Drawable;
import de.tum.cit.aet.valleyday.texture.Textures;

public class Snail implements Drawable{
    private int x;
    private int y;
    private float elapsedTime;
    
    public Snail(int x, int y){
        this.x = x;
        this.y = y;

    }   
    // Generates a random int between 0-3 and moves in one of the directions
    public void moveRandomDirection(){
        int Direction = (int)(Math.random() * 4);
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
    // Makes the Snail move in random direction every 1.3 seconds
    public void tick(float frameTime) {
        this.elapsedTime += frameTime;
        if (elapsedTime >= 1.3) {
            moveRandomDirection();
            elapsedTime = 0;
        }

    }


    @Override
    public TextureRegion getCurrentAppearance() {
        return Textures.SNAIL_1;
    }
    
    @Override
    public float getX() {
        return x;
    }
    
    @Override
    public float getY() {
        return y;
    }

}
