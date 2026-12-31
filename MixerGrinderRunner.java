class MixerGrinderRunner {
	public static void main(String[] mixer) {
		System.out.println("-------------------Object 1-------------------------------");
		MixerGrinder mixerOne = new MixerGrinder("Preethi", "ABS Plastic", 3, true, 4250.50, 24, 750);
		System.out.println("-------------------Object 2-------------------------------");
		MixerGrinder mixerTwo = new MixerGrinder("Prestige", "Steel", 4, true, 3899.00, 24, 750);
		System.out.println("-------------------Object 3-------------------------------");
		MixerGrinder mixerThree = new MixerGrinder("Bosch", "Plastic", 4, true, 6499.75, 24, 1000);
		System.out.println("-------------------Object 4-------------------------------");
		MixerGrinder mixerFour = new MixerGrinder("Philips", "ABS Plastic", 3, true, 3550.00, 24, 750);
		System.out.println("-------------------Object 5-------------------------------");
		MixerGrinder mixerFive = new MixerGrinder("Butterfly", "Plastic", 3, false, 2499.50, 12, 550);
		System.out.println("-------------------Object 6-------------------------------");
		MixerGrinder mixerSix = new MixerGrinder("Sujata", "Heavy Polymer", 3, true, 5890.00, 24, 900);
		System.out.println("-------------------Object 7-------------------------------");
		MixerGrinder mixerSeven = new MixerGrinder("Bajaj", "Plastic", 3, true, 2299.25, 12, 500);
		System.out.println("-------------------Object 8-------------------------------");
		MixerGrinder mixerEight = new MixerGrinder("Havells", "ABS Body", 4, true, 4750.00, 24, 800);
		System.out.println("-------------------Object 9-------------------------------");
		MixerGrinder mixerNine = new MixerGrinder("Pigeon", "Plastic", 3, false, 1999.00, 12, 550);
		System.out.println("-------------------Object 10-------------------------------");
		MixerGrinder mixerTen = new MixerGrinder("Panasonic", "Polycarbonate", 4, true, 5150.50, 24, 600);
	}
}