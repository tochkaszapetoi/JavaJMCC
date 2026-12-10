package org.tsz.jjmc.enums;

public enum Selections {
    Current("current"),
    Default("default"), // NotSupported in entity operations
    DefaultEntity("default_entity"), //NotSupported in player operations
    KillerEntity("killer_entity"),
    DamagerEntity("damager_entity"),
    VictimEntity("victim_entity"),
    ShooterEntity("shooter_entity"),
    Projectile("projectile"),
    LastEntity("last_entity"),
    Null("null")
    //TODO: add random entity, add every mob, add every entity
    // FIXME: Исправить баг

    ;

    private final String jsonName;

    Selections(String jsonName) {
        this.jsonName = jsonName;
    }


    public String jsonName() {
        return jsonName;
    }
}
