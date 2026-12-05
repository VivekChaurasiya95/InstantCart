package org.bouncycastle.asn1.sec;

import org.bouncycastle.asn1.i;
import org.bouncycastle.asn1.n;
import org.bouncycastle.asn1.p;

/* JADX INFO: loaded from: classes8.dex */
public final class a extends i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public p f89395a;

    public static a h(n nVar) {
        if (nVar == null) {
            return null;
        }
        p pVarP = p.p(nVar);
        a aVar = new a();
        aVar.f89395a = pVarP;
        return aVar;
    }

    @Override // org.bouncycastle.asn1.i, org.bouncycastle.asn1.c
    public final n c() {
        return this.f89395a;
    }
}
