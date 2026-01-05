package h1;

public class Grid {
	private Cell[][] gridArray;
	
	public Cell[][] getGridArray() {
		return gridArray; 
	}
	public void setGridArray(Cell [][] gridArray) {
		this.gridArray = gridArray;
	}
	
	public Grid(Cell [] cells, int gridRows, int gridCols) {
		this.gridArray = new Cell [gridRows] [gridCols];
		for (int r = 0; r < gridRows; r++) {
		    for (int c = 0; c < gridCols; c++) {
		    	  gridArray[r][c] = new Cell(r, c, false);
		    }
		}
		for (Cell leb : cells) {
			if (0 <= leb.getIndexRow() && leb.getIndexRow()<= gridRows-1 && 0<= leb.getIndexCol() && leb.getIndexCol()<= gridCols-1) {
			gridArray[leb.getIndexRow()][leb.getIndexCol()].setAlive(true);
			}
		}
		for (Cell [] Zeilen : gridArray) {
			for (Cell einzelneZelle : Zeilen) {
				einzelneZelle.countLivingNeighbors(gridArray);
			}
		}
		
	}
	public void computeNextGen() {
		for (Cell [] Zeilen : gridArray) {
			for (Cell einzelneZelle : Zeilen) {
				einzelneZelle.countLivingNeighbors(gridArray);
			}
		}
		for (Cell [] Zeilen : gridArray) {
			for (Cell einzelneZelle : Zeilen) {
				if (einzelneZelle.isAliveNextGen()) {
				einzelneZelle.setAlive(true);
				}else {
					einzelneZelle.setAlive(false);
				}
			}
		}
		for (Cell [] Zeilen : gridArray) {
			for (Cell einzelneZelle : Zeilen) {
				einzelneZelle.countLivingNeighbors(gridArray);
			}
		}
	}
	public void computeGeneration(int n) {
		for (int j = 0; j < n ; j++) {
			computeNextGen();
		}
	}
}
