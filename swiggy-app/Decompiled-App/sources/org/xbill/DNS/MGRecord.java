package org.xbill.DNS;

/* JADX INFO: loaded from: classes8.dex */
public class MGRecord extends SingleNameBase {
    private static final long serialVersionUID = -3980055550863644582L;

    @Override // org.xbill.DNS.Record
    public Record getObject() {
        return new MGRecord();
    }
}
