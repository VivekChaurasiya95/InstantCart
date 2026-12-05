package org.xbill.DNS;

/* JADX INFO: loaded from: classes8.dex */
public class CDNSKEYRecord extends DNSKEYRecord {
    private static final long serialVersionUID = 1307874430666933615L;

    @Override // org.xbill.DNS.DNSKEYRecord, org.xbill.DNS.Record
    public Record getObject() {
        return new CDNSKEYRecord();
    }
}
