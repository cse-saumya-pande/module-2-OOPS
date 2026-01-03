class Sub extends Super{
	public String nsv = "Sub class";
	public void nsm(){
		System.out.println("nsm()  of the Sub class");
	}
	// can use the this keyword
	public void printSubDetails(){
		System.out.println("Sub class Details");
		System.out.println(nsv);
		nsm();
		System.out.println();
	}
	//use the super keyword
	public void printSuperDetails(){
		System.out.println("Super class Details");
		System.out.println(super.nsv);
		super.nsm();

	}
}