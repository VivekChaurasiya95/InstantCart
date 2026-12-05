package org.jose4j.jwe;

import androidx.emoji2.text.q;
import java.io.ByteArrayOutputStream;
import java.security.Key;
import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;
import org.jose4j.keys.HmacKey;
import org.jose4j.keys.KeyPersuasion;
import org.jose4j.lang.InvalidKeyException;
import org.jose4j.lang.JoseException;
import org.jose4j.lang.UncheckedJoseException;
import org.npci.upi.security.pinactivitycomponent.CLConstants;

/* JADX INFO: loaded from: classes8.dex */
public final class m extends org.jose4j.jwa.g implements l {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final byte[] f90212j = {0};

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final d f90213d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final com.airbnb.lottie.parser.l f90214e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final q f90215f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final long f90216g = 65536;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f90217h = 12;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final long f90218i = 2499999;

    public m(String str, String str2, d dVar) {
        this.b = str;
        this.f90193c = "n/a";
        q qVar = new q();
        qVar.f10587a = str2;
        this.f90215f = qVar;
        KeyPersuasion keyPersuasion = KeyPersuasion.NONE;
        this.f90213d = dVar;
        this.f90214e = new com.airbnb.lottie.parser.l(dVar.f90201g, 9);
    }

    @Override // org.jose4j.jwe.l
    public final void a(Key key, f fVar) throws InvalidKeyException {
        _COROUTINE.a.z(key);
    }

    @Override // org.jose4j.jwe.l
    public final void b(Key key, f fVar) throws InvalidKeyException {
        _COROUTINE.a.z(key);
    }

    @Override // org.jose4j.jwe.l
    public final Key e(in.swiggy.klytics.transformer.c cVar, byte[] bArr, com.airbnb.lottie.parser.l lVar, org.jose4j.jwx.b bVar, in.swiggy.android.widget.horizontal.menu.item.compose.factory.a aVar) throws JoseException {
        return this.f90213d.e(this.f90213d.g((Key) cVar.f84682c, bVar, aVar), bArr, lVar, bVar, aVar);
    }

    @Override // org.jose4j.jwe.l
    public final in.swiggy.klytics.transformer.c g(Key key, org.jose4j.jwx.b bVar, in.swiggy.android.widget.horizontal.menu.item.compose.factory.a aVar) throws JoseException {
        Object obj = bVar.b.get("p2c");
        Long lValueOf = obj != null ? Long.valueOf(((Number) obj).longValue()) : null;
        long jLongValue = lValueOf.longValue();
        long j2 = this.f90218i;
        if (jLongValue <= j2) {
            return new in.swiggy.klytics.transformer.c(null, null, m(key, lValueOf, new org.jose4j.base64url.internal.apache.commons.codec.binary.a(-1, true, null).b(bVar.b("p2s")), aVar), null);
        }
        throw new JoseException("PBES2 iteration count (p2c=" + lValueOf + ") cannot be more than " + j2 + " to avoid excessive resource utilization.");
    }

    @Override // org.jose4j.jwe.l
    public final in.swiggy.android.widget.horizontal.menu.item.v2.compose.factory.a j(Key key, com.airbnb.lottie.parser.l lVar, org.jose4j.jwx.b bVar, byte[] bArr, in.swiggy.android.widget.horizontal.menu.item.compose.factory.a aVar) throws JoseException {
        byte[] bArrB;
        Object obj = bVar.b.get("p2c");
        Long lValueOf = obj != null ? Long.valueOf(((Number) obj).longValue()) : null;
        if (lValueOf == null) {
            lValueOf = Long.valueOf(this.f90216g);
            bVar.c("p2c", lValueOf);
        }
        if (lValueOf.longValue() < 1000) {
            throw new JoseException("iteration count (p2c=" + lValueOf + ") cannot be less than 1000 (and should probably be considerably more)");
        }
        String strB = bVar.b("p2s");
        org.jose4j.base64url.internal.apache.commons.codec.binary.a aVar2 = new org.jose4j.base64url.internal.apache.commons.codec.binary.a(-1, true, null);
        if (strB == null) {
            aVar.getClass();
            bArrB = org.jose4j.lang.a.f(this.f90217h);
            bVar.c("p2s", aVar2.d(bArrB));
        } else {
            bArrB = aVar2.b(strB);
        }
        if (bArrB.length >= 8) {
            return this.f90213d.j(m(key, lValueOf, bArrB, aVar), lVar, bVar, bArr, aVar);
        }
        throw new JoseException("A p2s salt input value containing 8 or more octets MUST be used.");
    }

    @Override // org.jose4j.jwa.a
    public final boolean l() {
        return this.f90213d.l();
    }

    public final SecretKeySpec m(Key key, Long l2, byte[] bArr, in.swiggy.android.widget.horizontal.menu.item.compose.factory.a aVar) throws JoseException {
        byte[] bArrB = org.jose4j.lang.a.b(org.jose4j.lang.a.d(this.b, "UTF-8"), f90212j, bArr);
        int i2 = this.f90214e.b;
        Object obj = aVar.b;
        byte[] encoded = key.getEncoded();
        int iIntValue = l2.intValue();
        Mac macD = org.jose4j.mac.a.d(this.f90215f.f10587a, new HmacKey(encoded));
        int macLength = macD.getMacLength();
        if (i2 > 4294967295L) {
            throw new UncheckedJoseException(androidx.camera.camera2.internal.l.i(i2, "derived key too long "));
        }
        int iCeil = (int) Math.ceil(((double) i2) / ((double) macLength));
        int i3 = iCeil - 1;
        int i4 = i2 - (macLength * i3);
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        int i5 = 0;
        while (i5 < iCeil) {
            int i6 = i5 + 1;
            byte[] bArrI = null;
            byte[] bArrDoFinal = null;
            for (int i7 = 1; i7 <= iIntValue; i7++) {
                if (i7 == 1) {
                    bArrI = macD.doFinal(org.jose4j.lang.a.b(bArrB, org.jose4j.lang.a.c(i6)));
                    bArrDoFinal = bArrI;
                } else {
                    bArrDoFinal = macD.doFinal(bArrDoFinal);
                    for (int i8 = 0; i8 < bArrDoFinal.length; i8++) {
                        bArrI[i8] = (byte) (bArrDoFinal[i8] ^ bArrI[i8]);
                    }
                }
            }
            if (i5 == i3) {
                bArrI = org.jose4j.lang.a.i(bArrI, 0, i4);
            }
            byteArrayOutputStream.write(bArrI, 0, bArrI.length);
            i5 = i6;
        }
        return new SecretKeySpec(byteArrayOutputStream.toByteArray(), CLConstants.AES_KEY_VAULT_KEY);
    }
}
