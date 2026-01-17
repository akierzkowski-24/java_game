package de.tum.cit.aet.valleyday.map;

import com.badlogic.gdx.graphics.g3d.particles.values.PointSpawnShapeValue;

public class Interactions {
    
    public static void update(GameMap map, float deltaTime){
        Player player = map.getPlayer();
        
        handleTools(map, player);   

    }

    public static void handleTools(GameMap gameMap, Player player){

        for (Shovel shovel : gameMap.getShovels()) {
            Position shovelPosition = new Position(Math.round(shovel.getX()), Math.round(shovel.getY()));
            if (shovelPosition.equals(player.currentPosition())){
                player.hasShovel(true);
                System.out.println("Picked up Shovel!");
                // removes the shovel that player stepped on and brakes the loop
                gameMap.getShovels().remove(shovel);
                break;
            }     
        }
    }
}
