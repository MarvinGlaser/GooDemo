package main.java.SimObjects;

public interface SimObject {

    ObjectType getType();

    boolean isReady();

    void activate();

}
