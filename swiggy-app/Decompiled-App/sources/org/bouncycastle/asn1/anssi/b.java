package org.bouncycastle.asn1.anssi;

import java.util.Hashtable;
import org.bouncycastle.asn1.k;
import org.bouncycastle.util.h;

/* JADX INFO: loaded from: classes8.dex */
public abstract class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Hashtable f89261a;

    static {
        a aVar = new a(0);
        Hashtable hashtable = new Hashtable();
        Hashtable hashtable2 = new Hashtable();
        f89261a = hashtable2;
        Hashtable hashtable3 = new Hashtable();
        k kVar = c.f89262a;
        hashtable.put(h.c("FRP256v1"), kVar);
        hashtable3.put(kVar, "FRP256v1");
        hashtable2.put(kVar, aVar);
    }
}
