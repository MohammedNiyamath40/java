class House{
	
	int noOfDoors;
	String color;
	int windows;
	int fans;
	int rooms;
	String houseName;
	String address;
	
	House(int noOfDoors, String color, int windows, int fans){
		System.out.println(noOfDoors);
		System.out.println(this.noOfDoors);
		System.out.println(color);
		System.out.println(this.color);
		
		
		this.noOfDoors = noOfDoors;
		this.color = color;
		this.windows = windows;
		this.fans = fans;
		
		System.out.println(noOfDoors);
		System.out.println(this.noOfDoors);
		System.out.println(color);
		System.out.println(this.color);
	}
}