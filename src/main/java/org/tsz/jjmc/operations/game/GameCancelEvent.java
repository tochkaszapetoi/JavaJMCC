package org.tsz.jjmc.operations.game;

import org.tsz.jjmc.operations.Operation;
import org.tsz.jjmc.enums.Operations;
import org.tsz.jjmc.values.Option;

public class GameCancelEvent extends Operation {
    public GameCancelEvent() {
        super(Operations.GameCancelEvent, new Option[]{});
    }
}
