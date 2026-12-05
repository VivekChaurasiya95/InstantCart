package org.xbill.DNS;

/* JADX INFO: loaded from: classes8.dex */
public class RRSIGRecord extends SIGBase {
    private static final long serialVersionUID = -2609150673537226317L;

    @Override // org.xbill.DNS.Record
    public Record getObject() {
        return new RRSIGRecord();
    }
}
