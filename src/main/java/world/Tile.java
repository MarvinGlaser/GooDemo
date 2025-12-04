package main.java.world;

import main.java.Logic.Resolver;
import main.java.SimObjects.SimObject;

public class Tile {
    private final Resolver resolver;
    private final Terrain terrain;
    private SimObject object;

    public Tile(Terrain terrain, SimObject object) {
        this.resolver = Resolver.getResolver();
        this.terrain = terrain;
        this.object = object;
    }

}
