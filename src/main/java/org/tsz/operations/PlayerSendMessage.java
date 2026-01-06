package org.tsz.operations;

import org.tsz.blockLines.BlockLine;
import org.tsz.values.Array;
import org.tsz.values.Option;


public class PlayerSendMessage extends Operation {
    public PlayerSendMessage(Array array) {
        super(Operations.player_send_message, new Option[]{new Option("messages",array)});
    }

    public PlayerSendMessage(Array array, BlockLine blockLine) {
        super(Operations.player_send_message, new Option[]{new Option("messages",array)},blockLine);
    }
}
