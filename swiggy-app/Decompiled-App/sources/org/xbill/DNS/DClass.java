package org.xbill.DNS;

import com.amazon.identity.auth.device.authorization.RegionUtil;

/* JADX INFO: loaded from: classes8.dex */
public abstract class DClass {
    private static Mnemonic classes;

    public static class DClassMnemonic extends Mnemonic {
        public DClassMnemonic() {
            super("DClass", 2);
            setPrefix("CLASS");
        }

        @Override // org.xbill.DNS.Mnemonic
        public void check(int i2) {
            DClass.check(i2);
        }
    }

    static {
        DClassMnemonic dClassMnemonic = new DClassMnemonic();
        classes = dClassMnemonic;
        dClassMnemonic.add(1, RegionUtil.SubRegionUtil.SUB_REGION_STRING_IN);
        classes.add(3, "CH");
        classes.addAlias(3, "CHAOS");
        classes.add(4, "HS");
        classes.addAlias(4, "HESIOD");
        classes.add(254, "NONE");
        classes.add(255, "ANY");
    }

    public static void check(int i2) {
        if (i2 < 0 || i2 > 65535) {
            throw new InvalidDClassException(i2);
        }
    }

    public static String string(int i2) {
        return classes.getText(i2);
    }
}
