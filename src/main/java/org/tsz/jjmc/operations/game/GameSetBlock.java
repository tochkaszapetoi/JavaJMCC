package org.tsz.jjmc.operations.game;

import org.tsz.jjmc.interfaces.BlockInterface;
import org.tsz.jjmc.interfaces.LocationInterface;
import org.tsz.jjmc.operations.Operation;
import org.tsz.jjmc.enums.Operations;
import org.tsz.jjmc.values.Array;
import org.tsz.jjmc.values.Option;

import java.util.List;

public class GameSetBlock extends Operation {
    public GameSetBlock(List<? extends LocationInterface> locations, BlockInterface block) {
        super(Operations.GameCancelEvent, new Option[]{
            new Option("locations",new Array(locations)),
            new Option("block",block)
        });
    }
}
