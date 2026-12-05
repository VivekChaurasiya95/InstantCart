package org.xbill.DNS;

import java.util.HashMap;
import org.jose4j.jwe.h;

/* JADX INFO: loaded from: classes8.dex */
class Mnemonic {
    private static Integer[] cachedInts = new Integer[64];
    private String description;
    private boolean numericok;
    private String prefix;
    private int wordcase;
    private HashMap strings = new HashMap();
    private HashMap values = new HashMap();
    private int max = Integer.MAX_VALUE;

    static {
        int i2 = 0;
        while (true) {
            Integer[] numArr = cachedInts;
            if (i2 >= numArr.length) {
                return;
            }
            numArr[i2] = new Integer(i2);
            i2++;
        }
    }

    public Mnemonic(String str, int i2) {
        this.description = str;
        this.wordcase = i2;
    }

    private String sanitize(String str) {
        int i2 = this.wordcase;
        if (i2 == 2) {
            return str.toUpperCase();
        }
        return i2 == 3 ? str.toLowerCase() : str;
    }

    public static Integer toInteger(int i2) {
        if (i2 >= 0) {
            Integer[] numArr = cachedInts;
            if (i2 < numArr.length) {
                return numArr[i2];
            }
        }
        return new Integer(i2);
    }

    public void add(int i2, String str) {
        check(i2);
        Integer integer = toInteger(i2);
        String strSanitize = sanitize(str);
        this.strings.put(strSanitize, integer);
        this.values.put(integer, strSanitize);
    }

    public void addAlias(int i2, String str) {
        check(i2);
        Integer integer = toInteger(i2);
        this.strings.put(sanitize(str), integer);
    }

    public void addAll(Mnemonic mnemonic) {
        if (this.wordcase == mnemonic.wordcase) {
            this.strings.putAll(mnemonic.strings);
            this.values.putAll(mnemonic.values);
        } else {
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append(mnemonic.description);
            stringBuffer.append(": wordcases do not match");
            h.k(stringBuffer);
        }
    }

    public void check(int i2) {
        if (i2 < 0 || i2 > this.max) {
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append(this.description);
            stringBuffer.append(" ");
            stringBuffer.append(i2);
            stringBuffer.append("is out of range");
            h.k(stringBuffer);
        }
    }

    public String getText(int i2) {
        check(i2);
        String str = (String) this.values.get(toInteger(i2));
        if (str != null) {
            return str;
        }
        String string = Integer.toString(i2);
        if (this.prefix == null) {
            return string;
        }
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.prefix);
        stringBuffer.append(string);
        return stringBuffer.toString();
    }

    public void setMaximum(int i2) {
        this.max = i2;
    }

    public void setNumericAllowed(boolean z) {
        this.numericok = z;
    }

    public void setPrefix(String str) {
        this.prefix = sanitize(str);
    }
}
