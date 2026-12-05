package org.jose4j.lang;

import androidx.camera.camera2.internal.l;
import defpackage.e;
import defpackage.w;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.nio.ByteBuffer;
import java.security.SecureRandom;

/* JADX INFO: loaded from: classes8.dex */
public abstract class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final byte[] f90260a = new byte[0];

    public static int a(int i2) {
        if (i2 > 268435455 || i2 < 0) {
            throw new UncheckedJoseException(l.j(i2, "Invalid byte length (", ") for converting to bit length"));
        }
        return i2 * 8;
    }

    public static byte[] b(byte[]... bArr) {
        try {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            for (byte[] bArr2 : bArr) {
                byteArrayOutputStream.write(bArr2);
            }
            return byteArrayOutputStream.toByteArray();
        } catch (IOException e2) {
            kotlinx.io.a.l("IOEx from ByteArrayOutputStream?!", e2);
            return null;
        }
    }

    public static byte[] c(int i2) {
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(4);
        byteBufferAllocate.putInt(i2);
        return byteBufferAllocate.array();
    }

    public static byte[] d(String str, String str2) {
        if (str == null) {
            return null;
        }
        try {
            return str.getBytes(str2);
        } catch (UnsupportedEncodingException unused) {
            e.f(w.k("Unknown or unsupported character set name: ", str2));
            return null;
        }
    }

    public static String e(String str, byte[] bArr) {
        if (bArr == null) {
            return null;
        }
        try {
            return new String(bArr, str);
        } catch (UnsupportedEncodingException unused) {
            e.f(w.k("Unknown or unsupported character set name: ", str));
            return null;
        }
    }

    public static byte[] f(int i2) {
        byte[] bArr = new byte[i2];
        new SecureRandom().nextBytes(bArr);
        return bArr;
    }

    public static byte[] g(byte[] bArr) {
        if (bArr == null) {
            return null;
        }
        int length = bArr.length;
        byte[] bArr2 = new byte[length];
        for (int i2 = 0; i2 < bArr.length; i2++) {
            bArr2[(length - 1) - i2] = bArr[i2];
        }
        return bArr2;
    }

    public static boolean h(byte[] bArr, byte[] bArr2) {
        byte[] bArr3 = f90260a;
        if (bArr == null) {
            bArr = bArr3;
        }
        if (bArr2 == null) {
            bArr2 = bArr3;
        }
        int iMin = Math.min(bArr.length, bArr2.length);
        int iMax = Math.max(bArr.length, bArr2.length);
        int i2 = 0;
        for (int i3 = 0; i3 < iMin; i3++) {
            i2 |= bArr[i3] ^ bArr2[i3];
        }
        return i2 == 0 && iMin == iMax;
    }

    public static byte[] i(byte[] bArr, int i2, int i3) {
        byte[] bArr2 = new byte[i3];
        System.arraycopy(bArr, i2, bArr2, 0, i3);
        return bArr2;
    }
}
