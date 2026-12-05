package org.bouncycastle.asn1;

import java.io.IOException;

/* JADX INFO: loaded from: classes8.dex */
public final class b extends n {
    public static final b b = new b((byte) 0);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final b f89263c = new b((byte) -1);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final byte f89264a;

    public b(byte b2) {
        this.f89264a = b2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static b p(n nVar) {
        String strConcat;
        if (nVar == 0 || (nVar instanceof b)) {
            return (b) nVar;
        }
        if (nVar instanceof byte[]) {
            try {
                return (b) n.l((byte[]) nVar);
            } catch (IOException e2) {
                strConcat = com.google.android.gms.internal.ads.a.e(e2, new StringBuilder("failed to construct boolean from byte[]: "));
            }
        } else {
            strConcat = "illegal object in getInstance: ".concat(nVar.getClass().getName());
        }
        com.google.gson.internal.c.t(strConcat);
        return null;
    }

    @Override // org.bouncycastle.asn1.n
    public final boolean h(n nVar) {
        if (nVar instanceof b) {
            if ((this.f89264a != 0) == (((b) nVar).f89264a != 0)) {
                return true;
            }
        }
        return false;
    }

    @Override // org.bouncycastle.asn1.n, org.bouncycastle.asn1.i
    public final int hashCode() {
        return this.f89264a != 0 ? 1 : 0;
    }

    @Override // org.bouncycastle.asn1.n
    public final void i(in.swiggy.dls.do_component_kit.offerwidget.v3.d dVar, boolean z) throws IOException {
        if (z) {
            dVar.l(1);
        }
        dVar.q(1);
        dVar.l(this.f89264a);
    }

    @Override // org.bouncycastle.asn1.n
    public final int j() {
        return 3;
    }

    @Override // org.bouncycastle.asn1.n
    public final boolean m() {
        return false;
    }

    @Override // org.bouncycastle.asn1.n
    public final n n() {
        return this.f89264a != 0 ? f89263c : b;
    }

    public final String toString() {
        return this.f89264a != 0 ? "TRUE" : "FALSE";
    }
}
