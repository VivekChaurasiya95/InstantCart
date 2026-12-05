package org.xbill.DNS;

/* JADX INFO: loaded from: classes8.dex */
public class RTRecord extends U16NameBase {
    private static final long serialVersionUID = -3206215651648278098L;

    @Override // org.xbill.DNS.Record
    public Record getObject() {
        return new RTRecord();
    }
}
