class StudyTable {

	String brand;
	String woodMaterial;
	int drawerCount;
	boolean isFoldable;
	double price;
	int warrantyMonths;
	int widthCm;

	StudyTable(String brand, String woodMaterial, int drawerCount, boolean isFoldable, double price, int warrantyMonths, int widthCm) {
		System.out.println("Before Using This Keyword");
		System.out.println(brand);
		System.out.println(this.brand);
		System.out.println(woodMaterial);
		System.out.println(this.woodMaterial);
		System.out.println(drawerCount);
		System.out.println(this.drawerCount);
		System.out.println(isFoldable);
		System.out.println(this.isFoldable);
		System.out.println(price);
		System.out.println(this.price);
		System.out.println(warrantyMonths);
		System.out.println(this.warrantyMonths);
		System.out.println(widthCm);
		System.out.println(this.widthCm);

		this.brand = brand;
		this.woodMaterial = woodMaterial;
		this.drawerCount = drawerCount;
		this.isFoldable = isFoldable;
		this.price = price;
		this.warrantyMonths = warrantyMonths;
		this.widthCm = widthCm;

		System.out.println("After Using This Keyword");
		System.out.println(brand);
		System.out.println(this.brand);
		System.out.println(woodMaterial);
		System.out.println(this.woodMaterial);
		System.out.println(drawerCount);
		System.out.println(this.drawerCount);
		System.out.println(isFoldable);
		System.out.println(this.isFoldable);
		System.out.println(price);
		System.out.println(this.price);
		System.out.println(warrantyMonths);
		System.out.println(this.warrantyMonths);
		System.out.println(widthCm);
		System.out.println(this.widthCm);
	}
}