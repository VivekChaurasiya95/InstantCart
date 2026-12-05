package com.nimbusds.jose.jwk;

import com.google.gson.internal.c;
import java.io.Serializable;
import java.security.spec.ECParameterSpec;

/* JADX INFO: loaded from: classes4.dex */
public final class Curve implements Serializable {
    public static final Curve b = new Curve("P-256");

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Curve f24996c = new Curve("secp256k1");

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final Curve f24997d = new Curve("P-256K");

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final Curve f24998e = new Curve("P-384");

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final Curve f24999f = new Curve("P-521");

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final Curve f25000g = new Curve("Ed25519");

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final Curve f25001h = new Curve("Ed448");

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final Curve f25002i = new Curve("X25519");

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final Curve f25003j = new Curve("X448");
    private static final long serialVersionUID = 1;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f25004a;

    public Curve(String str) {
        if (str != null) {
            this.f25004a = str;
        } else {
            c.t("The JOSE cryptographic curve name must not be null");
            throw null;
        }
    }

    public static Curve a(String str) {
        if (str == null || str.trim().isEmpty()) {
            c.t("The cryptographic curve string must not be null or empty");
            return null;
        }
        Curve curve = b;
        if (str.equals(curve.f25004a)) {
            return curve;
        }
        Curve curve2 = f24997d;
        if (str.equals(curve2.f25004a)) {
            return curve2;
        }
        Curve curve3 = f24996c;
        if (str.equals(curve3.f25004a)) {
            return curve3;
        }
        Curve curve4 = f24998e;
        if (str.equals(curve4.f25004a)) {
            return curve4;
        }
        Curve curve5 = f24999f;
        if (str.equals(curve5.f25004a)) {
            return curve5;
        }
        Curve curve6 = f25000g;
        if (str.equals(curve6.f25004a)) {
            return curve6;
        }
        Curve curve7 = f25001h;
        if (str.equals(curve7.f25004a)) {
            return curve7;
        }
        Curve curve8 = f25002i;
        if (str.equals(curve8.f25004a)) {
            return curve8;
        }
        Curve curve9 = f25003j;
        return str.equals(curve9.f25004a) ? curve9 : new Curve(str);
    }

    public final ECParameterSpec b() {
        ECParameterSpec eCParameterSpec = a.f25032a;
        if (b.equals(this)) {
            return a.f25032a;
        }
        if (f24996c.equals(this)) {
            return a.b;
        }
        if (f24998e.equals(this)) {
            return a.f25033c;
        }
        if (f24999f.equals(this)) {
            return a.f25034d;
        }
        return null;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof Curve) {
            return this.f25004a.equals(((Curve) obj).f25004a);
        }
        return false;
    }

    public final String toString() {
        return this.f25004a;
    }
}
