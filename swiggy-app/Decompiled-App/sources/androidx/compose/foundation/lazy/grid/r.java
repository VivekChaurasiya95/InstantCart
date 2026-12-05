package androidx.compose.foundation.lazy.grid;

import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f3862a;
    public final q[] b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final com.airbnb.lottie.network.f f3863c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final List f3864d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f3865e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f3866f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f3867g;

    public r(int i2, q[] qVarArr, com.airbnb.lottie.network.f fVar, List list, int i3) {
        this.f3862a = i2;
        this.b = qVarArr;
        this.f3863c = fVar;
        this.f3864d = list;
        this.f3865e = i3;
        int iMax = 0;
        for (q qVar : qVarArr) {
            iMax = Math.max(iMax, qVar.n);
        }
        this.f3866f = iMax;
        int i4 = iMax + this.f3865e;
        this.f3867g = i4 >= 0 ? i4 : 0;
    }

    public final q[] a(int i2, int i3, int i4) {
        q[] qVarArr = this.b;
        int length = qVarArr.length;
        int i5 = 0;
        int i6 = 0;
        int i7 = 0;
        while (i5 < length) {
            q qVar = qVarArr[i5];
            int i8 = i6 + 1;
            int i9 = (int) ((b) this.f3864d.get(i6)).f3789a;
            qVar.l(i2, ((int[]) this.f3863c.f14457c)[i7], i3, i4, this.f3862a, i7);
            i7 += i9;
            i5++;
            i6 = i8;
        }
        return qVarArr;
    }
}
