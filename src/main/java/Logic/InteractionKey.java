package main.java.Logic;

import main.java.SimObjects.ObjectType;

public class InteractionKey {
    private final ObjectType a;
    private final ObjectType b;

    public InteractionKey(ObjectType a, ObjectType b) {
        this.a = a;
        this.b = b;
    }

    @Override
    public boolean equals(Object other){
        if (this == other) return true;
        if (!(other instanceof InteractionKey)) return false;
        return (a == ((InteractionKey) other).a && b == ((InteractionKey) other).b);
    }

    @Override
    public int hashCode() {
        return 31 * a.hashCode() + b.hashCode();
    }

}
