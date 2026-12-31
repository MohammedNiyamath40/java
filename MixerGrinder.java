class MixerGrinder {

	String brand;
	String bodyMaterial;
	int jarCount;
	boolean hasOverloadProtection;
	double price;
	int warrantyMonths;
	int motorWatts;

	MixerGrinder(String brand, String bodyMaterial, int jarCount, boolean hasOverloadProtection, double price, int warrantyMonths, int motorWatts) {
		System.out.println("Before Using This Keyword");
		System.out.println(brand);
		System.out.println(this.brand);
		System.out.println(bodyMaterial);
		System.out.println(this.bodyMaterial);
		System.out.println(jarCount);
		System.out.println(this.jarCount);
		System.out.println(hasOverloadProtection);
		System.out.println(this.hasOverloadProtection);
		System.out.println(price);
		System.out.println(this.price);
		System.out.println(warrantyMonths);
		System.out.println(this.warrantyMonths);
		System.out.println(motorWatts);
		System.out.println(this.motorWatts);

		this.brand = brand;
		this.bodyMaterial = bodyMaterial;
		this.jarCount = jarCount;
		this.hasOverloadProtection = hasOverloadProtection;
		this.price = price;
		this.warrantyMonths = warrantyMonths;
		this.motorWatts = motorWatts;

		System.out.println("After Using This Keyword");
		System.out.println(brand);
		System.out.println(this.brand);
		System.out.println(bodyMaterial);
		System.out.println(this.bodyMaterial);
		System.out.println(jarCount);
		System.out.println(this.jarCount);
		System.out.println(hasOverloadProtection);
		System.out.println(this.hasOverloadProtection);
		System.out.println(price);
		System.out.println(this.price);
		System.out.println(warrantyMonths);
		System.out.println(this.warrantyMonths);
		System.out.println(motorWatts);
		System.out.println(this.motorWatts);
	}
}