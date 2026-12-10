package org.tsz.jjmc.operations.player;

import org.tsz.jjmc.enums.Enums;
import org.tsz.jjmc.operations.Operation;
import org.tsz.jjmc.enums.Operations;
import org.tsz.jjmc.values.Array;
import org.tsz.jjmc.values.Enum;
import org.tsz.jjmc.values.Option;


public class PlayerSendMessage extends Operation {
    public PlayerSendMessage(Array array, Enum _enum) {
        super(Operations.PlayerSendMessage, new Option[]{
                new Option("messages",array),
                (_enum.getEnum() == Enums.NULL ? null : new Option("merging",_enum))
        });
    }
}
