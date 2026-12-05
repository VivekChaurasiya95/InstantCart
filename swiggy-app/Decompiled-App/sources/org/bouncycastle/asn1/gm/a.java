package org.bouncycastle.asn1.gm;

import java.math.BigInteger;
import java.util.Hashtable;
import org.bouncycastle.asn1.k;
import org.bouncycastle.util.h;

/* JADX INFO: loaded from: classes8.dex */
public abstract class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Hashtable f89307a;

    static {
        org.bouncycastle.asn1.anssi.a aVar = new org.bouncycastle.asn1.anssi.a(1);
        org.bouncycastle.asn1.anssi.a aVar2 = new org.bouncycastle.asn1.anssi.a(2);
        Hashtable hashtable = new Hashtable();
        Hashtable hashtable2 = new Hashtable();
        f89307a = hashtable2;
        Hashtable hashtable3 = new Hashtable();
        k kVar = b.b;
        hashtable.put(h.c("wapip192v1"), kVar);
        hashtable3.put(kVar, "wapip192v1");
        hashtable2.put(kVar, aVar2);
        k kVar2 = b.f89308a;
        hashtable.put(h.c("sm2p256v1"), kVar2);
        hashtable3.put(kVar2, "sm2p256v1");
        hashtable2.put(kVar2, aVar);
    }

    public static BigInteger a(String str) {
        return new BigInteger(1, org.bouncycastle.util.encoders.a.c(str));
    }
}
