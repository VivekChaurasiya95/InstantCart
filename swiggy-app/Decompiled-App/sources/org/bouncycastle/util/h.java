package org.bouncycastle.util;

import com.newrelic.agent.android.util.SafeJsonPrimitive;
import com.newrelic.agent.android.util.Streams;
import java.io.ByteArrayOutputStream;
import java.io.IOException;

/* JADX INFO: loaded from: classes8.dex */
public abstract class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int f90051a = 0;

    static {
        try {
            try {
            } catch (Exception unused) {
                String.format("%n", new Object[0]);
            }
        } catch (Exception unused2) {
        }
    }

    public static String a(byte[] bArr) {
        int length = bArr.length;
        char[] cArr = new char[length];
        for (int i2 = 0; i2 != length; i2++) {
            cArr[i2] = (char) (bArr[i2] & 255);
        }
        return new String(cArr);
    }

    public static byte[] b(String str) {
        int length = str.length();
        byte[] bArr = new byte[length];
        for (int i2 = 0; i2 != length; i2++) {
            bArr[i2] = (byte) str.charAt(i2);
        }
        return bArr;
    }

    public static String c(String str) {
        char[] charArray = str.toCharArray();
        boolean z = false;
        for (int i2 = 0; i2 != charArray.length; i2++) {
            char c2 = charArray[i2];
            if ('A' <= c2 && 'Z' >= c2) {
                charArray[i2] = (char) (c2 + SafeJsonPrimitive.NULL_CHAR);
                z = true;
            }
        }
        return z ? new String(charArray) : str;
    }

    public static void d(char[] cArr, ByteArrayOutputStream byteArrayOutputStream) throws IOException {
        int i2;
        int i3;
        int i4 = 0;
        while (i4 < cArr.length) {
            char c2 = cArr[i4];
            int i5 = c2;
            if (c2 >= 128) {
                if (c2 < 2048) {
                    i2 = (c2 >> 6) | 192;
                } else {
                    if (c2 < 55296 || c2 > 57343) {
                        byteArrayOutputStream.write((c2 >> '\f') | 224);
                        i2 = ((c2 >> 6) & 63) | 128;
                    } else {
                        i4++;
                        if (i4 >= cArr.length) {
                            defpackage.e.f("invalid UTF-16 codepoint");
                            return;
                        }
                        char c3 = cArr[i4];
                        if (c2 > 56319) {
                            defpackage.e.f("invalid UTF-16 codepoint");
                            return;
                        }
                        int i6 = (((c2 & 1023) << 10) | (c3 & 1023)) + Streams.DEFAULT_BUFFER_SIZE;
                        byteArrayOutputStream.write((i6 >> 18) | 240);
                        byteArrayOutputStream.write(((i6 >> 12) & 63) | 128);
                        byteArrayOutputStream.write(((i6 >> 6) & 63) | 128);
                        i3 = i6;
                    }
                    i5 = (i3 & 63) | 128;
                }
                byteArrayOutputStream.write(i2);
                i3 = c2;
                i5 = (i3 & 63) | 128;
            }
            byteArrayOutputStream.write(i5);
            i4++;
        }
    }

    public static byte[] e(char[] cArr) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            d(cArr, byteArrayOutputStream);
            return byteArrayOutputStream.toByteArray();
        } catch (IOException unused) {
            defpackage.e.f("cannot encode string to byte array!");
            return null;
        }
    }

    public static String f(String str) {
        char[] charArray = str.toCharArray();
        boolean z = false;
        for (int i2 = 0; i2 != charArray.length; i2++) {
            char c2 = charArray[i2];
            if ('a' <= c2 && 'z' >= c2) {
                charArray[i2] = (char) (c2 - ' ');
                z = true;
            }
        }
        return z ? new String(charArray) : str;
    }
}
