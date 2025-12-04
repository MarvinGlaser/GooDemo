package main.java.Logic;

import main.java.SimObjects.SimObject;
import main.java.world.Tile;

import java.util.HashMap;

public class Resolver {

    private static Resolver resolver = null;
    private final HashMap<InteractionKey, InteractionHandler> interactionMap;

   private Resolver() {
       this.interactionMap = new HashMap<>();
   }

    public static Resolver getResolver() {
        if (resolver == null) {
            resolver = new Resolver();
        }
        return resolver;
    }

    public void register(InteractionKey key, InteractionHandler handler) {
       interactionMap.put(key, handler);
   }

    public void resolve(SimObject attacker, SimObject defender, Tile tile) throws RuntimeException {
       InteractionKey key = new InteractionKey(attacker.getType(), defender.getType());
       InteractionHandler handler = interactionMap.get(key);
       if (handler == null) {
           throw new RuntimeException(String.format("Key combination '%s' and '%s' does not exist"
                   , attacker.getType().getName()
                   , defender.getType().getName())
           );
       }
       handler.resolve(attacker, defender, tile);
    }

}
