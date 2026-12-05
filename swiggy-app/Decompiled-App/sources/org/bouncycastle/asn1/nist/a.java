package org.bouncycastle.asn1.nist;

import java.util.Hashtable;
import org.bouncycastle.asn1.k;
import org.bouncycastle.asn1.sec.c;
import org.bouncycastle.asn1.sec.d;
import org.bouncycastle.asn1.x9.h;

/* JADX INFO: loaded from: classes8.dex */
public abstract class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Hashtable f89330a = new Hashtable();
    public static final Hashtable b = new Hashtable();

    static {
        a("B-571", d.E);
        a("B-409", d.C);
        a("B-283", d.f89410m);
        a("B-233", d.s);
        a("B-163", d.f89408k);
        a("K-571", d.D);
        a("K-409", d.B);
        a("K-283", d.f89409l);
        a("K-233", d.r);
        a("K-163", d.f89399a);
        a("P-521", d.A);
        a("P-384", d.z);
        a("P-256", d.G);
        a("P-224", d.y);
        a("P-192", d.F);
    }

    public static void a(String str, k kVar) {
        f89330a.put(str, kVar);
        b.put(kVar, str);
    }

    public static h b(String str) {
        k kVar = (k) f89330a.get(org.bouncycastle.util.h.f(str));
        if (kVar != null) {
            return c.e(kVar);
        }
        return null;
    }
}
