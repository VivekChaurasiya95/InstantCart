package org.xbill.DNS;

/* JADX INFO: loaded from: classes8.dex */
public class SIGRecord extends SIGBase {
    private static final long serialVersionUID = 4963556060953589058L;

    @Override // org.xbill.DNS.Record
    public Record getObject() {
        return new SIGRecord();
    }
}
