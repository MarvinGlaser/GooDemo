package main.java.SimObjects;

public class Goo implements SimObject {
    private int size;

    public Goo(int size){
        this.size = size;
    }

    @Override
    public ObjectType getType() {
        return ObjectType.Goo;
    }

    @Override
    public boolean isReady(){
        return this.size != 1;
    }

    @Override
    public void activate() {

    }

}
