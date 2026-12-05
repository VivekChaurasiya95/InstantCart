package org.xbill.DNS;

/* JADX INFO: loaded from: classes8.dex */
public class RelativeNameException extends IllegalArgumentException {
    public RelativeNameException(Name name) {
        StringBuffer stringBuffer = new StringBuffer("'");
        stringBuffer.append(name);
        stringBuffer.append("' is not an absolute name");
        super(stringBuffer.toString());
    }
}
