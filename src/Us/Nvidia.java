package Us;

public class Nvidia extends GPU {
	private String price;

	public Nvidia(String brand, int year, String price) {
		super(brand, year);
		this.price = price;
	}
	@SuppressWarnings("unused")
	private void checkprice() {
        System.out.println("GPU Price: " + price );
    }
	public void display() {
        info();
        System.out.println("Price: " + price);
    }

}