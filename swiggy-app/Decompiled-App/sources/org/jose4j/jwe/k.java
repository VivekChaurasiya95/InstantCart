package org.jose4j.jwe;

import in.swiggy.android.nux.databinding.a0;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.security.Key;
import java.util.zip.Deflater;
import java.util.zip.DeflaterOutputStream;
import java.util.zip.Inflater;
import java.util.zip.InflaterInputStream;
import org.jose4j.jwa.AlgorithmConstraints$ConstraintType;
import org.jose4j.lang.InvalidAlgorithmException;
import org.jose4j.lang.InvalidKeyException;
import org.jose4j.lang.JoseException;
import org.jose4j.lang.UncheckedJoseException;

/* JADX INFO: loaded from: classes8.dex */
public final class k extends org.jose4j.jwx.c {
    public static final org.jose4j.jwa.d s = new org.jose4j.jwa.d(AlgorithmConstraints$ConstraintType.BLOCK, "RSA1_5", "PBES2-HS256+A128KW", "PBES2-HS384+A192KW", "PBES2-HS512+A256KW");

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public byte[] f90209m;
    public byte[] n;
    public byte[] o;
    public byte[] p;
    public byte[] q;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final a0 f90207k = new a0((byte) 0, 23);

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final String f90208l = "UTF-8";
    public org.jose4j.jwa.d r = org.jose4j.jwa.d.f90182c;

