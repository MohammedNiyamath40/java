class Helmet {

	String brand;
	String visorType;
	int airVents;
	boolean isIsiCertified;
	double price;
	int warrantyMonths;
	int weightGrams;

	Helmet(String brand, String visorType, int airVents, boolean isIsiCertified, double price, int warrantyMonths, int weightGrams) {
		System.out.println("Before Using This Keyword");
		System.out.println(brand);
		System.out.println(this.brand);
		System.out.println(visorType);
		System.out.println(this.visorType);
		System.out.println(airVents);
		System.out.println(this.airVents);
		System.out.println(isIsiCertified);
		System.out.println(this.isIsiCertified);
		System.out.println(price);
		System.out.println(this.price);
		System.out.println(warrantyMonths);
		System.out.println(this.warrantyMonths);
		System.out.println(weightGrams);
		System.out.println(this.weightGrams);

		this.brand = brand;
		this.visorType = visorType;
		this.airVents = airVents;
		this.isIsiCertified = isIsiCertified;
		this.price = price;
		this.warrantyMonths = warrantyMonths;
		this.weightGrams = weightGrams;

		System.out.println("After Using This Keyword");
		System.out.println(brand);
		System.out.println(this.brand);
		System.out.println(visorType);
		System.out.println(this.visorType);
		System.out.println(airVents);
		System.out.println(this.airVents);
		System.out.println(isIsiCertified);
		System.out.println(this.isIsiCertified);
		System.out.println(price);
		System.out.println(this.price);
		System.out.println(warrantyMonths);
		System.out.println(this.warrantyMonths);
		System.out.println(weightGrams);
		System.out.println(this.weightGrams);
	}
}