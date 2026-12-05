package org.xbill.DNS;

/* JADX INFO: loaded from: classes8.dex */
public class MRRecord extends SingleNameBase {
    private static final long serialVersionUID = -5617939094209927533L;

    @Override // org.xbill.DNS.Record
    public Record getObject() {
        return new MRRecord();
    }
}
