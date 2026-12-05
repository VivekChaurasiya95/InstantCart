package androidx.compose.foundation.pager;

import androidx.compose.foundation.gestures.Orientation;
import androidx.compose.ui.layout.a1;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes3.dex */
public final class z implements a1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List f4439a;
    public final int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f4440c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f4441d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Orientation f4442e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f4443f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f4444g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f4445h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final i f4446i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final i f4447j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final float f4448k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final int f4449l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final boolean f4450m;
    public final androidx.compose.foundation.gestures.snapping.j n;
    public final a1 o;
    public final boolean p;
    public final List q;
    public final List r;
    public final kotlinx.coroutines.d0 s;
    public final androidx.compose.ui.unit.d t;
    public final long u;

    public z(List list, int i2, int i3, int i4, Orientation orientation, int i5, int i6, int i7, i iVar, i iVar2, float f2, int i8, boolean z, androidx.compose.foundation.gestures.snapping.j jVar, a1 a1Var, boolean z2, List list2, List list3, kotlinx.coroutines.d0 d0Var, androidx.compose.ui.unit.d dVar, long j2) {
        this.f4439a = list;
        this.b = i2;
        this.f4440c = i3;
        this.f4441d = i4;
        this.f4442e = orientation;
        this.f4443f = i5;
        this.f4444g = i6;
        this.f4445h = i7;
        this.f4446i = iVar;
        this.f4447j = iVar2;
        this.f4448k = f2;
        this.f4449l = i8;
        this.f4450m = z;
        this.n = jVar;
        this.o = a1Var;
        this.p = z2;
        this.q = list2;
        this.r = list3;
        this.s = d0Var;
        this.t = dVar;
        this.u = j2;
    }

    @Override // androidx.compose.ui.layout.a1
    public final Map a() {
        return this.o.a();
    }

    @Override // androidx.compose.ui.layout.a1
    public final void b() {
        this.o.b();
    }

    @Override // androidx.compose.ui.layout.a1
    public final Function1 c() {
        return this.o.c();
    }

    public final z d(int i2) {
        int i3;
        int i4 = this.b + this.f4440c;
        if (this.p) {
            return null;
        }
        List list = this.f4439a;
        if (list.isEmpty() || this.f4446i == null || (i3 = this.f4449l - i2) < 0 || i3 >= i4) {
            return null;
        }
        float f2 = this.f4448k - (i4 != 0 ? i2 / i4 : in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
        if (this.f4447j == null || f2 >= 0.5f || f2 <= -0.5f) {
            return null;
        }
        i iVar = (i) CollectionsKt.U(list);
        i iVar2 = (i) CollectionsKt.c0(list);
        int i5 = this.f4444g;
        int i6 = this.f4443f;
        if (i2 < 0) {
            if (Math.min((iVar.f4392j + i4) - i6, (iVar2.f4392j + i4) - i5) <= (-i2)) {
                return null;
            }
        } else if (Math.min(i6 - iVar.f4392j, i5 - iVar2.f4392j) <= i2) {
            return null;
        }
        int size = list.size();
        for (int i7 = 0; i7 < size; i7++) {
            ((i) list.get(i7)).a(i2);
        }
        List list2 = this.q;
        int size2 = list2.size();
        for (int i8 = 0; i8 < size2; i8++) {
            ((i) list2.get(i8)).a(i2);
        }
        List list3 = this.r;
        int size3 = list3.size();
        for (int i9 = 0; i9 < size3; i9++) {
            ((i) list3.get(i9)).a(i2);
        }
        return new z(this.f4439a, this.b, this.f4440c, this.f4441d, this.f4442e, this.f4443f, this.f4444g, this.f4445h, this.f4446i, this.f4447j, f2, i3, this.f4450m || i2 > 0, this.n, this.o, this.p, this.q, this.r, this.s, this.t, this.u);
    }

    public final long e() {
        a1 a1Var = this.o;
        return (((long) a1Var.getWidth()) << 32) | (((long) a1Var.getHeight()) & 4294967295L);
    }

    @Override // androidx.compose.ui.layout.a1
    public final int getHeight() {
        return this.o.getHeight();
    }

    @Override // androidx.compose.ui.layout.a1
    public final int getWidth() {
        return this.o.getWidth();
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public z(EmptyList emptyList, int i2, int i3, int i4, Orientation orientation, int i5, int i6, int i7, androidx.compose.foundation.gestures.snapping.j jVar, a1 a1Var, kotlinx.coroutines.d0 d0Var, androidx.compose.ui.unit.d dVar, long j2) {
        EmptyList emptyList2 = EmptyList.f87280a;
        this(emptyList, i2, i3, i4, orientation, i5, i6, i7, null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 0, false, jVar, a1Var, false, emptyList2, emptyList2, d0Var, dVar, j2);
    }
}
