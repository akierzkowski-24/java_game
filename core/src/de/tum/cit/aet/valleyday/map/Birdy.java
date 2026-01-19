package de.tum.cit.aet.valleyday.map;

import com.badlogic.gdx.graphics.g2d.TextureRegion;

import de.tum.cit.aet.valleyday.texture.Animations;
import de.tum.cit.aet.valleyday.texture.Textures;

public class Birdy extends Animal {

    public Birdy(int x, int y, Player player) {
        super(x, y, player);
    }

    @Override
    public TextureRegion getCurrentAppearance() {
        //return Textures.BIRDY;
        return Animations.BIRDY_FLYING.getKeyFrame(super.elapsedTime, true);
    }

}
