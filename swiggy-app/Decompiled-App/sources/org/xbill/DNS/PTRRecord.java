package org.xbill.DNS;

/* JADX INFO: loaded from: classes8.dex */
public class PTRRecord extends SingleCompressedNameBase {
    private static final long serialVersionUID = -8321636610425434192L;

    @Override // org.xbill.DNS.Record
    public Record getObject() {
        return new PTRRecord();
    }
}
