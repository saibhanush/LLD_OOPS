package Protype_DP;

import java.util.HashMap;
import java.util.Map;

public class Registry<Entity,Entity_type> {
    private Map<Entity_type,Entity> registry = new HashMap<>();
    public void store(Entity_type type, Entity BackgroundObject){
        registry.put(type,BackgroundObject);
    }
    public Entity get(Entity_type type){
        return registry.get(type);
    }
}
