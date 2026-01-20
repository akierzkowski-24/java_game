package de.tum.cit.aet.valleyday.map.animals;

import com.badlogic.gdx.graphics.g2d.TextureRegion;
import com.badlogic.gdx.physics.box2d.World;

import de.tum.cit.aet.valleyday.map.Player;
import de.tum.cit.aet.valleyday.texture.Animations;


public class Chicken extends Animal {

    public Chicken(World world, int x, int y, Player player) {
        super(world, x, y, player);
    }

    @Override
    public TextureRegion getCurrentAppearance() {
        //return Textures.Chicken;
        return Animations.CHICKEN_WALKING.getKeyFrame(super.animationTime, true);
    }

}
