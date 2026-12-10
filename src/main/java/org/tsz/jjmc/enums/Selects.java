package org.tsz.jjmc.enums;

public enum Selects{
    Reset("reset"),
    EventTarget("event_target"),
    RandomPlayer("random_player"),
    RandomMob("random_mob"),
    RandomEntity("random_entity"),
    LastMob("last_mob"),
    LastEntity("last_entity"),
    PlayerByName("player_by_name"),
    MobByName("mob_by_name"),
    EntityByName("entity_by_name"),
    AllPlayers("all_players"),
    AllMobs("all_mobs"),
    AllEntities("all_entities");
    
    private final String jsonName;

    Selects(String jsonName) {
        this.jsonName = jsonName;
    }


    public String jsonName() {
        return jsonName;
    }
}
