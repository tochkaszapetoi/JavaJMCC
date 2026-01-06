package org.tsz.blockLines;

public class Function extends BlockLine{

    public Function(LineType lineType) {
        super(LineType.function, Events.NotAnEvent);
    }

    @Override
    public String serialize() {
        String out = super.serialize();
        out = out.substring(0,out.length()-1);

        return out;
    }
}
