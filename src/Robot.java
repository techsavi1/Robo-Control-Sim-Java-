public abstract class Robot{
    private String name;
    private int x;
    private int y;

    public Robot(String name, int x, int y){  // public Robot is a contructor - gives new robot it's starting values
    // object is the Robot built from this. the code that runs when you build "new" is for the constructor
        this.name = name;
	this.x = x;
	this.y = y;
    }

    public abstract void move();
    public int getX() { return x; }
    protected void setX(int x) { this.x = x; }

    @Override
    public String toString() {
	return r " is at " + getX();


    }

    public abstract steer();
    public int getX() {return x; }
    public int getY() {return y; }
    public int setY() {return y = 
}

