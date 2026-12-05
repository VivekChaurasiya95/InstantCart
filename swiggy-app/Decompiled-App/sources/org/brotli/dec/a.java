package org.brotli.dec;

import in.swiggy.android.widget.compact.item.compose.factory.j;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: loaded from: classes8.dex */
public final class a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public InputStream f90054d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f90055e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public long f90056f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f90057g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f90058h;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final byte[] f90052a = new byte[4160];
    public final int[] b = new int[1040];

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final j f90053c = new j((char) 0, 25);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f90059i = 0;

    public static void a(a aVar, boolean z) {
        if (aVar.f90055e) {
            int i2 = ((aVar.f90058h << 2) + ((aVar.f90057g + 7) >> 3)) - 8;
            int i3 = aVar.f90059i;
            if (i2 > i3) {
                f.a("Read after end");
            } else {
                if (!z || i2 == i3) {
                    return;
                }
                f.a("Unused bytes after end");
            }
        }
    }

    public static void b(a aVar) {
        int i2 = aVar.f90057g;
        if (i2 >= 32) {
            int[] iArr = aVar.b;
            int i3 = aVar.f90058h;
            aVar.f90058h = i3 + 1;
            aVar.f90056f = (((long) iArr[i3]) << 32) | (aVar.f90056f >>> 32);
            aVar.f90057g = i2 - 32;
        }
    }

    public static int c(a aVar) {
        return (aVar.f90055e ? (aVar.f90059i + 3) >> 2 : 1024) - aVar.f90058h;
    }

    public static int d(a aVar, int i2) {
        b(aVar);
        long j2 = aVar.f90056f;
        int i3 = aVar.f90057g;
        int i4 = ((int) (j2 >>> i3)) & ((1 << i2) - 1);
        aVar.f90057g = i3 + i2;
        return i4;
    }

    public static void e(a aVar) {
        int i2 = aVar.f90058h;
        byte[] bArr = aVar.f90052a;
        if (i2 <= 1015) {
            return;
        }
        if (aVar.f90055e) {
            if (c(aVar) >= -2) {
                return;
            }
            f.a("No more input");
            return;
        }
        int i3 = i2 << 2;
        int i4 = 4096 - i3;
        System.arraycopy(bArr, i3, bArr, 0, i4);
        aVar.f90058h = 0;
        while (i4 < 4096) {
            try {
                int i5 = aVar.f90054d.read(bArr, i4, 4096 - i4);
                if (i5 <= 0) {
                    aVar.f90055e = true;
                    aVar.f90059i = i4;
                    i4 += 3;
                    break;
                }
                i4 += i5;
            } catch (IOException e2) {
                throw new BrotliRuntimeException("Failed to read input", e2);
            }
        }
        j jVar = aVar.f90053c;
        int i6 = i4 >> 2;
        for (int i7 = 0; i7 < i6; i7++) {
            int[] iArr = (int[]) jVar.f69688c;
            byte[] bArr2 = (byte[]) jVar.b;
            int i8 = i7 * 4;
            iArr[i7] = ((bArr2[i8 + 3] & 255) << 24) | (bArr2[i8] & 255) | ((bArr2[i8 + 1] & 255) << 8) | ((bArr2[i8 + 2] & 255) << 16);
        }
    }
}
