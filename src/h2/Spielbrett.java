package h2;

public class Spielbrett {
	private Feld [][] brett;
	private int dim; 
	
	public void setBrett(Feld [][] brett) {
		this.brett = brett; 
	}
	public Feld[][] getBrett(){
		return brett; 
	}
	public void setDim(int dim) {
		this.dim = dim; 
	}
	public int getDim () {
		return dim; 
	}
	
	public Spielbrett(int dim) {
		this.dim = dim; 
		brett = new Feld [dim][dim];
	}
}
