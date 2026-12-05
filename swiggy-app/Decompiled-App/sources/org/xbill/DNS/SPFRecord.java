package org.xbill.DNS;

/* JADX INFO: loaded from: classes8.dex */
public class SPFRecord extends TXTBase {
    private static final long serialVersionUID = -2100754352801658722L;

    @Override // org.xbill.DNS.Record
    public Record getObject() {
        return new SPFRecord();
    }
}
