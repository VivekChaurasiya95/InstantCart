package org.jose4j.jws;

import in.swiggy.android.nux.databinding.a0;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.security.Key;
import org.jose4j.lang.IntegrityException;
import org.jose4j.lang.InvalidAlgorithmException;
import org.jose4j.lang.JoseException;

/* JADX INFO: loaded from: classes8.dex */
public final class g extends org.jose4j.jwx.c {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public byte[] f90243k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final String f90244l = "UTF-8";

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public String f90245m;
    public Boolean n;

    public g() {
        if (Boolean.getBoolean("org.jose4j.jws.default-allow-none")) {
            return;
        }
        this.f90255g = org.jose4j.jwa.d.f90183d;
    }

    @Override // org.jose4j.jwx.c
    public final boolean e(String str) {
        return "b64".equals(str);
    }

    @Override // org.jose4j.jwx.c
    public final void f() {
        this.n = null;
    }

    @Override // org.jose4j.jwx.c
    public final void g(String[] strArr) {
        if (strArr.length != 3) {
            throw new JoseException("A JWS Compact Serialization must have exactly 3 parts separated by period ('.') characters");
        }
        h(strArr[0]);
        Object obj = this.b.b.get("b64");
        a0 a0Var = this.f90250a;
        if (obj == null || !(obj instanceof Boolean) || ((Boolean) obj).booleanValue()) {
            String str = strArr[1];
            this.f90245m = str;
            this.f90243k = ((org.jose4j.base64url.internal.apache.commons.codec.binary.a) a0Var.b).b(str);
        } else {
            this.f90243k = org.jose4j.lang.a.d(strArr[1], this.f90244l);
            this.f90245m = null;
        }
        this.f90251c = ((org.jose4j.base64url.internal.apache.commons.codec.binary.a) a0Var.b).b(strArr[2]);
    }

    public final String j() {
        if (!Boolean.getBoolean("org.jose4j.jws.getPayload-skip-verify") && !k()) {
            throw new IntegrityException("JWS signature is invalid.");
        }
        return org.jose4j.lang.a.e(this.f90244l, this.f90243k);
    }

    public final boolean k() {
        byte[] bArrD;
        org.jose4j.jwx.b bVar = this.b;
        String strB = bVar.b("alg");
        if (strB == null) {
            throw new InvalidAlgorithmException("Signature algorithm header (alg) not set.");
        }
        this.f90255g.a(strB);
        h hVar = (h) org.jose4j.jwa.f.f90188e.f90189a.o(strB);
        Key key = this.f90252d;
        if (this.f90253e) {
            hVar.c(key);
        }
        if (this.n == null) {
            a();
            byte[] bArr = this.f90251c;
            Object obj = bVar.b.get("b64");
            if (obj == null || !(obj instanceof Boolean) || ((Boolean) obj).booleanValue()) {
                String strD = d();
                String strD2 = this.f90245m;
                if (strD2 == null) {
                    strD2 = ((org.jose4j.base64url.internal.apache.commons.codec.binary.a) this.f90250a.b).d(this.f90243k);
                }
                bArrD = org.jose4j.lang.a.d(org.jose4j.jwx.a.d(strD, strD2), "US-ASCII");
            } else {
                try {
                    ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                    byteArrayOutputStream.write(org.jose4j.lang.a.d(d(), "US-ASCII"));
                    byteArrayOutputStream.write(46);
                    byteArrayOutputStream.write(this.f90243k);
                    bArrD = byteArrayOutputStream.toByteArray();
                } catch (IOException e2) {
                    throw new JoseException("This should never happen from a ByteArrayOutputStream", e2);
                }
            }
            this.n = Boolean.valueOf(hVar.i(bArr, key, bArrD, this.f90257i));
        }
        return this.n.booleanValue();
    }
}
