package main;

import entity.Entity;

public class CollisionChecker {
	GamePanel gp;
	public CollisionChecker(GamePanel gp) {
		this.gp=gp ;
	}
	public void checkTile(Entity entity) {
		int leftWorldX=entity.worldX+entity.solidArea.x;
		int rightWorldX=entity.worldX+entity.solidArea.x+entity.solidArea.width;
		int topWorldY=entity.worldY+entity.solidArea.y;
		int bottomWorldY=entity.worldY+entity.solidArea.y+entity.solidArea.height;
		
		int leftCol=leftWorldX/gp.tileSize;
		int rightCol=rightWorldX/gp.tileSize;
		int topRow=topWorldY/gp.tileSize;
		int bottomRow=bottomWorldY/gp.tileSize;
		
		int tile1,tile2;
		switch(entity.direction) {
		case "up":
			topRow=(topWorldY-entity.speed)/gp.tileSize;
			tile1=gp.tiles.map1[leftCol][topRow];
			tile2=gp.tiles.map1[rightCol][topRow];
//			System.out.println(leftCol+" "+topRow);
//			System.out.println(rightCol+" "+topRow);
			if(gp.tiles.tiles[tile1].collision==true||gp.tiles.tiles[tile2].collision==true) {
				entity.collision=true;
				
			}
			break;
		case "down":
			bottomRow=(bottomWorldY+entity.speed)/gp.tileSize;
			tile1=gp.tiles.map1[leftCol][bottomRow];
			tile2=gp.tiles.map1[rightCol][bottomRow];
			if(gp.tiles.tiles[tile1].collision==true||gp.tiles.tiles[tile2].collision==true) {
				entity.collision=true;
			}
			break;
		case "left":
			leftCol=(leftWorldX-entity.speed)/gp.tileSize;
			tile1=gp.tiles.map1[leftCol][topRow];
			tile2=gp.tiles.map1[leftCol][bottomRow];
			if(gp.tiles.tiles[tile1].collision==true||gp.tiles.tiles[tile2].collision==true) {
				entity.collision=true;
			}
			break;
		case "right":
			rightCol=(rightWorldX+entity.speed)/gp.tileSize;
			tile1=gp.tiles.map1[rightCol][topRow];
			tile2=gp.tiles.map1[rightCol][bottomRow];
			if(gp.tiles.tiles[tile1].collision==true||gp.tiles.tiles[tile2].collision==true) {
				entity.collision=true;
			}
			break;
		}
	}
}
