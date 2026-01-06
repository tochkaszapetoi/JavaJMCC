package org.tsz;

import org.tsz.blockLines.BlockLine;
import org.tsz.interfaces.Component;

import java.util.ArrayList;
import java.util.List;

public class Handler implements Component {
    private final List<BlockLine> blocks = new ArrayList<>();
    public void add(BlockLine blockLine) {
        blockLine.setPosition(blocks.size());
        blocks.add(blockLine);
    }

    @Override
    public String serialize() {
        StringBuilder builder = new StringBuilder();
        for (BlockLine blockLine : blocks) {
            builder.append(blockLine.serialize()+",");
        }
        builder.deleteCharAt(builder.length()-1);
        return "{\"handlers\": [" +
                builder +
                "]" + "}";
    }
}
