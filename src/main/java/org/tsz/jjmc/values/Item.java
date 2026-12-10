package org.tsz.jjmc.values;

import org.tsz.jjmc.enums.ValueType;
import org.tsz.jjmc.interfaces.ItemInterface;
import org.tsz.jjmc.util.ItemCompressor;

import java.util.HashMap;
import java.util.Map;

public class Item extends AbstractValue implements ItemInterface {
    private final Map<String,Object> data;
    public static final EmptyItem EMPTY_ITEM = new EmptyItem();

    public Item(String compressed) {
        super(ValueType.Item);
        data = ItemCompressor.decompress(compressed);
    }
    public Item(Map<String,Object> data) {
        super(ValueType.Item);
        this.data = new HashMap<>(data);
    }
    public Item(String compressed, int count) {
        super(ValueType.Item);
        data = ItemCompressor.decompress(compressed);
        data.replace("count",count);
    }
    public Item(String compressed, int count, String id) {
        super(ValueType.Item);
        data = ItemCompressor.decompress(compressed);
        data.replace("count",count);
        data.replace("id",id);
    }

    @Override
    public String serialize() {
        return super.serialize() + String.format("\"item\":\"%s\"}",ItemCompressor.compress(data));
    }
}
