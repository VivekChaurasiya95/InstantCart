package androidx.compose.runtime;

import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public final class p0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int[] f6625a;
    public int b;

    public p0() {
        this.f6625a = new int[10];
    }

    public int a(int i2) {
        int i3 = this.b - 1;
        return i3 >= 0 ? this.f6625a[i3] : i2;
    }

    public int b() {
        int[] iArr = this.f6625a;
        int i2 = this.b - 1;
        this.b = i2;
        return iArr[i2];
    }

    public void c(int i2) {
        int[] iArrCopyOf = this.f6625a;
        if (this.b >= iArrCopyOf.length) {
            iArrCopyOf = Arrays.copyOf(iArrCopyOf, iArrCopyOf.length * 2);
            this.f6625a = iArrCopyOf;
        }
        int i3 = this.b;
        this.b = i3 + 1;
        iArrCopyOf[i3] = i2;
    }

    public void d(int i2, int i3, int i4) {
        int i5 = this.b;
        int[] iArrCopyOf = this.f6625a;
        int i6 = i5 + 3;
        if (i6 >= iArrCopyOf.length) {
            iArrCopyOf = Arrays.copyOf(iArrCopyOf, iArrCopyOf.length * 2);
            this.f6625a = iArrCopyOf;
        }
        iArrCopyOf[i5] = i2 + i4;
        iArrCopyOf[i5 + 1] = i3 + i4;
        iArrCopyOf[i5 + 2] = i4;
        this.b = i6;
    }

    public void e(int i2, int i3, int i4, int i5) {
        int i6 = this.b;
        int[] iArrCopyOf = this.f6625a;
        int i7 = i6 + 4;
        if (i7 >= iArrCopyOf.length) {
            iArrCopyOf = Arrays.copyOf(iArrCopyOf, iArrCopyOf.length * 2);
            this.f6625a = iArrCopyOf;
        }
        iArrCopyOf[i6] = i2;
        iArrCopyOf[i6 + 1] = i3;
        iArrCopyOf[i6 + 2] = i4;
        iArrCopyOf[i6 + 3] = i5;
        this.b = i7;
    }

    public void f(int i2, int i3) {
        if (i2 < i3) {
            int i4 = i2 - 3;
            for (int i5 = i2; i5 < i3; i5 += 3) {
                int[] iArr = this.f6625a;
                int i6 = iArr[i5];
                int i7 = iArr[i3];
                if (i6 < i7 || (i6 == i7 && iArr[i5 + 1] <= iArr[i3 + 1])) {
                    i4 += 3;
                    g(i4, i5);
                }
            }
            g(i4 + 3, i3);
            f(i2, i4);
            f(i4 + 6, i3);
        }
    }

    public void g(int i2, int i3) {
        int[] iArr = this.f6625a;
        int i4 = iArr[i2];
        iArr[i2] = iArr[i3];
        iArr[i3] = i4;
        int i5 = i2 + 1;
        int i6 = i3 + 1;
        int i7 = iArr[i5];
        iArr[i5] = iArr[i6];
        iArr[i6] = i7;
        int i8 = i2 + 2;
        int i9 = i3 + 2;
        int i10 = iArr[i8];
        iArr[i8] = iArr[i9];
        iArr[i9] = i10;
    }

    public p0(int i2) {
        this.f6625a = new int[i2];
    }
}
