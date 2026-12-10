package org.tsz.jjmc;

import org.tsz.jjmc.blockLines.BlockLine;
import org.tsz.jjmc.blockLines.Event;
import org.tsz.jjmc.enums.*;
import org.tsz.jjmc.operations.ifVariable.IfVariableEquals;
import org.tsz.jjmc.operations.player.PlayerSendMessage;
import org.tsz.jjmc.operations.player.PlayerShowInventoryMenu;
import org.tsz.jjmc.operations.player.PlayerTeleport;
import org.tsz.jjmc.operations.select.Select;
import org.tsz.jjmc.util.ChestInventoryGenerator;
import org.tsz.jjmc.util.ItemCompressor;
import org.tsz.jjmc.values.*;
import org.tsz.jjmc.values.Enum;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

//        new IfVariableEquals(new GameValue("name", Selections.Default), List.of(new Text("MirchikM", ParsingMode.plain)))
//                .add(new PlayerTeleport(new Location(9.5,4,10.5,0,0)))
//                .add(event);

//TODO: add marker in SetVariableRemainder, SetVariableGetItemType, GameSetBlock
public class Main {
    public static void main(String[] args) {
        System.out.println(ItemCompressor.decompress("H4sIAAAAAAAA/+NiYGBm4HZJLEkMSy0qzszPY2AQjOBgYMpMYZDNzcxLTS5KTCuxKs/ILEmNLy5JBIqkxKfnJBYXMzOwJueX5pUwMDAwMgAAcEYjeEYAAAA\u003d"));

        Handler handler = new Handler();
        BlockLine onJoin = new Event(Events.PlayerJoin);
        PlayerTeleport playerTeleport = new PlayerTeleport(new Location(0,0,0,0,0),new Switch(true),new Switch(true),new Switch(true));
        playerTeleport.add(onJoin);
        BlockLine onJoin2 = new Event(Events.PlayerJoin);
        PlayerTeleport playerTeleport2 = new PlayerTeleport(new Location(0,0,0,0,0),new Switch(true),new Switch(true),new Switch(true));
        playerTeleport2.add(onJoin2);


        handler.add(onJoin);
        handler.add(onJoin2);
        System.out.println(handler.serialize());
    }
}