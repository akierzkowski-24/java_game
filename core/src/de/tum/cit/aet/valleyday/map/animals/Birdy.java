package de.tum.cit.aet.valleyday.map.animals;
import com.badlogic.gdx.graphics.g2d.TextureRegion;
import com.badlogic.gdx.physics.box2d.World;

import de.tum.cit.aet.valleyday.map.Player;
import de.tum.cit.aet.valleyday.texture.Animations;
/**
 * A Birdy is an Animal that walks around the map.
 */

public class Birdy extends Animal {

    
     /**
     * Creates a Birdy at the given tile position.
     *
     * @param world  Box2D world used for physics
     * @param x      spawn tile x coordinate
     * @param y      spawn tile y coordinate
     * @param player reference to the player (used for chasing / shooing logic)
     */
    public Birdy(World world, int x, int y, Player player) {
        super(world, x, y, player);
    }


    @Override
    public TextureRegion getCurrentAppearance() {
        //return Textures.BIRDY;
        return Animations.BIRDY_FLYING.getKeyFrame(super.animationTime, true);
    }

}
