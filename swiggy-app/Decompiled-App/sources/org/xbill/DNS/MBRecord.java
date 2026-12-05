package org.xbill.DNS;

/* JADX INFO: loaded from: classes8.dex */
public class MBRecord extends SingleNameBase {
    private static final long serialVersionUID = 532349543479150419L;

    @Override // org.xbill.DNS.Record
    public Name getAdditionalName() {
        return getSingleName();
    }

    @Override // org.xbill.DNS.Record
    public Record getObject() {
        return new MBRecord();
    }
}
