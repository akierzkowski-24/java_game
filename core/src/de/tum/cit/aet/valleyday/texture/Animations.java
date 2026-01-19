package de.tum.cit.aet.valleyday.texture;

import com.badlogic.gdx.graphics.g2d.Animation;
import com.badlogic.gdx.graphics.g2d.TextureRegion;

/**
 * Contains all animation constants used in the game.
 * It is good practice to keep all textures and animations in constants to avoid
 * loading them multiple times.
 * These can be referenced anywhere they are needed.
 */
public class Animations {

        /**
         * The animation for the character walking up.
         */
        public static final Animation<TextureRegion> CHARACTER_WALK_UP = new Animation<>(0.1f,
                        SpriteSheet.CHARACTER.at(3, 1),
                        SpriteSheet.CHARACTER.at(3, 2),
                        SpriteSheet.CHARACTER.at(3, 3),
                        SpriteSheet.CHARACTER.at(3, 4));

        /**
         * The animation for the character walking down.
         */
        public static final Animation<TextureRegion> CHARACTER_WALK_DOWN = new Animation<>(0.1f,
                        SpriteSheet.CHARACTER.at(1, 1),
                        SpriteSheet.CHARACTER.at(1, 2),
                        SpriteSheet.CHARACTER.at(1, 3),
                        SpriteSheet.CHARACTER.at(1, 4));

        /**
         * The animation for the character walking left.
         */
        public static final Animation<TextureRegion> CHARACTER_WALK_LEFT = new Animation<>(0.1f,
                        SpriteSheet.CHARACTER.at(4, 1),
                        SpriteSheet.CHARACTER.at(4, 2),
                        SpriteSheet.CHARACTER.at(4, 3),
                        SpriteSheet.CHARACTER.at(4, 4));

        /**
         * The animation for the character walking right.
         */
        public static final Animation<TextureRegion> CHARACTER_WALK_RIGHT = new Animation<>(0.1f,
                        SpriteSheet.CHARACTER.at(2, 1),
                        SpriteSheet.CHARACTER.at(2, 2),
                        SpriteSheet.CHARACTER.at(2, 3),
                        SpriteSheet.CHARACTER.at(2, 4));

        /**
         * The animation for the character standing looking down.
         */
        public static final Animation<TextureRegion> CHARACTER_STANDING_DOWN = new Animation<>(0.1f,
                        SpriteSheet.CHARACTER.at(1, 1)
        // SpriteSheet.WIDE_CHARACTER.at(5,1)
        );
        /**
         * The animation for the character standing looking up.
         */
        public static final Animation<TextureRegion> CHARACTER_STANDING_UP = new Animation<>(0.1f,
                        SpriteSheet.CHARACTER.at(3, 1));

        /**
         * The animation for the character standing looking left.
         */
        public static final Animation<TextureRegion> CHARACTER_STANDING_LEFT = new Animation<>(0.1f,
                        SpriteSheet.CHARACTER.at(4, 1));

        /**
         * The animation for the character standing looking right.
         */
        public static final Animation<TextureRegion> CHARACTER_STANDING_RIGHT = new Animation<>(0.1f,
                        SpriteSheet.CHARACTER.at(2, 1));

        // The animation for removing debris facing right
        public static final Animation<TextureRegion> CHARACTER_REMOVING_DEBRIS_RIGHT = new Animation<>(0.33f,
                        SpriteSheet.CHARACTER.at(2, 6),
                        SpriteSheet.CHARACTER.at(2, 7));

        // The animation for removing debris facing up
        public static final Animation<TextureRegion> CHARACTER_REMOVING_DEBRIS_UP = new Animation<>(0.33f,
                        SpriteSheet.CHARACTER.at(3, 6),
                        SpriteSheet.CHARACTER.at(3, 7));

        // The animation for removing debris facing left
        public static final Animation<TextureRegion> CHARACTER_REMOVING_DEBRIS_LEFT = new Animation<>(0.33f,
                        SpriteSheet.CHARACTER.at(4, 6),
                        SpriteSheet.CHARACTER.at(4, 7));

        // The animation for removing debris facing down
        public static final Animation<TextureRegion> CHARACTER_REMOVING_DEBRIS_DOWN = new Animation<>(0.33f,
                        SpriteSheet.CHARACTER.at(1, 6),
                        SpriteSheet.CHARACTER.at(1, 7));

        // The animation shooing facing down
        public static final Animation<TextureRegion> CHARACTER_SHOOOING_DOWN = new Animation<>(0.1f,
                        SpriteSheet.CHARACTER.at(1, 10),
                        SpriteSheet.CHARACTER.at(1, 11),
                        SpriteSheet.CHARACTER.at(1, 12),
                        SpriteSheet.CHARACTER.at(1, 13));

        // The animation shooing facing right
        public static final Animation<TextureRegion> CHARACTER_SHOOOING_RIGHT = new Animation<>(0.1f,
                        SpriteSheet.CHARACTER.at(2, 10),
                        SpriteSheet.CHARACTER.at(2, 11),
                        SpriteSheet.CHARACTER.at(2, 12),
                        SpriteSheet.CHARACTER.at(2, 13));

