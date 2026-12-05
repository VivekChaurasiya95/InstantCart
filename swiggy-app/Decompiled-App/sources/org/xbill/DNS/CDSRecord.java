package org.xbill.DNS;

/* JADX INFO: loaded from: classes8.dex */
public class CDSRecord extends DSRecord {
    private static final long serialVersionUID = -3156174257356976006L;

    @Override // org.xbill.DNS.DSRecord, org.xbill.DNS.Record
    public Record getObject() {
        return new CDSRecord();
    }
}
