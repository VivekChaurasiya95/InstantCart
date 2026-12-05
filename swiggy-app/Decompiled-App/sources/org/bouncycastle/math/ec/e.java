package org.bouncycastle.math.ec;

/* JADX INFO: loaded from: classes8.dex */
public final class e extends b0 {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f89719e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f89720f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ long[] f89721g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ int[] f89722h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ f f89723i;

    public e(f fVar, int i2, int i3, long[] jArr, int[] iArr) {
        this.f89723i = fVar;
        this.f89719e = i2;
        this.f89720f = i3;
        this.f89721g = jArr;
        this.f89722h = iArr;
    }

    @Override // org.bouncycastle.math.ec.b0
    public final int e() {
        return this.f89719e;
    }

    @Override // org.bouncycastle.math.ec.b0
    public final q i(int i2) {
        int i3 = this.f89720f;
        long[] jArr = new long[i3];
        long[] jArr2 = new long[i3];
        int i4 = 0;
        for (int i5 = 0; i5 < this.f89719e; i5++) {
            long j2 = ((i5 ^ i2) - 1) >> 31;
            for (int i6 = 0; i6 < i3; i6++) {
                long j3 = jArr[i6];
                long[] jArr3 = this.f89721g;
                jArr[i6] = j3 ^ (jArr3[i4 + i6] & j2);
                jArr2[i6] = jArr2[i6] ^ (jArr3[(i4 + i3) + i6] & j2);
            }
            i4 += i3 * 2;
        }
        return n(jArr, jArr2);
    }

    @Override // org.bouncycastle.math.ec.b0
    public final q j(int i2) {
        int i3 = this.f89720f;
        long[] jArr = new long[i3];
        long[] jArr2 = new long[i3];
        int i4 = i2 * i3 * 2;
        for (int i5 = 0; i5 < i3; i5++) {
            long[] jArr3 = this.f89721g;
            jArr[i5] = jArr3[i4 + i5];
            jArr2[i5] = jArr3[i4 + i3 + i5];
        }
        return n(jArr, jArr2);
    }

    public final o n(long[] jArr, long[] jArr2) {
        f fVar = this.f89723i;
        int i2 = fVar.f89727j;
        u uVar = new u(jArr);
        int[] iArr = this.f89722h;
        return new o(fVar, new k(i2, iArr, uVar), new k(i2, iArr, new u(jArr2)), 0);
    }
}