        // The animation shooing facing up
        public static final Animation<TextureRegion> CHARACTER_SHOOOING_UP = new Animation<>(0.1f,
                        SpriteSheet.CHARACTER.at(3, 10),
                        SpriteSheet.CHARACTER.at(3, 11),
                        SpriteSheet.CHARACTER.at(3, 12),
                        SpriteSheet.CHARACTER.at(3, 13));

        // The animation shooing facing left
        public static final Animation<TextureRegion> CHARACTER_SHOOOING_LEFT = new Animation<>(0.1f,
                        SpriteSheet.CHARACTER.at(4, 10),
                        SpriteSheet.CHARACTER.at(4, 11),
                        SpriteSheet.CHARACTER.at(4, 12),
                        SpriteSheet.CHARACTER.at(4, 13));

        // The animation shooing - standng facing down
        public static final Animation<TextureRegion> CHARACTER_SHOOOING_AND_STANDING_DOWN = new Animation<>(0.1f,
                        SpriteSheet.CHARACTER.at(1, 10));

        // The animation shooing - staniding facing right
        public static final Animation<TextureRegion> CHARACTER_SHOOOING_AND_STANDING_RIGHT = new Animation<>(0.1f,
                        SpriteSheet.CHARACTER.at(2, 10));

        // The animation shooing - standing facing up
        public static final Animation<TextureRegion> CHARACTER_SHOOOING_AND_STANDING_UP = new Animation<>(0.1f,
                        SpriteSheet.CHARACTER.at(3, 10));

        // The animation shooing - standing facing left
        public static final Animation<TextureRegion> CHARACTER_SHOOOING_AND_STANDING_LEFT = new Animation<>(0.1f,
                        SpriteSheet.CHARACTER.at(4, 10));

        // The animation for harvesting / planting facing right
        public static final Animation<TextureRegion> CHARACTER_CONTEXT_ACTION_RIGHT = new Animation<>(1f,
                        SpriteSheet.CHARACTER.at(2, 6),
                        SpriteSheet.CHARACTER.at(2, 7),
                        SpriteSheet.CHARACTER.at(2, 8));

        // The animation for harvesting / planting facing up
        public static final Animation<TextureRegion> CHARACTER_CONTEXT_ACTION_UP = new Animation<>(1f,
                        SpriteSheet.CHARACTER.at(3, 6),
                        SpriteSheet.CHARACTER.at(3, 7),
                        SpriteSheet.CHARACTER.at(3, 8));

        // The animation for harvesting / planting facing left
        public static final Animation<TextureRegion> CHARACTER_CONTEXT_ACTION_LEFT = new Animation<>(1f,
                        SpriteSheet.CHARACTER.at(4, 6),
                        SpriteSheet.CHARACTER.at(4, 7),
                        SpriteSheet.CHARACTER.at(4, 8));

        // The animation for harvesting / planting facing down
        public static final Animation<TextureRegion> CHARACTER_CONTEXT_ACTION_DOWN = new Animation<>(1f,
                        SpriteSheet.CHARACTER.at(1, 6),
                        SpriteSheet.CHARACTER.at(1, 7),
                        SpriteSheet.CHARACTER.at(1, 8));


        // public static final TextureRegion BIRDY = SpriteSheet.CREATURES.at(14, 3);

        // The animation for the bird to flap its wings
        public static final Animation<TextureRegion> BIRDY_FLYING = new Animation<>(0.41f,
                        SpriteSheet.CREATURES.at(14, 3),
                        SpriteSheet.CREATURES.at(14, 4));

        public static final Animation<TextureRegion> CHICKEN_WALKING = new Animation<>(0.41f,
                        SpriteSheet.FARM_THINGS.at(1, 1),
                        SpriteSheet.FARM_THINGS.at(1, 2),
                        SpriteSheet.FARM_THINGS.at(1, 3)
                );

        public static final Animation<TextureRegion> CHICKEN_RUNNING = new Animation<>(0.2f,
                        SpriteSheet.FARM_THINGS.at(3, 1),
                        SpriteSheet.FARM_THINGS.at(3, 2),
                        SpriteSheet.FARM_THINGS.at(3, 3)
                );
        
        public static final Animation<TextureRegion> CHICKEN_EAT_CROPS = new Animation<>(0.7f,
                        SpriteSheet.FARM_THINGS.at(2, 1),
                        SpriteSheet.FARM_THINGS.at(2, 2),
                        SpriteSheet.FARM_THINGS.at(2, 3)
                );

                        

        /*
         * public static final Animation<TextureRegion>
         * CHARACTER_STANDING_WITH_SWORD_DOWN = new Animation<>(0.1f,
         * SpriteSheet.WIDE_CHARACTER.at(5, 1)
         * // SpriteSheet.WIDE_CHARACTER.at(5,1)
         * );
         */

}
