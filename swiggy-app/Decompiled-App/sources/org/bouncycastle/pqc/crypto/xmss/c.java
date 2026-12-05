package org.bouncycastle.pqc.crypto.xmss;

import defpackage.w;
import java.util.HashMap;
import org.bouncycastle.crypto.ExtendedDigest;
import org.bouncycastle.crypto.digests.SHA256Digest;
import org.bouncycastle.crypto.digests.SHA512Digest;
import org.bouncycastle.crypto.digests.SHAKEDigest;

/* JADX INFO: loaded from: classes8.dex */
public abstract class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final HashMap f89935a;
    public static final HashMap b;

    static {
        HashMap map = new HashMap();
        f89935a = map;
        HashMap map2 = new HashMap();
        b = map2;
        org.bouncycastle.asn1.k kVar = org.bouncycastle.asn1.nist.b.f89331a;
        map.put("SHA-256", kVar);
        org.bouncycastle.asn1.k kVar2 = org.bouncycastle.asn1.nist.b.f89332c;
        map.put("SHA-512", kVar2);
        org.bouncycastle.asn1.k kVar3 = org.bouncycastle.asn1.nist.b.f89340k;
        map.put("SHAKE128", kVar3);
        org.bouncycastle.asn1.k kVar4 = org.bouncycastle.asn1.nist.b.f89341l;
        map.put("SHAKE256", kVar4);
        map2.put(kVar, "SHA-256");
        map2.put(kVar2, "SHA-512");
        map2.put(kVar3, "SHAKE128");
        map2.put(kVar4, "SHAKE256");
    }

    public static ExtendedDigest a(org.bouncycastle.asn1.k kVar) {
        if (kVar.k(org.bouncycastle.asn1.nist.b.f89331a)) {
            return new SHA256Digest();
        }
        if (kVar.k(org.bouncycastle.asn1.nist.b.f89332c)) {
            return new SHA512Digest();
        }
        if (kVar.k(org.bouncycastle.asn1.nist.b.f89340k)) {
            return new SHAKEDigest(128);
        }
        if (kVar.k(org.bouncycastle.asn1.nist.b.f89341l)) {
            return new SHAKEDigest(256);
        }
        com.facebook.appevents.h.g(kVar, "unrecognized digest OID: ");
        return null;
    }

    public static org.bouncycastle.asn1.k b(String str) {
        org.bouncycastle.asn1.k kVar = (org.bouncycastle.asn1.k) f89935a.get(str);
        if (kVar != null) {
            return kVar;
        }
        com.google.gson.internal.c.t(w.k("unrecognized digest name: ", str));
        return null;
    }
}
