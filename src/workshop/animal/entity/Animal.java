package workshop.animal.entity;

public abstract class Animal {
	protected int legs;
	
	protected Animal(int legs) {
		this.legs = legs;
	}

	//abstract method
	public abstract void eat();
	
	//concrete method
	public void walk() {
		System.out.println("legs :" + legs);
	}
}



