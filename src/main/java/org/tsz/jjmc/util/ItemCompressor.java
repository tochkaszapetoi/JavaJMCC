package org.tsz.jjmc.util;

import java.io.*;
import java.util.Base64;
import java.util.HashMap;
import java.util.Map;
import java.util.zip.GZIPInputStream;
import java.util.zip.GZIPOutputStream;

public class ItemCompressor {
    private ItemCompressor() {

    }
    public static Map<String,Object> decompress(String src) {
        try {
            byte[] compressed = Base64.getDecoder().decode(src);
            byte[] nbtBytes = gunzip(compressed);

            DataInputStream in = new DataInputStream(new ByteArrayInputStream(nbtBytes));

            in.readByte();
            in.readUTF();

            Map<String,Object> data = new HashMap<>();

            while (true) {
                byte type = in.readByte();
                if (type == 0) break;

                String name = in.readUTF();
                Object value = readTag(type, in);
                data.put(name,value);
            }
            return data;
        } catch (IOException|IllegalArgumentException e) {
            System.out.println(src);
            throw new RuntimeException(e);
        }
    }
    public static String compress(Map<String, Object> data) {
        try {

            ByteArrayOutputStream nbtOut = new ByteArrayOutputStream();
            DataOutputStream out = new DataOutputStream(nbtOut);

            out.writeByte(10);
            out.writeUTF("");

            writeCompound(data, out);

            out.writeByte(0);
            out.close();

            ByteArrayOutputStream gzOut = new ByteArrayOutputStream();
            GZIPOutputStream gzip = new GZIPOutputStream(gzOut);
            gzip.write(nbtOut.toByteArray());
            gzip.close();

            return Base64.getEncoder().encodeToString(gzOut.toByteArray());

        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    @SuppressWarnings("unchecked")
    private static void writeCompound(Map<String, Object> map, DataOutputStream out) throws IOException {
        for (Map.Entry<String, Object> entry : map.entrySet()) {
            String name = entry.getKey();
            Object value = entry.getValue();

            if (value instanceof Byte b) {
                out.writeByte(1);//byte
                out.writeUTF(name);
                out.writeByte(b);
            } else if (value instanceof Integer i) {
                out.writeByte(3);//int
                out.writeUTF(name);
                out.writeInt(i);
            } else if (value instanceof String s) {
                out.writeByte(8);//string
                out.writeUTF(name);
                out.writeUTF(s);
            } else if (value instanceof Map<?, ?> m) {
                out.writeByte(10);//compound
                out.writeUTF(name);
                writeCompound((Map<String, Object>) m, out);
                out.writeByte(0); // EOF
            } else {
                throw new IllegalArgumentException("Unsupported: " + value.getClass());
            }
        }
    }

    private static byte[] gunzip(byte[] data) throws IOException {
        GZIPInputStream gis = new GZIPInputStream(new ByteArrayInputStream(data));
        ByteArrayOutputStream out = new ByteArrayOutputStream();
        byte[] buffer = new byte[1024];
        int len;
        while ((len = gis.read(buffer)) != -1) {
            out.write(buffer, 0, len);
        }
        return out.toByteArray();
    }
    static Object readTag(byte type, DataInputStream in) throws IOException {
        return switch (type) {
            case 1 -> in.readByte(); // byte
            case 3 -> in.readInt(); // int
            case 8 -> in.readUTF(); // string
            default -> "<unsupported>";
        };
    }
}
