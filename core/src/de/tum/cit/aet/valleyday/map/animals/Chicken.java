package de.tum.cit.aet.valleyday.map.animals;

import com.badlogic.gdx.graphics.g2d.TextureRegion;
import com.badlogic.gdx.physics.box2d.World;

import de.tum.cit.aet.valleyday.map.Player;
import de.tum.cit.aet.valleyday.texture.Animations;

/**
 * A Chicken is an Animal that walks around the map.
 */

public class Chicken extends Animal {

    /**
     * Creates a Chicken at the given tile position.
     *
     * @param world  Box2D world used for physics and collisions
     * @param x      spawn x tile
     * @param y      spawn y tile
     * @param player reference to the player (used for chasing / shooing logic)
     */

    public Chicken(World world, int x, int y, Player player) {
        super(world, x, y, player);
    }


    @Override
    public TextureRegion getCurrentAppearance() {
        return Animations.CHICKEN_WALKING.getKeyFrame(super.animationTime, true);
    }

}
