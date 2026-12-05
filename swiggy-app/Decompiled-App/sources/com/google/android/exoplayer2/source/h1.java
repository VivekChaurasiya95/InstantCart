package com.google.android.exoplayer2.source;

import java.util.Arrays;
import java.util.Random;

/* JADX INFO: loaded from: classes3.dex */
public final class h1 implements j1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Random f18418a;
    public final int[] b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int[] f18419c;

    public h1(int[] iArr, Random random) {
        this.b = iArr;
        this.f18418a = random;
        this.f18419c = new int[iArr.length];
        for (int i2 = 0; i2 < iArr.length; i2++) {
            this.f18419c[iArr[i2]] = i2;
        }
    }

    @Override // com.google.android.exoplayer2.source.j1
    public final j1 a(int i2, int i3) {
        int i4 = i3 - i2;
        int[] iArr = this.b;
        int[] iArr2 = new int[iArr.length - i4];
        int i5 = 0;
        for (int i6 = 0; i6 < iArr.length; i6++) {
            int i7 = iArr[i6];
            if (i7 < i2 || i7 >= i3) {
                int i8 = i6 - i5;
                if (i7 >= i2) {
                    i7 -= i4;
                }
                iArr2[i8] = i7;
            } else {
                i5++;
            }
        }
        return new h1(iArr2, new Random(this.f18418a.nextLong()));
    }

    @Override // com.google.android.exoplayer2.source.j1
    public final int b(int i2) {
        int i3 = this.f18419c[i2] - 1;
        if (i3 >= 0) {
            return this.b[i3];
        }
        return -1;
    }

    @Override // com.google.android.exoplayer2.source.j1
    public final int c(int i2) {
        int i3 = this.f18419c[i2] + 1;
        int[] iArr = this.b;
        if (i3 < iArr.length) {
            return iArr[i3];
        }
        return -1;
    }

    @Override // com.google.android.exoplayer2.source.j1
    public final int d() {
        int[] iArr = this.b;
        if (iArr.length > 0) {
            return iArr[iArr.length - 1];
        }
        return -1;
    }

    @Override // com.google.android.exoplayer2.source.j1
    public final j1 e() {
        return new h1(new Random(this.f18418a.nextLong()));
    }

    @Override // com.google.android.exoplayer2.source.j1
    public final int f() {
        int[] iArr = this.b;
        if (iArr.length > 0) {
            return iArr[0];
        }
        return -1;
    }

    @Override // com.google.android.exoplayer2.source.j1
    public final j1 g(int i2, int i3) {
        int[] iArr;
        Random random;
        int[] iArr2 = new int[i3];
        int[] iArr3 = new int[i3];
        int i4 = 0;
        while (true) {
            iArr = this.b;
            random = this.f18418a;
            if (i4 >= i3) {
                break;
            }
            iArr2[i4] = random.nextInt(iArr.length + 1);
            int i5 = i4 + 1;
            int iNextInt = random.nextInt(i5);
            iArr3[i4] = iArr3[iNextInt];
            iArr3[iNextInt] = i4 + i2;
            i4 = i5;
        }
        Arrays.sort(iArr2);
        int[] iArr4 = new int[iArr.length + i3];
        int i6 = 0;
        int i7 = 0;
        for (int i8 = 0; i8 < iArr.length + i3; i8++) {
            if (i6 >= i3 || i7 != iArr2[i6]) {
                int i9 = i7 + 1;
                int i10 = iArr[i7];
                iArr4[i8] = i10;
                if (i10 >= i2) {
                    iArr4[i8] = i10 + i3;
                }
                i7 = i9;
            } else {
                iArr4[i8] = iArr3[i6];
                i6++;
            }
        }
        return new h1(iArr4, new Random(random.nextLong()));
    }

    @Override // com.google.android.exoplayer2.source.j1
    public final int getLength() {
        return this.b.length;
    }

    public h1() {
        this(new Random());
    }

    public h1(Random random) {
        this(new int[0], random);
    }
}
