package org.bouncycastle.asn1;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.util.Enumeration;

/* JADX INFO: loaded from: classes8.dex */
public final class g1 implements Enumeration {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final g f89306a;
    public n b = a();

    public g1(byte[] bArr) {
        this.f89306a = new g(new ByteArrayInputStream(bArr), bArr.length, true);
    }

    public final n a() {
        try {
            return this.f89306a.q();
        } catch (IOException e2) {
            throw new ASN1ParsingException("malformed DER construction: " + e2, e2);
        }
    }

    @Override // java.util.Enumeration
    public final boolean hasMoreElements() {
        return this.b != null;
    }

    @Override // java.util.Enumeration
    public final Object nextElement() {
        n nVar = this.b;
        if (nVar != null) {
            this.b = a();
            return nVar;
        }
        retrofit2.b.a();
        return null;
    }
}
