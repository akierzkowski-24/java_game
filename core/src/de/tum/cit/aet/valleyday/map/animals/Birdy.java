package de.tum.cit.aet.valleyday.map.animals;
import com.badlogic.gdx.graphics.g2d.TextureRegion;
import com.badlogic.gdx.physics.box2d.World;

import de.tum.cit.aet.valleyday.map.Player;
import de.tum.cit.aet.valleyday.texture.Animations;

public class Birdy extends Animal {

    public Birdy(World world, int x, int y, Player player) {
        super(world, x, y, player);
    }

    @Override
    public TextureRegion getCurrentAppearance() {
        //return Textures.BIRDY;
        return Animations.BIRDY_FLYING.getKeyFrame(super.animationTime, true);
    }

}
