package de.tum.cit.aet.valleyday.map;

import java.util.Random;

import com.badlogic.gdx.graphics.g2d.TextureRegion;
import com.badlogic.gdx.math.Vector2;

import de.tum.cit.aet.valleyday.texture.Drawable;
import de.tum.cit.aet.valleyday.texture.Textures;

public class Snail extends Animal{
    
    public Snail(int x, int y, Player player){
        super(x, y, player);
    }   


    @Override
    public TextureRegion getCurrentAppearance() {
        return Textures.SNAIL_1;
    }   
    
    

}
