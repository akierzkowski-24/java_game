package de.tum.cit.aet.valleyday.map;

import com.badlogic.gdx.graphics.g2d.TextureRegion;

import de.tum.cit.aet.valleyday.texture.Animations;

public class Chicken extends Animal {

    public Chicken(int x, int y, Player player) {
        super(x, y, player);
    }

    @Override
    public TextureRegion getCurrentAppearance() {
        //return Textures.Chicken;
        return Animations.CHICKEN_WALKING.getKeyFrame(super.elapsedTime, true);
    }

}
