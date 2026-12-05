package org.bouncycastle.asn1;

import java.io.IOException;

/* JADX INFO: loaded from: classes8.dex */
public final class e0 implements c, e1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f89291a;
    public final int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final androidx.compose.foundation.lazy.staggeredgrid.j f89292c;

    public e0(boolean z, int i2, androidx.compose.foundation.lazy.staggeredgrid.j jVar) {
        this.f89291a = z;
        this.b = i2;
        this.f89292c = jVar;
    }

    @Override // org.bouncycastle.asn1.e1
    public final n b() {
        boolean z = this.f89291a;
        return this.f89292c.F(this.b, z);
    }

    @Override // org.bouncycastle.asn1.c
    public final n c() {
        try {
            return b();
        } catch (IOException e2) {
            throw new ASN1ParsingException(e2.getMessage());
        }
    }
}
