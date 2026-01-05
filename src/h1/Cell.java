package h1;

public class Cell {
	public int getIndexRow() {
		return indexRow;
	}
	public void setIndexRow(int indexRow) {
		this.indexRow = indexRow;
	}
	public int getIndexCol() {
		return indexCol;
	}
	public void setIndexCol(int indexCol) {
		this.indexCol = indexCol;
	}
	public boolean isAlive() {
		return alive;
	}
	public void setAlive(boolean alive) {
		this.alive = alive;
	}
	public int getNumLivingNeighbors() {
		return numLivingNeighbors;
	}
	public void setNumLivingNeighbors(int numLivingNeighbors) {
		this.numLivingNeighbors = numLivingNeighbors;
	}
	public boolean isAliveNextGen() {
		return isAliveNextGen;
	}
	public void setAliveNextGen(boolean isAliveNextGen) {
		this.isAliveNextGen = isAliveNextGen;
	}
	private int indexRow; 
	private int indexCol; 
	private boolean alive; 
	private int numLivingNeighbors;
	private boolean isAliveNextGen; 
	
	public Cell (int indexRow, int indexCol, boolean alive) {
		this.indexRow = indexRow; 
		this.indexCol = indexCol; 
		this.alive= alive; 
	}
	
	public Cell (int indexRow, int indexCol) {
		this.indexRow = indexRow; 
		this.indexCol = indexCol;
	}
	
	public void countLivingNeighbors(Cell [][] gridArray) {
		int sum = 0; 
		for (int k = indexRow -1; k <= indexRow +1; k++) {
			for (int c = indexCol -1; c <= indexCol +1; c++) {
				if (k < 0 || c < 0 || k > gridArray.length -1 || c > gridArray[0].length -1) continue; 
				if (k == indexRow && c == indexCol) continue; 
				if (gridArray[k][c].isAlive()) sum++; 
			}
		}
		numLivingNeighbors = sum; 
		decideNextStatus();
	}
	
	private void decideNextStatus() {
		if (alive) {
			if (numLivingNeighbors == 2 || numLivingNeighbors == 3) {
				isAliveNextGen = true; 
			}
			else {
				isAliveNextGen = false; 
			}
		}
		else {
			if (numLivingNeighbors == 3) {
				isAliveNextGen = true; 
			}
			else {
				isAliveNextGen = false; 
			}
		}
	}
}