    public k() {
        this.f90255g = s;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void j(f fVar, com.airbnb.lottie.parser.l lVar, byte[] bArr) throws InvalidKeyException {
        int i2 = lVar.b;
        if (bArr.length == i2) {
            return;
        }
        throw new InvalidKeyException(org.jose4j.lang.a.a(bArr.length) + " bit content encryption key is not the correct size for the " + ((org.jose4j.jwa.g) fVar).b + " content encryption algorithm (" + org.jose4j.lang.a.a(i2) + ").");
    }

    @Override // org.jose4j.jwx.c
    public final void g(String[] strArr) throws JoseException {
        if (strArr.length != 5) {
            throw new JoseException("A JWE Compact Serialization must have exactly 5 parts separated by period ('.') characters");
        }
        h(strArr[0]);
        String str = strArr[1];
        a0 a0Var = this.f90207k;
        org.jose4j.base64url.internal.apache.commons.codec.binary.a aVar = (org.jose4j.base64url.internal.apache.commons.codec.binary.a) a0Var.b;
        org.jose4j.base64url.internal.apache.commons.codec.binary.a aVar2 = (org.jose4j.base64url.internal.apache.commons.codec.binary.a) a0Var.b;
        this.n = aVar.b(str);
        this.o = aVar2.b(strArr[2]);
        String str2 = strArr[3];
        org.jose4j.jwx.c.b(str2, "Encoded JWE Ciphertext");
        this.p = aVar2.b(str2);
        String str3 = strArr[4];
        org.jose4j.jwx.c.b(str3, "Encoded JWE Authentication Tag");
        this.f90251c = aVar2.b(str3);
    }

    public final String k() throws InvalidKeyException, InvalidAlgorithmException {
        l lVarM = m();
        f fVarL = l();
        com.airbnb.lottie.parser.l lVarD = fVarL.d();
        Key key = this.f90252d;
        if (this.f90253e) {
            lVarM.a(key, fVarL);
        }
        in.swiggy.android.widget.horizontal.menu.item.v2.compose.factory.a aVarJ = lVarM.j(key, lVarD, this.b, this.q, this.f90257i);
        byte[] bArr = (byte[]) aVarJ.f73254a;
        byte[] bArr2 = (byte[]) aVarJ.b;
        this.q = bArr;
        this.n = bArr2;
        byte[] bArrD = org.jose4j.lang.a.d(d(), "US-ASCII");
        byte[] byteArray = this.f90209m;
        if (byteArray == null) {
            com.google.gson.internal.c.s("The plaintext payload for the JWE has not been set.");
            return null;
        }
        String strB = this.b.b("zip");
        if (strB != null) {
            Deflater deflater = new Deflater(8, true);
            try {
                try {
                    ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                    try {
                        DeflaterOutputStream deflaterOutputStream = new DeflaterOutputStream(byteArrayOutputStream, deflater);
                        try {
                            deflaterOutputStream.write(byteArray);
                            deflaterOutputStream.finish();
                            byteArray = byteArrayOutputStream.toByteArray();
                            deflaterOutputStream.close();
                            byteArrayOutputStream.close();
                            deflater.end();
                        } catch (Throwable th) {
                            try {
                                deflaterOutputStream.close();
                                throw th;
                            } catch (Throwable th2) {
                                th.addSuppressed(th2);
                                throw th;
                            }
                        }
                    } catch (Throwable th3) {
                        try {
                            byteArrayOutputStream.close();
                            throw th3;
                        } catch (Throwable th4) {
                            th3.addSuppressed(th4);
                            throw th3;
                        }
                    }
                } catch (IOException e2) {
                    throw new UncheckedJoseException("Problem compressing data.", e2);
                }
            } catch (Throwable th5) {
                deflater.end();
                throw th5;
            }
        }
        j(fVarL, lVarD, bArr);
        in.swiggy.android.notificationkit.utils.j jVarH = fVarL.h(byteArray, bArrD, bArr, this.b, this.o, this.f90257i);
        byte[] bArr3 = (byte[]) jVarH.b;
        byte[] bArr4 = (byte[]) jVarH.f60455c;
        this.o = bArr3;
        this.p = bArr4;
        a0 a0Var = this.f90207k;
        org.jose4j.base64url.internal.apache.commons.codec.binary.a aVar = (org.jose4j.base64url.internal.apache.commons.codec.binary.a) a0Var.b;
        org.jose4j.base64url.internal.apache.commons.codec.binary.a aVar2 = (org.jose4j.base64url.internal.apache.commons.codec.binary.a) a0Var.b;
        String strD = aVar.d(bArr3);
        String strD2 = aVar2.d(bArr4);
        String strD3 = aVar2.d((byte[]) jVarH.f60456d);
        return org.jose4j.jwx.a.d(d(), aVar2.d(bArr2), strD, strD2, strD3);
    }

    public final f l() throws InvalidAlgorithmException {
        String strB = this.b.b("enc");
        if (strB == null) {
            throw new InvalidAlgorithmException("Content encryption header (enc) not set.");
        }
        this.r.a(strB);
        return (f) org.jose4j.jwa.f.f90188e.f90190c.o(strB);
    }

    public final l m() throws InvalidAlgorithmException {
        String strB = this.b.b("alg");
        if (strB == null) {
            throw new InvalidAlgorithmException("Encryption key management algorithm header (alg) not set.");
        }
        this.f90255g.a(strB);
        return (l) org.jose4j.jwa.f.f90188e.b.o(strB);
    }

    public final String n() {
        if (this.f90209m == null) {
            l lVarM = m();
            f fVarL = l();
            com.airbnb.lottie.parser.l lVarD = fVarL.d();
            a();
            l lVarM2 = m();
            Key key = this.f90252d;
            if (this.f90253e) {
                lVarM2.b(key, l());
            }
            in.swiggy.android.widget.horizontal.menu.item.compose.factory.a aVar = this.f90257i;
            org.jose4j.jwx.b bVar = this.b;
            Key keyE = lVarM.e(lVarM2.g(key, bVar, aVar), this.n, lVarD, this.b, this.f90257i);
            in.swiggy.android.notificationkit.utils.j jVar = new in.swiggy.android.notificationkit.utils.j(9, this.o, this.p, this.f90251c);
            byte[] bArrD = org.jose4j.lang.a.d(d(), "US-ASCII");
            byte[] encoded = keyE.getEncoded();
            j(fVarL, lVarD, encoded);
            byte[] bArrK = fVarL.k(jVar, bArrD, encoded, this.b, this.f90257i);
            String strB = bVar.b("zip");
            if (strB != null) {
                int i2 = ((org.jose4j.zip.b) ((org.jose4j.zip.a) org.jose4j.jwa.f.f90188e.f90191d.o(strB))).f90261a;
                Inflater inflater = new Inflater(true);
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                try {
                    try {
                        InflaterInputStream inflaterInputStream = new InflaterInputStream(new ByteArrayInputStream(bArrK), inflater);
                        try {
                            byte[] bArr = new byte[256];
                            while (true) {
                                int i3 = inflaterInputStream.read(bArr);
                                if (i3 == -1) {
                                    bArrK = byteArrayOutputStream.toByteArray();
                                    inflaterInputStream.close();
                                    inflater.end();
                                    break;
                                }
                                byteArrayOutputStream.write(bArr, 0, i3);
                                if (byteArrayOutputStream.size() > i2) {
                                    throw new JoseException("Maximum allowed size of decompressed data exceeded (which is " + i2 + " bytes but configurable with the org.jose4j.zip.decompress-max-bytes system property)");
                                }
                            }
                        } catch (Throwable th) {
                            try {
                                inflaterInputStream.close();
                                throw th;
                            } catch (Throwable th2) {
                                th.addSuppressed(th2);
                                throw th;
                            }
                        }
                    } catch (Throwable th3) {
                        inflater.end();
                        throw th3;
                    }
                } catch (IOException e2) {
                    throw new JoseException("Problem decompressing data.", e2);
                }
            }
            this.f90209m = bArrK;
        }
        return org.jose4j.lang.a.e(this.f90208l, this.f90209m);
    }
}
