package org.bouncycastle.asn1;

import java.io.ByteArrayOutputStream;

/* JADX INFO: loaded from: classes8.dex */
public abstract class i implements c, org.bouncycastle.util.c {
    @Override // org.bouncycastle.asn1.c
    public abstract n c();

    public void d(ByteArrayOutputStream byteArrayOutputStream) {
        new in.swiggy.dls.do_component_kit.offerwidget.v3.d(byteArrayOutputStream, 6).r(this);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof c) {
            return c().k(((c) obj).c());
        }
        return false;
    }

    public void f(ByteArrayOutputStream byteArrayOutputStream, String str) {
        in.swiggy.dls.do_component_kit.offerwidget.v3.d.d(byteArrayOutputStream, str).r(this);
    }

    public final byte[] g(String str) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        f(byteArrayOutputStream, str);
        return byteArrayOutputStream.toByteArray();
    }

    @Override // org.bouncycastle.util.c
    public final byte[] getEncoded() {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        d(byteArrayOutputStream);
        return byteArrayOutputStream.toByteArray();
    }

    public int hashCode() {
        return c().hashCode();
    }
}
