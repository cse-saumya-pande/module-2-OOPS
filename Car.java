public class Car{
	// private String model;
	private String color;
	private String make;
	private String brand;
	private double price;
	//private Engine engine; 
	public Car(String brand, String color, String make, double price){ //Engine engine (dependency injection pattern // now pass the argument )
		this.brand = brand;
		this.color = color;
		this.make = make;
		this.price = price;
		// this.engine = engine;
	}

	//Has a 
	Engine engine = new Engine(123.00,1332,1233.090);
	// has a (flexible aggregation i.e. could be any and arent dependent)
	MediaPlayer mediaPlayer;

	public String getMake(){
		return make;
	}

	public void setMake(String make){
		this.make = make;
	}

	public String getBrand(){
		return brand;
	}

	public void setBrand(String brand){
			this.brand = brand;
	}

	public void setPrice(double price){
		this.price = price;
	}

	public double getPrice(){
		return price;
	}

	public String getColor(){
		return color;
	}

	public void setColor(String color){
		this.color = color;
	}

	//============ READ ONLY HERE =============
	public  Engine getEngine(){
		return engine;
	}

	public MediaPlayer getMediaPlayer(){
		return mediaPlayer;
	}

	//============= WRITE ONLY ==============
	public void setMediaPlayer(MediaPlayer mediaPlayer){
		this.mediaPlayer = mediaPlayer;
	}

	public void displayMediaPlayer(MediaPlayer mediaPlayer){
		System.out.println("Car details ");
		System.out.println("-------------------");
		System.out.println("Brand : " + getBrand());
		System.out.println("Make : " + getMake());
		System.out.println("Price : " + getPrice());
		System.out.println("Color : " + getColor());
		System.out.println();
	}
	
}