package org.bouncycastle.util.encoders;

import java.io.ByteArrayOutputStream;

/* JADX INFO: loaded from: classes8.dex */
public abstract class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final in.swiggy.android.web.intentChooser.b f90047a = new in.swiggy.android.web.intentChooser.b(27);

    public static byte[] a(String str) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            f90047a.p(byteArrayOutputStream, str);
            return byteArrayOutputStream.toByteArray();
        } catch (Exception e2) {
            throw new DecoderException("exception decoding Hex string: " + e2.getMessage(), e2);
        }
    }

    public static byte[] b(byte[] bArr) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            f90047a.q(bArr, bArr.length, byteArrayOutputStream);
            return byteArrayOutputStream.toByteArray();
        } catch (Exception e2) {
            throw new DecoderException("exception decoding Hex data: " + e2.getMessage(), e2);
        }
    }

    public static byte[] c(String str) {
        try {
            return f90047a.r(str.length(), str);
        } catch (Exception e2) {
            throw new DecoderException("exception decoding Hex string: " + e2.getMessage(), e2);
        }
    }

    public static byte[] d(int i2, byte[] bArr) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            in.swiggy.android.web.intentChooser.b bVar = f90047a;
            bVar.getClass();
            byte[] bArr2 = new byte[72];
            int i3 = 0;
            while (i2 > 0) {
                int iMin = Math.min(36, i2);
                int i4 = i3 + iMin;
                int i5 = 0;
                while (i3 < i4) {
                    int i6 = i3 + 1;
                    byte b = bArr[i3];
                    int i7 = i5 + 1;
                    byte[] bArr3 = (byte[]) bVar.b;
                    bArr2[i5] = bArr3[(b & 255) >>> 4];
                    i5 += 2;
                    bArr2[i7] = bArr3[b & 15];
                    i3 = i6;
                }
                byteArrayOutputStream.write(bArr2, 0, i5);
                i2 -= iMin;
                i3 = i4;
            }
            return byteArrayOutputStream.toByteArray();
        } catch (Exception e2) {
            EncoderException encoderException = new EncoderException("exception encoding Hex string: " + e2.getMessage());
            encoderException.f90046a = e2;
            throw encoderException;
        }
    }
}
