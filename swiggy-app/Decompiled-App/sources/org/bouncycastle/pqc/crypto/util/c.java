package org.bouncycastle.pqc.crypto.util;

import androidx.camera.camera2.internal.l;
import com.facebook.appevents.h;
import java.util.HashMap;
import org.bouncycastle.asn1.k;
import org.bouncycastle.crypto.ExtendedDigest;
import org.bouncycastle.crypto.digests.SHA256Digest;
import org.bouncycastle.crypto.digests.SHA512Digest;
import org.bouncycastle.crypto.digests.SHAKEDigest;
import org.bouncycastle.pqc.asn1.e;
import org.bouncycastle.util.d;

/* JADX INFO: loaded from: classes8.dex */
public abstract class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final org.bouncycastle.asn1.x509.a f89906a;
    public static final org.bouncycastle.asn1.x509.a b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final org.bouncycastle.asn1.x509.a f89907c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final org.bouncycastle.asn1.x509.a f89908d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final org.bouncycastle.asn1.x509.a f89909e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final org.bouncycastle.asn1.x509.a f89910f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final org.bouncycastle.asn1.x509.a f89911g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final org.bouncycastle.asn1.x509.a f89912h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final HashMap f89913i;

    static {
        k kVar = e.f89813h;
        f89906a = new org.bouncycastle.asn1.x509.a(kVar);
        k kVar2 = e.f89814i;
        b = new org.bouncycastle.asn1.x509.a(kVar2);
        f89907c = new org.bouncycastle.asn1.x509.a(org.bouncycastle.asn1.nist.b.f89337h);
        f89908d = new org.bouncycastle.asn1.x509.a(org.bouncycastle.asn1.nist.b.f89335f);
        f89909e = new org.bouncycastle.asn1.x509.a(org.bouncycastle.asn1.nist.b.f89331a);
        f89910f = new org.bouncycastle.asn1.x509.a(org.bouncycastle.asn1.nist.b.f89332c);
        f89911g = new org.bouncycastle.asn1.x509.a(org.bouncycastle.asn1.nist.b.f89340k);
        f89912h = new org.bouncycastle.asn1.x509.a(org.bouncycastle.asn1.nist.b.f89341l);
        HashMap map = new HashMap();
        f89913i = map;
        map.put(kVar, d.valueOf(5));
        map.put(kVar2, d.valueOf(6));
    }

    public static ExtendedDigest a(k kVar) {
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
        h.g(kVar, "unrecognized digest OID: ");
        return null;
    }

    public static org.bouncycastle.asn1.x509.a b(int i2) {
        if (i2 == 5) {
            return f89906a;
        }
        if (i2 == 6) {
            return b;
        }
        com.google.gson.internal.c.t(l.i(i2, "unknown security category: "));
        return null;
    }

    public static org.bouncycastle.asn1.x509.a c(String str) {
        if (str.equals("SHA3-256")) {
            return f89907c;
        }
        if (str.equals("SHA-512/256")) {
            return f89908d;
        }
        com.google.gson.internal.c.t("unknown tree digest: ".concat(str));
        return null;
    }

    public static String d(org.bouncycastle.pqc.asn1.h hVar) {
        org.bouncycastle.asn1.x509.a aVar = hVar.b;
        k kVar = aVar.f89453a;
        k kVar2 = aVar.f89453a;
        if (kVar.k(f89907c.f89453a)) {
            return "SHA3-256";
        }
        if (kVar2.k(f89908d.f89453a)) {
            return "SHA-512/256";
        }
        h.g(kVar2, "unknown tree digest: ");
        return null;
    }

    public static org.bouncycastle.asn1.x509.a e(String str) {
        if (str.equals("SHA-256")) {
            return f89909e;
        }
        if (str.equals("SHA-512")) {
            return f89910f;
        }
        if (str.equals("SHAKE128")) {
            return f89911g;
        }
        if (str.equals("SHAKE256")) {
            return f89912h;
        }
        com.google.gson.internal.c.t("unknown tree digest: ".concat(str));
        return null;
    }
}
