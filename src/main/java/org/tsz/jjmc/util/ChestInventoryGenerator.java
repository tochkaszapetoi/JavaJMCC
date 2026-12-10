package org.tsz.jjmc.util;

import org.tsz.jjmc.interfaces.ItemInterface;
import org.tsz.jjmc.values.Array;
import org.tsz.jjmc.values.Item;

import java.util.HashMap;
import java.util.Map;

public class ChestInventoryGenerator {
    private final Map<Integer, ItemInterface> items = new HashMap<>();

    public ChestInventoryGenerator() {
        for (int i = 0; i<=27; i++) {
            items.put(i,Item.EMPTY_ITEM);
        }
    }
    /**
     * <font color="red">!!ATTENTION!! THIS FUNCTION DOES NOT CREATE A BLOCK ACTION AND IS ONLY NEEDED TO SET UP YOUR INVENTORY</font>
    **/
    public void setItem(int index, Item item) {
        items.put(index,item);
    }
    /**
     * <font color="red">!!ATTENTION!! THIS FUNCTION DOES NOT CREATE A BLOCK ACTION AND IS ONLY NEEDED TO SET UP YOUR INVENTORY</font>
     **/
    public void empty(int index) {
        items.put(index,Item.EMPTY_ITEM);
    }
    public Array generate() {
        return new Array(items.values().stream().toList());
    }
}
