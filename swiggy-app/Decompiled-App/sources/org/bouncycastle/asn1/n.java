package org.bouncycastle.asn1;

import java.io.ByteArrayOutputStream;
import java.io.IOException;

/* JADX INFO: loaded from: classes8.dex */
public abstract class n extends i {
    public static n l(byte[] bArr) throws IOException {
        g gVar = new g(bArr);
        try {
            n nVarQ = gVar.q();
            if (gVar.available() == 0) {
                return nVarQ;
            }
            throw new IOException("Extra data detected in stream");
        } catch (ClassCastException unused) {
            kotlinx.io.a.B("cannot recognise object in stream");
            return null;
        }
    }

    @Override // org.bouncycastle.asn1.i, org.bouncycastle.asn1.c
    public final n c() {
        return this;
    }

    @Override // org.bouncycastle.asn1.i
    public final void d(ByteArrayOutputStream byteArrayOutputStream) {
        i(new in.swiggy.dls.do_component_kit.offerwidget.v3.d(byteArrayOutputStream, 6), true);
    }

    @Override // org.bouncycastle.asn1.i
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof c) && h(((c) obj).c());
    }

    @Override // org.bouncycastle.asn1.i
    public final void f(ByteArrayOutputStream byteArrayOutputStream, String str) {
        in.swiggy.dls.do_component_kit.offerwidget.v3.d.d(byteArrayOutputStream, str).s(this, true);
    }

    public abstract boolean h(n nVar);

    @Override // org.bouncycastle.asn1.i
    public abstract int hashCode();

    public abstract void i(in.swiggy.dls.do_component_kit.offerwidget.v3.d dVar, boolean z);

    public abstract int j();

    public final boolean k(n nVar) {
        return this == nVar || h(nVar);
    }

    public abstract boolean m();

    public n n() {
        return this;
    }

    public n o() {
        return this;
    }
}
