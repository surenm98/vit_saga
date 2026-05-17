package maps;

import java.awt.Graphics2D;
import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;

import javax.imageio.ImageIO;

import main.GamePanel;

public class TileManager {
    public Tiles tiles[];
    GamePanel gp;
    public int map1[][];

    public TileManager(GamePanel gp) {
        this.gp = gp;
        // FIX 1: Array must be at least 100 to hold tile_99
        tiles = new Tiles[100]; 
        
        // FIX 2: Arrays are [Row][Col], not [Col][Row]
        map1 = new int[gp.maxWorldRow][gp.maxWorldCol];
        
        getTiles();
        getMap();
    }

    public void getTiles() {
        try {
            // List of all the specific tile IDs we generated
            int[] tileIds = {0, 1, 2, 3, 4, 5, 7, 9, 10, 11, 12, 13, 14, 16, 18, 20, 23, 99};

            // Loop through and load the PNGs dynamically
            for (int id : tileIds) {
                tiles[id] = new Tiles();
                tiles[id].tile = ImageIO.read(getClass().getResourceAsStream("/tiles/sample/tile_" + id + ".png"));
            }

            // Manually assign collision true ONLY to solid objects
            tiles[0].collision = true;   // Map Background / Out of bounds
            tiles[2].collision = true;   // Dense Trees
            tiles[5].collision = true;   // Water / Mambakkam Lake
            tiles[7].collision = true;   // Gates
            tiles[9].collision = true;   // Academic Blocks
            tiles[10].collision = true;  // Hostel Blocks
            tiles[11].collision = true;  // Gazebos
            tiles[99].collision = true;  // Map Labels

        } catch (Exception e) {
            System.out.println("Error loading a tile PNG!");
            e.printStackTrace();
        }
    }

    public void getMap() {
        try {
            InputStream is = getClass().getResourceAsStream("/maps/vit_game_map_4000x4000.csv");
            BufferedReader br = new BufferedReader(new InputStreamReader(is));
            
            int col = 0;
            int row = 0;
            
            while (row < gp.maxWorldRow) {
                String line = br.readLine();
                if (line == null) break;
                
                // FIX 3: Split the line ONCE per row, NOT inside the column loop!
                String num[] = line.split(",");
                
                while (col < gp.maxWorldCol && col < num.length) {
                    // Use trim() to safely remove any accidental hidden spaces
                    int num1 = Integer.parseInt(num[col].trim());
                    map1[row][col] = num1;
                    col++;
                }
                
                if (col == gp.maxWorldCol) {
                    col = 0;
                    row++;
                }
            }
            br.close();
            System.out.println("Map loaded successfully!");
            
        } catch (Exception e) {
            System.out.println("Error loading map text file!");
            e.printStackTrace(); // Never leave catch blocks empty, otherwise you won't know why it crashed!
        }
    }

    public void draw(Graphics2D g2) {
        int worldCol = 0;
        int worldRow = 0;
        
        while (worldCol < gp.maxWorldCol && worldRow < gp.maxWorldRow) {
            
            // FIX 4: worldX is Columns, worldY is Rows. 
            int worldX = worldCol * gp.tileSize;
            int worldY = worldRow * gp.tileSize;
            
            int screenX = worldX - gp.player.worldX + gp.player.screenX;
            int screenY = worldY - gp.player.worldY + gp.player.screenY;
            
            // Optimization: Only draw tiles that are visible on the camera screen
            if (worldX + gp.tileSize > gp.player.worldX - gp.player.screenX &&
                worldX - gp.tileSize < gp.player.worldX + gp.player.screenX &&
                worldY + gp.tileSize > gp.player.worldY - gp.player.screenY &&
                worldY - gp.tileSize < gp.player.worldY + gp.player.screenY) {
                
                // Ensure the tile actually exists before trying to draw it
                if (tiles[map1[worldRow][worldCol]] != null) {
                    g2.drawImage(tiles[map1[worldRow][worldCol]].tile, screenX, screenY, gp.tileSize, gp.tileSize, null);
                }
            }
            
            worldCol++;
            
            if (worldCol == gp.maxWorldCol) {
                worldCol = 0;
                worldRow++;
            }
        }
    }
}