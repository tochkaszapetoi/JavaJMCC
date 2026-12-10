package org.tsz.jjmc.values;

import org.tsz.jjmc.enums.Enums;

public class Switch extends Enum{
    public Switch(boolean val) {
        super(val ? Enums.TRUE : Enums.FALSE);
    }
}
