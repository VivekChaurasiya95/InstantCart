package kotlinx.serialization.json.internal;

import org.apache.commons.io.IOUtils;

/* JADX INFO: loaded from: classes3.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final char[] f88651a = new char[117];
    public static final byte[] b = new byte[126];

    static {
        for (int i2 = 0; i2 < 32; i2++) {
        }
        a('b', 8);
        a('t', 9);
        a('n', 10);
        a('f', 12);
        a('r', 13);
        a(IOUtils.DIR_SEPARATOR_UNIX, 47);
        a('\"', 34);
        a(IOUtils.DIR_SEPARATOR_WINDOWS, 92);
        byte[] bArr = b;
        for (int i3 = 0; i3 < 33; i3++) {
            bArr[i3] = 127;
        }
        bArr[9] = 3;
        bArr[10] = 3;
        bArr[13] = 3;
        bArr[32] = 3;
        bArr[44] = 4;
        bArr[58] = 5;
        bArr[123] = 6;
        bArr[125] = 7;
        bArr[91] = 8;
        bArr[93] = 9;
        bArr[34] = 1;
        bArr[92] = 2;
    }

    public static void a(char c2, int i2) {
        if (c2 != 'u') {
            f88651a[c2] = (char) i2;
        }
    }
}
