package org.tsz.jjmc.operations.player;

import org.tsz.jjmc.enums.Operations;
import org.tsz.jjmc.interfaces.TextInterface;
import org.tsz.jjmc.operations.Operation;
import org.tsz.jjmc.values.Array;
import org.tsz.jjmc.values.Option;

public class PlayerShowInventoryMenu extends Operation {
    public PlayerShowInventoryMenu(Array items, TextInterface inventoryName, TextInterface customId) {
        super(Operations.PlayerShowInventoryMenu, new Option[]{
            new Option("items",items),
                new Option("name",inventoryName),
                new Option("custom_id",customId)
        });
    }
}
