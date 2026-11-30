public class WheeledRobot extends Robot {
    public WheeledRobot(String name){
        super(name, 0, 0);
    }	

    @Override
    public void move(){
        setX(getX() + 1); // because x is private in x=x+1, and we need access, we introduce getters and setters
    
    }
    
    @Override
    public void steer(){
        if (isBlocked()){
            for(int i = 1; i < 3; i++){
                setX(getX() - 1);
                setY(getY() + 1); // right
                setX(getX() + 5);
	    }
        }
    }

}
