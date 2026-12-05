package com.google.android.exoplayer2.audio;

/* JADX INFO: loaded from: classes3.dex */
public final class b implements com.google.android.exoplayer2.extractor.mp4.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f16937a = 0;
    public int b = -1;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f16938c = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f16939d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Object f16940e;

    public b() {
        int[] iArr = new int[16];
        this.f16940e = iArr;
        this.f16939d = iArr.length - 1;
    }

    public void a(int i2) {
        int i3 = this.f16938c;
        int[] iArr = (int[]) this.f16940e;
        if (i3 == iArr.length) {
            int length = iArr.length << 1;
            if (length < 0) {
                kotlinx.io.a.z();
                return;
            }
            int[] iArr2 = new int[length];
            int length2 = iArr.length;
            int i4 = this.f16937a;
            int i5 = length2 - i4;
            System.arraycopy(iArr, i4, iArr2, 0, i5);
            System.arraycopy((int[]) this.f16940e, 0, iArr2, i5, i4);
            this.f16937a = 0;
            this.b = this.f16938c - 1;
            this.f16940e = iArr2;
            this.f16939d = length - 1;
        }
        int i6 = (this.b + 1) & this.f16939d;
        this.b = i6;
        ((int[]) this.f16940e)[i6] = i2;
        this.f16938c++;
    }

    public int b() {
        int i2 = this.f16938c;
        if (i2 == 0) {
            retrofit2.b.a();
            return 0;
        }
        int[] iArr = (int[]) this.f16940e;
        int i3 = this.f16937a;
        int i4 = iArr[i3];
        this.f16937a = (i3 + 1) & this.f16939d;
        this.f16938c = i2 - 1;
        return i4;
    }

    @Override // com.google.android.exoplayer2.extractor.mp4.d
    public int g() {
        com.bumptech.glide.util.a aVar = (com.bumptech.glide.util.a) this.f16940e;
        int i2 = this.b;
        if (i2 == 8) {
            return aVar.q();
        }
        if (i2 == 16) {
            return aVar.v();
        }
        int i3 = this.f16938c;
        this.f16938c = i3 + 1;
        if (i3 % 2 != 0) {
            return this.f16939d & 15;
        }
        int iQ = aVar.q();
        this.f16939d = iQ;
        return (iQ & 240) >> 4;
    }

    @Override // com.google.android.exoplayer2.extractor.mp4.d
    public int k() {
        return -1;
    }

    @Override // com.google.android.exoplayer2.extractor.mp4.d
    public int m() {
        return this.f16937a;
    }
}
