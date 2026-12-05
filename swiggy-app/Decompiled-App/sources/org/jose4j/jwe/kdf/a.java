package org.jose4j.jwe.kdf;

import java.io.ByteArrayOutputStream;
import java.security.MessageDigest;
import org.slf4j.d;

/* JADX INFO: loaded from: classes8.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f90210a;
    public MessageDigest b;

    static {
        d.b(a.class);
    }

    public final byte[] a(int i2, byte[] bArr, byte[] bArr2) {
        MessageDigest messageDigest = this.b;
        long jCeil = (int) Math.ceil(i2 / this.f90210a);
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        for (int i3 = 1; i3 <= jCeil; i3++) {
            messageDigest.update(org.jose4j.lang.a.c(i3));
            messageDigest.update(bArr);
            messageDigest.update(bArr2);
            byte[] bArrDigest = messageDigest.digest();
            byteArrayOutputStream.write(bArrDigest, 0, bArrDigest.length);
        }
        int i4 = i2 / 8;
        byte[] byteArray = byteArrayOutputStream.toByteArray();
        return byteArray.length != i4 ? org.jose4j.lang.a.i(byteArray, 0, i4) : byteArray;
    }
}
