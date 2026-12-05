package org.bouncycastle.asn1;

import java.io.IOException;

/* JADX INFO: loaded from: classes8.dex */
public final class a0 implements c, e1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f89259a;
    public androidx.compose.foundation.lazy.staggeredgrid.j b;

    public /* synthetic */ a0(int i2) {
        this.f89259a = i2;
    }

    @Override // org.bouncycastle.asn1.e1
    public final n b() {
        switch (this.f89259a) {
            case 0:
                return new z(this.b.G());
            default:
                c1 c1Var = new c1(this.b.G());
                c1Var.b = -1;
                return c1Var;
        }
    }

    @Override // org.bouncycastle.asn1.c
    public final n c() {
        switch (this.f89259a) {
            case 0:
                try {
                    return b();
                } catch (IOException e2) {
                    defpackage.e.f(e2.getMessage());
                    return null;
                }
            default:
                try {
                    return b();
                } catch (IOException e3) {
                    defpackage.e.f(e3.getMessage());
                    return null;
                }
        }
    }
}
