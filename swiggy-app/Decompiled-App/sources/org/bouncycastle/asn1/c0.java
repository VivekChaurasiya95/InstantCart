package org.bouncycastle.asn1;

import java.io.IOException;

/* JADX INFO: loaded from: classes8.dex */
public final class c0 implements c, e1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f89272a;
    public androidx.compose.foundation.lazy.staggeredgrid.j b;

    public c0(androidx.compose.foundation.lazy.staggeredgrid.j jVar) {
        this.f89272a = 1;
        this.b = jVar;
    }

    @Override // org.bouncycastle.asn1.e1
    public final n b() throws ASN1Exception {
        switch (this.f89272a) {
            case 0:
                return new b0(this.b.G());
            case 1:
                try {
                    return new i0(this.b.G());
                } catch (IllegalArgumentException e2) {
                    throw new ASN1Exception(e2.getMessage(), e2);
                }
            default:
                t0 t0Var = new t0(this.b.G());
                t0Var.f89415d = -1;
                return t0Var;
        }
    }

    @Override // org.bouncycastle.asn1.c
    public final n c() {
        switch (this.f89272a) {
            case 0:
                try {
                    return b();
                } catch (IOException e2) {
                    throw new ASN1ParsingException(e2.getMessage(), e2);
                }
            case 1:
                try {
                    return b();
                } catch (IOException e3) {
                    throw new ASN1ParsingException("unable to get DER object", e3);
                } catch (IllegalArgumentException e4) {
                    throw new ASN1ParsingException("unable to get DER object", e4);
                }
            default:
                try {
                    return b();
                } catch (IOException e5) {
                    throw new ASN1ParsingException(e5.getMessage(), e5);
                }
        }
    }

    public /* synthetic */ c0(int i2) {
        this.f89272a = i2;
    }
}
