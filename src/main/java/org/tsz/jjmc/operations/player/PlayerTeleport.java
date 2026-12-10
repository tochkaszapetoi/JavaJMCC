package org.tsz.jjmc.operations.player;

import org.tsz.jjmc.interfaces.LocationInterface;
import org.tsz.jjmc.operations.Operation;
import org.tsz.jjmc.enums.Operations;
import org.tsz.jjmc.values.Option;
import org.tsz.jjmc.values.Switch;

public class PlayerTeleport extends Operation {
    public PlayerTeleport(LocationInterface location, Switch keep_rotation, Switch keep_velocity, Switch dismount) {
        super(Operations.PlayerTeleport, new Option[]{
                new Option("location",location),
                new Option("keep_rotation",keep_rotation),
                new Option("keep_velocity",keep_velocity),
                new Option("dismount",dismount)
        });
    }
}
