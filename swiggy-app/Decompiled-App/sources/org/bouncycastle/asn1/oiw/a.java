package org.bouncycastle.asn1.oiw;

import java.util.Enumeration;
import org.bouncycastle.asn1.d;
import org.bouncycastle.asn1.h;
import org.bouncycastle.asn1.i;
import org.bouncycastle.asn1.n;
import org.bouncycastle.asn1.p;
import org.bouncycastle.asn1.s0;

/* JADX INFO: loaded from: classes8.dex */
public final class a extends i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public h f89348a;
    public h b;

    public static a h(Object obj) {
        if (obj instanceof a) {
            return (a) obj;
        }
        if (obj == null) {
            return null;
        }
        p pVarP = p.p(obj);
        a aVar = new a();
        Enumeration enumerationR = pVarP.r();
        aVar.f89348a = (h) enumerationR.nextElement();
        aVar.b = (h) enumerationR.nextElement();
        return aVar;
    }

    @Override // org.bouncycastle.asn1.i, org.bouncycastle.asn1.c
    public final n c() {
        d dVar = new d(2);
        dVar.a(this.f89348a);
        dVar.a(this.b);
        s0 s0Var = new s0(dVar);
        s0Var.b = -1;
        return s0Var;
    }
}
