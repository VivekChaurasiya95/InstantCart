package org.bouncycastle.asn1;

import java.io.IOException;

/* JADX INFO: loaded from: classes8.dex */
public abstract class r extends n implements e1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f89384a;
    public final boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final c f89385c;

    public r(boolean z, int i2, c cVar) {
        if (cVar == null) {
            com.google.gson.internal.c.s("'obj' cannot be null");
            throw null;
        }
        this.f89384a = i2;
        this.b = z || (cVar instanceof org.bouncycastle.asn1.x9.f);
        this.f89385c = cVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static r p(c cVar) {
        String strE;
        if (cVar == 0 || (cVar instanceof r)) {
            return (r) cVar;
        }
        if (cVar instanceof byte[]) {
            try {
                return p(n.l((byte[]) cVar));
            } catch (IOException e2) {
                strE = com.google.android.gms.internal.ads.a.e(e2, new StringBuilder("failed to construct tagged object from byte[]: "));
            }
        } else {
            strE = "unknown object in getInstance: ".concat(cVar.getClass().getName());
        }
        com.google.gson.internal.c.t(strE);
        return null;
    }

    @Override // org.bouncycastle.asn1.e1
    public final n b() {
        return this;
    }

    @Override // org.bouncycastle.asn1.n
    public final boolean h(n nVar) {
        if (!(nVar instanceof r)) {
            return false;
        }
        r rVar = (r) nVar;
        if (this.f89384a != rVar.f89384a || this.b != rVar.b) {
            return false;
        }
        n nVarC = this.f89385c.c();
        n nVarC2 = rVar.f89385c.c();
        return nVarC == nVarC2 || nVarC.h(nVarC2);
    }

    @Override // org.bouncycastle.asn1.n, org.bouncycastle.asn1.i
    public final int hashCode() {
        return this.f89385c.c().hashCode() ^ ((this.b ? 15 : 240) ^ this.f89384a);
    }

    @Override // org.bouncycastle.asn1.n
    public n n() {
        return new v0(this.b, this.f89384a, this.f89385c, 0);
    }

    @Override // org.bouncycastle.asn1.n
    public n o() {
        return new v0(this.b, this.f89384a, this.f89385c, 1);
    }

    public final String toString() {
        return "[" + this.f89384a + "]" + this.f89385c;
    }
}
