package org.xbill.DNS;

/* JADX INFO: loaded from: classes8.dex */
public class InvalidTypeException extends IllegalArgumentException {
    public InvalidTypeException(int i2) {
        StringBuffer stringBuffer = new StringBuffer("Invalid DNS type: ");
        stringBuffer.append(i2);
        super(stringBuffer.toString());
    }
}
