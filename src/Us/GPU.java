package Us;

public class GPU {
	protected String Brand;
	protected int Year;
	
	public GPU (String brand, int year) {
        this.Brand = brand;
        this.Year = year;
    }

    protected void info() {
        System.out.println("Brand: " + Brand + ", Year: " + Year);
    }

	public void Display() {
	}
}