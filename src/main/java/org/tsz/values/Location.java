package org.tsz.values;

import org.tsz.interfaces.LocationInterface;

public class Location extends AbstractValue implements LocationInterface {
    private final double x,y,z,yaw,pitch;
    public Location(double x, double y, double z, double yaw, double pitch) {
        super(SubvalueType.location);
        this.x = x;
        this.y = y;
        this.z = z;
        this.yaw = yaw;
        this.pitch = pitch;
    }

    @Override
    public String serialize() {
        return super.serialize() + String.format("\"x\":%s,\"y\":%s,\"z\":%s,\"yaw\":%s,\"pitch\":%s}",String.valueOf(x).replace(",","."),String.valueOf(y).replace(",","."),String.valueOf(z).replace(",","."),String.valueOf(yaw).replace(",","."),String.valueOf(pitch).replace(",","."));
    }

}
