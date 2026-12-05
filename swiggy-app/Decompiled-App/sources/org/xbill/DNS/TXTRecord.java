package org.xbill.DNS;

/* JADX INFO: loaded from: classes8.dex */
public class TXTRecord extends TXTBase {
    private static final long serialVersionUID = -5780785764284221342L;

    @Override // org.xbill.DNS.Record
    public Record getObject() {
        return new TXTRecord();
    }
}
