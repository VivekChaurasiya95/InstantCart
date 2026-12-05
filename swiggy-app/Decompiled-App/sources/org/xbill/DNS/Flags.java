package org.xbill.DNS;

/* JADX INFO: loaded from: classes8.dex */
public abstract class Flags {
    private static Mnemonic flags;

    static {
        Mnemonic mnemonic = new Mnemonic("DNS Header Flag", 3);
        flags = mnemonic;
        mnemonic.setMaximum(15);
        flags.setPrefix("FLAG");
        flags.setNumericAllowed(true);
        flags.add(0, "qr");
        flags.add(5, "aa");
        flags.add(6, "tc");
        flags.add(7, "rd");
        flags.add(8, "ra");
        flags.add(10, "ad");
        flags.add(11, "cd");
    }

    public static boolean isFlag(int i2) {
        flags.check(i2);
        return (i2 < 1 || i2 > 4) && i2 < 12;
    }

    public static String string(int i2) {
        return flags.getText(i2);
    }
}
