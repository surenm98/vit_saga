package maps;

import java.awt.Graphics2D;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;

import javax.imageio.ImageIO;

import main.GamePanel;

public class TileManager {
	public Tiles tiles[];
	GamePanel gp;
	public int map1[][];
	public TileManager(GamePanel gp) {
		this.gp=gp;
		tiles= new Tiles[10];
		map1=new int[gp.maxWorldCol][gp.maxWorldRow];
		getTiles();
		getMap();
	}
	public void getTiles() {
		try {
			tiles[0]= new Tiles();
			tiles[0].tile = ImageIO.read(getClass().getResourceAsStream("/tiles/grass.png"));
			tiles[1]= new Tiles();
			tiles[1].tile = ImageIO.read(getClass().getResourceAsStream("/tiles/wall.png"));
			tiles[1].collision=true;
			tiles[2]= new Tiles();
			tiles[2].tile = ImageIO.read(getClass().getResourceAsStream("/tiles/water.png"));
			tiles[2].collision=true;
			tiles[3]= new Tiles();
			tiles[3].tile = ImageIO.read(getClass().getResourceAsStream("/tiles/earth.png"));
			tiles[4]= new Tiles();
			tiles[4].tile = ImageIO.read(getClass().getResourceAsStream("/tiles/tree.png"));
			tiles[4].collision=true;
			tiles[5]= new Tiles();
			tiles[5].tile = ImageIO.read(getClass().getResourceAsStream("/tiles/sand.png"));
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}
	public void getMap() {
		try {
			InputStream is=getClass().getResourceAsStream("/maps/world01.txt");
			BufferedReader br= new BufferedReader(new InputStreamReader(is));
			int col=0,row=0;
			while(col<gp.maxWorldCol&&row<gp.maxWorldRow) {
				String line=br.readLine	();
				while(col<gp.maxWorldRow) {
					String num[]=line.split(" ");
					int num1=Integer.parseInt(num[col]);
					map1[row][col]=num1;
					col++;
				}
				if(col==gp.maxWorldCol) {
					col=0;
					row++;
				}
			}
			br.close();
		} catch(IOException e) {
			
		}
	}
	public void draw(Graphics2D g2) {
//		for(int i=0;i<gp.maxWorldRow;i++) {
//			for(int j=0;j<gp.maxWorldCol;j++)System.out.print(" "+map1[i][j]);
//			System.out.println();
//		}
		int worldCol=0,worldRow=0;
		while(worldCol<gp.maxWorldCol&&worldRow<gp.maxWorldRow) {
			int worldX=gp.tileSize*worldRow;
			int worldY=gp.tileSize*worldCol;
			int screenX=worldX-gp.player.worldX+gp.player.screenX;
			int screenY=worldY-gp.player.worldY+gp.player.screenY;
			if(worldX+gp.tileSize>gp.player.worldX-gp.player.screenX &&
			   worldX -gp.tileSize<gp.player.worldX+gp.player.screenX &&
			   worldY+gp.tileSize>gp.player.worldY-gp.player.screenY &&
			   worldY -gp.tileSize<gp.player.worldY+gp.player.screenY )
			g2.drawImage(tiles[(map1[worldRow][worldCol])].tile, screenX, screenY, gp.tileSize, gp.tileSize , null);
			worldCol++;
			if(worldCol==gp.maxWorldCol) {
				worldCol=0;
				worldRow++;
			}
		}
//		g2.drawImage(tiles[1].tile, 0, 0, gp.tileSize, gp.tileSize , null);
	}
}
