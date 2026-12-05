package org.jose4j.jwe;

import defpackage.w;
import java.nio.ByteBuffer;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import javax.crypto.BadPaddingException;
import javax.crypto.Cipher;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.Mac;
import javax.crypto.spec.IvParameterSpec;
import org.jose4j.keys.AesKey;
import org.jose4j.keys.HmacKey;
import org.jose4j.keys.KeyPersuasion;
import org.jose4j.lang.IntegrityException;
import org.jose4j.lang.JoseException;

/* JADX INFO: loaded from: classes8.dex */
public final class a extends org.jose4j.jwa.g implements f {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f90194d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f90195e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final com.airbnb.lottie.parser.l f90196f;

    public a(String str, int i2, String str2, int i3) {
        this.b = str;
        this.f90196f = new com.airbnb.lottie.parser.l(i2, 9);
        this.f90194d = str2;
        this.f90195e = i3;
        this.f90193c = "AES/CBC/PKCS5Padding";
        KeyPersuasion keyPersuasion = KeyPersuasion.NONE;
    }

    @Override // org.jose4j.jwe.f
    public final com.airbnb.lottie.parser.l d() {
        return this.f90196f;
    }

    @Override // org.jose4j.jwe.f
    public final in.swiggy.android.notificationkit.utils.j h(byte[] bArr, byte[] bArr2, byte[] bArr3, org.jose4j.jwx.b bVar, byte[] bArr4, in.swiggy.android.widget.horizontal.menu.item.compose.factory.a aVar) throws JoseException {
        aVar.getClass();
        if (bArr4 == null) {
            bArr4 = org.jose4j.lang.a.f(16);
        }
        HmacKey hmacKey = new HmacKey(org.jose4j.lang.a.i(bArr3, 0, bArr3.length / 2));
        int length = bArr3.length / 2;
        AesKey aesKey = new AesKey(org.jose4j.lang.a.i(bArr3, length, length));
        if (bVar != null) {
            "dir".equals(bVar.b("alg"));
        }
        Cipher cipherN = in.swiggy.android.widget_item_large_dinersone_restaurant.di.a.n(this.f90193c);
        try {
            cipherN.init(1, aesKey, new IvParameterSpec(bArr4));
            try {
                byte[] bArrDoFinal = cipherN.doFinal(bArr);
                if (bVar != null) {
                    "dir".equals(bVar.b("alg"));
                }
                Mac macD = org.jose4j.mac.a.d(this.f90194d, hmacKey);
                long jA = org.jose4j.lang.a.a(bArr2.length);
                ByteBuffer byteBufferAllocate = ByteBuffer.allocate(8);
                byteBufferAllocate.putLong(jA);
                return new in.swiggy.android.notificationkit.utils.j(9, bArr4, bArrDoFinal, org.jose4j.lang.a.i(macD.doFinal(org.jose4j.lang.a.b(bArr2, bArr4, bArrDoFinal, byteBufferAllocate.array())), 0, this.f90195e));
            } catch (BadPaddingException | IllegalBlockSizeException e2) {
                throw new JoseException(e2.toString(), e2);
            }
        } catch (InvalidAlgorithmParameterException e3) {
            throw new JoseException(e3.toString(), e3);
        } catch (InvalidKeyException e4) {
            throw new JoseException("Invalid key for " + this.f90193c, e4);
        }
    }

    @Override // org.jose4j.jwe.f
    public final byte[] k(in.swiggy.android.notificationkit.utils.j jVar, byte[] bArr, byte[] bArr2, org.jose4j.jwx.b bVar, in.swiggy.android.widget.horizontal.menu.item.compose.factory.a aVar) throws JoseException {
        if (bVar == null || !"dir".equals(bVar.b("alg"))) {
            Object obj = aVar.f73123c;
        } else {
            Object obj2 = aVar.b;
        }
        if (bVar != null) {
            "dir".equals(bVar.b("alg"));
        }
        byte[] bArr3 = (byte[]) jVar.b;
        byte[] bArr4 = (byte[]) jVar.f60455c;
        byte[] bArr5 = (byte[]) jVar.f60456d;
        long jA = org.jose4j.lang.a.a(bArr.length);
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(8);
        byteBufferAllocate.putLong(jA);
        if (!org.jose4j.lang.a.h(bArr5, org.jose4j.lang.a.i(org.jose4j.mac.a.d(this.f90194d, new HmacKey(org.jose4j.lang.a.i(bArr2, 0, bArr2.length / 2))).doFinal(org.jose4j.lang.a.b(bArr, bArr3, bArr4, byteBufferAllocate.array())), 0, this.f90195e))) {
            throw new IntegrityException(w.k("Authentication tag check failed. Message=", new org.jose4j.base64url.internal.apache.commons.codec.binary.a(-1, true, null).d(bArr5)));
        }
        int length = bArr2.length / 2;
        AesKey aesKey = new AesKey(org.jose4j.lang.a.i(bArr2, length, length));
        Cipher cipherN = in.swiggy.android.widget_item_large_dinersone_restaurant.di.a.n(this.f90193c);
        try {
            cipherN.init(2, aesKey, new IvParameterSpec(bArr3));
            try {
                return cipherN.doFinal(bArr4);
            } catch (BadPaddingException | IllegalBlockSizeException e2) {
                throw new JoseException(e2.toString(), e2);
            }
        } catch (InvalidAlgorithmParameterException e3) {
            throw new JoseException(e3.toString(), e3);
        } catch (InvalidKeyException e4) {
            throw new JoseException("Invalid key for " + this.f90193c, e4);
        }
    }

    @Override // org.jose4j.jwa.a
    public final boolean l() {
        return e.a(this.f90196f.b / 2, this.f90193c);
    }
}
