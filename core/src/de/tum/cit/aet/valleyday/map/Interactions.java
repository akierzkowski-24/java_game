package de.tum.cit.aet.valleyday.map;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Input;

import de.tum.cit.aet.valleyday.map.item.Crop;
import de.tum.cit.aet.valleyday.map.item.Fertilizer;
import de.tum.cit.aet.valleyday.map.item.Shovel;
import de.tum.cit.aet.valleyday.map.item.WateringCan;

public class Interactions {

    public static void update(GameMap map, float deltaTime) {
        Player player = map.getPlayer();

        handleTools(map, player);
        handleContextAction(map, player);

    }

    public static void handleContextAction(GameMap map, Player player) {
        if (Gdx.input.isKeyPressed(Input.Keys.A)) {
            for (Crop crop : map.getCrops()) {
                if (player.facingTile().getX() == crop.getX() && player.facingTile().getY() == crop.getY()
                        && crop.getCropStage() == 3) {
                    System.out.println("picked up a crop");
                    map.getCrops().remove(crop);
                    break;
                }
            }
        }
    }

    public static void handleTools(GameMap gameMap, Player player) {

        for (Shovel shovel : gameMap.getShovels()) {
            Position shovelPosition = new Position(Math.round(shovel.getX()), Math.round(shovel.getY()));
            if (shovelPosition.equals(player.currentPosition())) {
                player.hasShovel(true);
                System.out.println("Picked up a Shovel!");
                // removes the shovel that player stepped on and brakes the loop
                gameMap.getShovels().remove(shovel);
                break;
            }
        }

        for (WateringCan wateringCan : gameMap.getWateringCans()) {
            Position wateringCanPosition = new Position(Math.round(wateringCan.getX()), Math.round(wateringCan.getY()));
            if (wateringCanPosition.equals(player.currentPosition())) {
                player.setCollectedWateringCan(true);
                System.out.println("Picked up a Watering can!");
                // removes the watering can that player stepped on and brakes the loop
                gameMap.getWateringCans().remove(wateringCan);
                break;
            }
        }

        for (Fertilizer fertilizer : gameMap.getFertilizers()) {
            Position fertilizerPosition = new Position(Math.round(fertilizer.getX()), Math.round(fertilizer.getY()));
            if (fertilizerPosition.equals(player.currentPosition())) {
                player.setCollectedFertilizer(true);
                System.out.println("Picked up a fertilizer!");
                // removes the fertilizer that player stepped on and brakes the loop
                gameMap.getFertilizers().remove(fertilizer);
                break;
            }
        }
        if (player.collectedFertilizer()) {
            for (Crop crop : gameMap.getCrops()) {
                crop.setCropStage(Math.min(crop.getCropStage() + 1, 3));
            }
            player.setCollectedFertilizer(false);
        }
    }
}
