package org.xbill.DNS;

/* JADX INFO: loaded from: classes8.dex */
public class AFSDBRecord extends U16NameBase {
    private static final long serialVersionUID = 3034379930729102437L;

    @Override // org.xbill.DNS.Record
    public Record getObject() {
        return new AFSDBRecord();
    }
}
