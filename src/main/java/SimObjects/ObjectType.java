package main.java.SimObjects;

public enum ObjectType {
    Goo("Goo")
    , Null("NullObject");

    private final String name;

    ObjectType(String name) { this.name = name; }

    public String getName() { return name; }

}
