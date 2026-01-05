package h2;

public class Spielstein {
	public int getCurrentRow() {
		return currentRow;
	}
	public void setCurrentRow(int currentRow) {
		this.currentRow = currentRow;
	}
	public int getCurrentCol() {
		return currentCol;
	}
	public void setCurrentCol(int currentCol) {
		this.currentCol = currentCol;
	}
	public Spielbrett getBrett() {
		return brett;
	}
	public void setBrett(Spielbrett brett) {
		this.brett = brett;
	}
	private int currentRow; 
	private int currentCol; 
	private Spielbrett brett; 
	
	public Spielstein(Spielbrett brett, int indexRow, int indexCol) {
		currentRow = indexRow; 
		currentCol = indexCol; 
		this.brett = brett; 
	}
	
	private boolean movesOut() {
		int r = currentRow;
		int c = currentCol; 
		Feld [][] b = brett.getBrett();
		if (r==0 && b[r][c].getDirection() == 'U' ) {
			return true; 
		}
		if (r == b.length -1  && b[r][c].getDirection() == 'D') {
			return true;
		}
		if (c == 0 && b[r][c].getDirection() == 'L') {
			return true; 
		}
		if (c == b.length -1 && b[r][c].getDirection() == 'R') {
			return true; 
		}else {
			return false; 
		}
	}
	
	public void go(int n) {
		for (int i = 0; i < n; i++) {
			if (movesOut()) continue;
			if (!brett.getBrett()[currentRow][currentCol].isBoese()) continue;
			else {
				if (brett.getBrett()[currentRow][currentCol].getDirection() == 'U') currentRow --; 
				if (brett.getBrett()[currentRow][currentCol].getDirection() == 'D') currentRow ++; 
				if (brett.getBrett()[currentRow][currentCol].getDirection() == 'L') currentCol --; 
				if (brett.getBrett()[currentRow][currentCol].getDirection() == 'R') currentCol ++;
			}
		}
	}
}
