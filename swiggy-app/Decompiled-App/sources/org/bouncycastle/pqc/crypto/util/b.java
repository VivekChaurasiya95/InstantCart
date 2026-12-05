package org.bouncycastle.pqc.crypto.util;

import in.swiggy.android.widget.multisizemxn.item.n;
import in.swiggy.android.widget.rxcards.viewmodels.rig.o;
import java.io.IOException;
import java.util.HashMap;
import kotlin.jvm.internal.u;
import org.bouncycastle.asn1.k;
import org.bouncycastle.asn1.l;
import org.bouncycastle.asn1.p;
import org.bouncycastle.asn1.x509.d;
import org.bouncycastle.crypto.params.AsymmetricKeyParameter;
import org.bouncycastle.pqc.asn1.e;
import org.bouncycastle.pqc.asn1.h;
import org.bouncycastle.pqc.asn1.j;
import org.bouncycastle.pqc.crypto.lms.i;
import org.bouncycastle.pqc.crypto.xmss.m;
import org.bouncycastle.pqc.crypto.xmss.q;
import org.bouncycastle.pqc.crypto.xmss.s;

/* JADX INFO: loaded from: classes8.dex */
public abstract class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final HashMap f89905a;

    static {
        HashMap map = new HashMap();
        f89905a = map;
        map.put(e.f89813h, new a(2));
        map.put(e.f89814i, new a(2));
        map.put(e.f89809d, new a(3));
        map.put(e.f89810e, new a(1));
        map.put(e.f89811f, new a(4));
        map.put(e.f89812g, new a(5));
        map.put(org.bouncycastle.asn1.isara.a.f89317a, new a(4));
        map.put(org.bouncycastle.asn1.isara.a.b, new a(5));
        map.put(org.bouncycastle.asn1.pkcs.b.p, new a(0));
    }

    public static AsymmetricKeyParameter a(d dVar) throws IOException {
        AsymmetricKeyParameter asymmetricKeyParameterA;
        int i2;
        org.bouncycastle.asn1.x509.a aVar = dVar.f89457a;
        a aVar2 = (a) f89905a.get(aVar.f89453a);
        org.bouncycastle.pqc.crypto.qtesla.b bVar = null;
        bVar = null;
        if (aVar2 == null) {
            kotlinx.io.a.r(aVar.f89453a, "algorithm identifier in public key not recognised: ");
            return null;
        }
        switch (aVar2.f89904a) {
            case 0:
                byte[] bArrP = l.p(dVar.i()).f89324a;
                if (u.n(bArrP, 0) != 1) {
                    if (bArrP.length == 64) {
                        bArrP = n.p(4, bArrP, bArrP.length);
                    }
                    asymmetricKeyParameterA = org.bouncycastle.pqc.crypto.lms.c.a(bArrP);
                } else {
                    asymmetricKeyParameterA = i.a(n.p(4, bArrP, bArrP.length));
                }
                break;
            case 1:
                return new org.bouncycastle.pqc.crypto.newhope.b(dVar.b.p());
            case 2:
                int iIntValue = ((Integer) c.f89913i.get(dVar.f89457a.f89453a)).intValue();
                byte[] bArrQ = dVar.b.q();
                org.bouncycastle.pqc.crypto.qtesla.b bVar2 = new org.bouncycastle.pqc.crypto.qtesla.b(false);
                int length = bArrQ.length;
                if (iIntValue != 5) {
                    if (iIntValue == 6) {
                        i2 = 38432;
                    } else {
                        com.google.gson.internal.c.t(androidx.camera.camera2.internal.l.i(iIntValue, "unknown security category: "));
                    }
                    return bVar;
                }
                i2 = 14880;
                if (length == i2) {
                    bVar2.f89897a = iIntValue;
                    bVar2.b = n.g(bArrQ);
                    bVar = bVar2;
                } else {
                    com.google.gson.internal.c.t("invalid key size for security category");
                }
                return bVar;
            case 3:
                return new org.bouncycastle.pqc.crypto.sphincs.b(c.d(h.h(dVar.f89457a.b)), dVar.b.p());
            case 4:
                org.bouncycastle.pqc.asn1.i iVarH = org.bouncycastle.pqc.asn1.i.h(dVar.f89457a.b);
                if (iVarH != null) {
                    k kVar = iVarH.f89829c.f89453a;
                    org.bouncycastle.asn1.n nVarI = dVar.i();
                    org.bouncycastle.pqc.asn1.n nVar = nVarI != null ? new org.bouncycastle.pqc.asn1.n(p.p(nVarI)) : null;
                    in.swiggy.klytics.transformer.c cVar = new in.swiggy.klytics.transformer.c(new q(c.a(kVar), iVarH.b));
                    cVar.f84682c = o.q(n.g(nVar.f89848a));
                    cVar.b = o.q(n.g(nVar.b));
                    return new s(cVar);
                }
                byte[] bArr = l.p(dVar.i()).f89324a;
                in.swiggy.klytics.transformer.c cVar2 = new in.swiggy.klytics.transformer.c((q) q.f89977h.get(org.bouncycastle.util.d.valueOf(u.n(bArr, 0))));
                cVar2.f84683d = o.q(bArr);
                asymmetricKeyParameterA = new s(cVar2);
                break;
            default:
                j jVarH = j.h(dVar.f89457a.b);
                if (jVarH != null) {
                    k kVar2 = jVarH.f89832d.f89453a;
                    org.bouncycastle.asn1.n nVarI2 = dVar.i();
                    org.bouncycastle.pqc.asn1.n nVar2 = nVarI2 != null ? new org.bouncycastle.pqc.asn1.n(p.p(nVarI2)) : null;
                    in.swiggy.klytics.transformer.c cVar3 = new in.swiggy.klytics.transformer.c(new m(jVarH.b, jVarH.f89831c, c.a(kVar2)));
                    cVar3.f84682c = o.q(n.g(nVar2.f89848a));
                    cVar3.b = o.q(n.g(nVar2.b));
                    return new org.bouncycastle.pqc.crypto.xmss.p(cVar3);
                }
                byte[] bArr2 = l.p(dVar.i()).f89324a;
                in.swiggy.klytics.transformer.c cVar4 = new in.swiggy.klytics.transformer.c((m) m.f89957e.get(org.bouncycastle.util.d.valueOf(u.n(bArr2, 0))));
                cVar4.f84683d = o.q(bArr2);
                asymmetricKeyParameterA = new org.bouncycastle.pqc.crypto.xmss.p(cVar4);
                break;
        }
        return asymmetricKeyParameterA;
    }
}
