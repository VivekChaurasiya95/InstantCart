package org.xbill.DNS;

/* JADX INFO: loaded from: classes8.dex */
public class InvalidTTLException extends IllegalArgumentException {
    public InvalidTTLException(long j2) {
        StringBuffer stringBuffer = new StringBuffer("Invalid DNS TTL: ");
        stringBuffer.append(j2);
        super(stringBuffer.toString());
    }
}
