package org.xbill.DNS;

/* JADX INFO: loaded from: classes8.dex */
public class InvalidDClassException extends IllegalArgumentException {
    public InvalidDClassException(int i2) {
        StringBuffer stringBuffer = new StringBuffer("Invalid DNS class: ");
        stringBuffer.append(i2);
        super(stringBuffer.toString());
    }
}
