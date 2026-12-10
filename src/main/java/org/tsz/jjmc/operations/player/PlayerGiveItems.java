package org.tsz.jjmc.operations.player;

import org.tsz.jjmc.interfaces.ItemInterface;
import org.tsz.jjmc.interfaces.NumberInterface;
import org.tsz.jjmc.operations.Operation;
import org.tsz.jjmc.enums.Operations;
import org.tsz.jjmc.values.Array;
import org.tsz.jjmc.values.Option;

import java.util.List;

public class PlayerGiveItems extends Operation {
    public PlayerGiveItems(Array items, NumberInterface amount) {
        super(Operations.PlayerGiveItems, new Option[]{
                new Option("items",items),
                new Option("amount", amount)
        });
    }
}
