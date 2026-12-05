package androidx.compose.foundation.pager;

import androidx.compose.foundation.gestures.Orientation;
import androidx.compose.ui.layout.t1;
import androidx.compose.ui.unit.LayoutDirection;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f4384a;
    public final List b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f4385c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Object f4386d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final androidx.compose.ui.f f4387e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final LayoutDirection f4388f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final boolean f4389g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f4390h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int[] f4391i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f4392j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f4393k;

    public i(int i2, int i3, List list, long j2, Object obj, Orientation orientation, androidx.compose.ui.f fVar, LayoutDirection layoutDirection) {
        this.f4384a = i2;
        this.b = list;
        this.f4385c = j2;
        this.f4386d = obj;
        this.f4387e = fVar;
        this.f4388f = layoutDirection;
        this.f4389g = orientation == Orientation.Vertical;
        int size = list.size();
        int iMax = 0;
        for (int i4 = 0; i4 < size; i4++) {
            t1 t1Var = (t1) list.get(i4);
            iMax = Math.max(iMax, !this.f4389g ? t1Var.b : t1Var.f7711a);
        }
        this.f4390h = iMax;
        this.f4391i = new int[this.b.size() * 2];
        this.f4393k = Integer.MIN_VALUE;
    }

    public final void a(int i2) {
        this.f4392j += i2;
        int[] iArr = this.f4391i;
        int length = iArr.length;
        for (int i3 = 0; i3 < length; i3++) {
            boolean z = this.f4389g;
            if ((z && i3 % 2 == 1) || (!z && i3 % 2 == 0)) {
                iArr[i3] = iArr[i3] + i2;
            }
        }
    }

    public final void b(int i2, int i3, int i4) {
        int i5;
        this.f4392j = i2;
        boolean z = this.f4389g;
        this.f4393k = z ? i4 : i3;
        List list = this.b;
        int size = list.size();
        for (int i6 = 0; i6 < size; i6++) {
            t1 t1Var = (t1) list.get(i6);
            int i7 = i6 * 2;
            int[] iArr = this.f4391i;
            if (z) {
                float f2 = (i3 - t1Var.f7711a) / 2.0f;
                LayoutDirection layoutDirection = LayoutDirection.Ltr;
                LayoutDirection layoutDirection2 = this.f4388f;
                float f3 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                if (layoutDirection2 != layoutDirection) {
                    f3 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO * (-1.0f);
                }
                iArr[i7] = Math.round((1.0f + f3) * f2);
                iArr[i7 + 1] = i2;
                i5 = t1Var.b;
            } else {
                iArr[i7] = i2;
                int i8 = i7 + 1;
                androidx.compose.ui.f fVar = this.f4387e;
                if (fVar == null) {
                    throw defpackage.w.x("null verticalAlignment");
                }
                iArr[i8] = fVar.a(t1Var.b, i4);
                i5 = t1Var.f7711a;
            }
            i2 += i5;
        }
    }
}
