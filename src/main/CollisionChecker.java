package main;

import entity.Entity;

public class CollisionChecker {
    GamePanel gp;
    
    public CollisionChecker(GamePanel gp) {
        this.gp = gp;
    }
    
    public void checkTile(Entity entity) {
        int leftWorldX = entity.worldX + entity.solidArea.x;
        int rightWorldX = entity.worldX + entity.solidArea.x + entity.solidArea.width;
        int topWorldY = entity.worldY + entity.solidArea.y;
        int bottomWorldY = entity.worldY + entity.solidArea.y + entity.solidArea.height;
        
        int leftCol = leftWorldX / gp.tileSize;
        int rightCol = rightWorldX / gp.tileSize;
        int topRow = topWorldY / gp.tileSize;
        int bottomRow = bottomWorldY / gp.tileSize;
        
        int tile1, tile2;
        
        // Predict the tile the entity is trying to move into based on direction
        switch(entity.direction) {
            case "up":
                topRow = (topWorldY - entity.speed) / gp.tileSize;
                // FIX: Array must be accessed as [Row][Col], NOT [Col][Row]
                tile1 = gp.tiles.map1[topRow][leftCol];
                tile2 = gp.tiles.map1[topRow][rightCol];
                if (gp.tiles.tiles[tile1].collision || gp.tiles.tiles[tile2].collision) {
                    entity.collision = true;
                }
                break;
                
            case "down":
                bottomRow = (bottomWorldY + entity.speed) / gp.tileSize;
                // FIX: Array must be accessed as [Row][Col]
                tile1 = gp.tiles.map1[bottomRow][leftCol];
                tile2 = gp.tiles.map1[bottomRow][rightCol];
                if (gp.tiles.tiles[tile1].collision || gp.tiles.tiles[tile2].collision) {
                    entity.collision = true;
                }
                break;
                
            case "left":
                leftCol = (leftWorldX - entity.speed) / gp.tileSize;
                // FIX: Array must be accessed as [Row][Col]
                tile1 = gp.tiles.map1[topRow][leftCol];
                tile2 = gp.tiles.map1[bottomRow][leftCol];
                if (gp.tiles.tiles[tile1].collision || gp.tiles.tiles[tile2].collision) {
                    entity.collision = true;
                }
                break;
                
            case "right":
                rightCol = (rightWorldX + entity.speed) / gp.tileSize;
                // FIX: Array must be accessed as [Row][Col]
                tile1 = gp.tiles.map1[topRow][rightCol];
                tile2 = gp.tiles.map1[bottomRow][rightCol];
                if (gp.tiles.tiles[tile1].collision || gp.tiles.tiles[tile2].collision) {
                    entity.collision = true;
                }
                break;
        }
    }
}