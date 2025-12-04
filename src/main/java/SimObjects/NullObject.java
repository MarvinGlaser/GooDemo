package main.java.SimObjects;

public class NullObject implements SimObject {

    public NullObject(){}

    @Override
    public ObjectType getType() {
        return ObjectType.Null;
    }

    @Override
    public boolean isReady(){
        return false;
    }

    @Override
    public void activate() {}

}


