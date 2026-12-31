class TrolleyBag {

	String brand;
	String shellMaterial;
	int wheelCount;
	boolean hasTsaLock;
	double price;
	int warrantyMonths;
	int capacityLitres;

	TrolleyBag(String brand, String shellMaterial, int wheelCount, boolean hasTsaLock, double price, int warrantyMonths, int capacityLitres) {
		System.out.println("Before Using This Keyword");
		System.out.println(brand);
		System.out.println(this.brand);
		System.out.println(shellMaterial);
		System.out.println(this.shellMaterial);
		System.out.println(wheelCount);
		System.out.println(this.wheelCount);
		System.out.println(hasTsaLock);
		System.out.println(this.hasTsaLock);
		System.out.println(price);
		System.out.println(this.price);
		System.out.println(warrantyMonths);
		System.out.println(this.warrantyMonths);
		System.out.println(capacityLitres);
		System.out.println(this.capacityLitres);

		this.brand = brand;
		this.shellMaterial = shellMaterial;
		this.wheelCount = wheelCount;
		this.hasTsaLock = hasTsaLock;
		this.price = price;
		this.warrantyMonths = warrantyMonths;
		this.capacityLitres = capacityLitres;

		System.out.println("After Using This Keyword");
		System.out.println(brand);
		System.out.println(this.brand);
		System.out.println(shellMaterial);
		System.out.println(this.shellMaterial);
		System.out.println(wheelCount);
		System.out.println(this.wheelCount);
		System.out.println(hasTsaLock);
		System.out.println(this.hasTsaLock);
		System.out.println(price);
		System.out.println(this.price);
		System.out.println(warrantyMonths);
		System.out.println(this.warrantyMonths);
		System.out.println(capacityLitres);
		System.out.println(this.capacityLitres);
	}
}