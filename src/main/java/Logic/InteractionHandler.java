package main.java.Logic;

import main.java.SimObjects.SimObject;
import main.java.world.Tile;

public interface InteractionHandler {

    void resolve(SimObject attacker, SimObject defender, Tile tile);

}
