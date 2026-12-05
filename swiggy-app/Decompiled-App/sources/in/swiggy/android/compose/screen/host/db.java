package in.swiggy.android.compose.screen.host;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes5.dex */
public final class db implements androidx.compose.ui.input.nestedscroll.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ float f34820a;
    public final /* synthetic */ androidx.compose.runtime.y2 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ androidx.compose.runtime.q2 f34821c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ androidx.compose.runtime.h1 f34822d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Function1 f34823e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Function2 f34824f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ pb f34825g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ in.swiggy.android.widget.list.paging.j f34826h;

    public db(float f2, androidx.compose.runtime.y2 y2Var, androidx.compose.runtime.q2 q2Var, androidx.compose.runtime.h1 h1Var, Function1 function1, Function2 function2, pb pbVar, in.swiggy.android.widget.list.paging.j jVar) {
        this.f34820a = f2;
        this.b = y2Var;
        this.f34821c = q2Var;
        this.f34822d = h1Var;
        this.f34823e = function1;
        this.f34824f = function2;
        this.f34825g = pbVar;
        this.f34826h = jVar;
    }

    @Override // androidx.compose.ui.input.nestedscroll.a
    public final long C(int i2, long j2) {
        float fIntBitsToFloat = Float.intBitsToFloat((int) (j2 & 4294967295L));
        float fI = this.f34821c.i();
        boolean zB = this.f34826h.b.b();
        float f2 = this.f34820a;
        float fC = (f2 > in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO && (fIntBitsToFloat >= in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO ? !(fIntBitsToFloat <= in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO || zB || fI >= f2) : fI > in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO)) ? kotlin.ranges.r.c(fIntBitsToFloat + fI, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, f2) - fI : 0.0f;
        if (fC == in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
            return 0L;
        }
        return (((long) Float.floatToRawIntBits(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO)) << 32) | (((long) Float.floatToRawIntBits(a(fC))) & 4294967295L);
    }

    @Override // androidx.compose.ui.input.nestedscroll.a
    public final long R(int i2, long j2, long j3) {
        int i3 = (int) (j3 & 4294967295L);
        if (Float.intBitsToFloat(i3) <= in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO || this.f34826h.b.b()) {
            return 0L;
        }
        return (((long) Float.floatToRawIntBits(a(Float.intBitsToFloat(i3)))) & 4294967295L) | (Float.floatToRawIntBits(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) << 32);
    }

    public final float a(float f2) {
        if (((d8) this.b.getValue()).f34805a) {
            float f3 = this.f34820a;
            if (f3 > in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                androidx.compose.runtime.q2 q2Var = this.f34821c;
                float fI = q2Var.i();
                float fC = kotlin.ranges.r.c(f2 + fI, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, f3);
                if (fC != fI) {
                    kotlinx.coroutines.g1 g1Var = (kotlinx.coroutines.g1) this.f34822d.getValue();
                    if (g1Var != null) {
                        g1Var.e(null);
                    }
                    q2Var.j(fC);
                    return fC - fI;
                }
            }
        }
        return in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
    }

    public final void b(float f2) {
        float fI = this.f34821c.i();
        float f3 = this.f34820a;
        float f4 = (f3 > in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO && (f2 > in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO || (f2 >= in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO && fI >= f3 / 2.0f))) ? f3 : 0.0f;
        boolean z = f4 == f3 && f3 > in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        if (z == ((d8) this.b.getValue()).b) {
            this.f34823e.invoke(Float.valueOf(f4));
            return;
        }
        pb pbVar = this.f34825g;
        if (z) {
            pbVar.x4(true);
        } else {
            this.f34824f.invoke(Float.valueOf(f4), new la(pbVar, 7));
        }
    }

    @Override // androidx.compose.ui.input.nestedscroll.a
    public final Object o(long j2, long j3, kotlin.coroutines.d dVar) {
        if (this.f34821c.i() <= in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO && !((d8) this.b.getValue()).b) {
            return new androidx.compose.ui.unit.q(0L);
        }
        kotlinx.coroutines.g1 g1Var = (kotlinx.coroutines.g1) this.f34822d.getValue();
        if (g1Var != null && g1Var.a()) {
            return new androidx.compose.ui.unit.q(0L);
        }
        b(androidx.compose.ui.unit.q.d(j3));
        return new androidx.compose.ui.unit.q(com.facebook.appevents.codeless.i.k(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, androidx.compose.ui.unit.q.d(j3)));
    }

    @Override // androidx.compose.ui.input.nestedscroll.a
    public final Object z0(long j2, kotlin.coroutines.d dVar) {
        if (this.f34821c.i() <= in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO && !((d8) this.b.getValue()).b) {
            return new androidx.compose.ui.unit.q(0L);
        }
        b(androidx.compose.ui.unit.q.d(j2));
        return new androidx.compose.ui.unit.q(com.facebook.appevents.codeless.i.k(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, androidx.compose.ui.unit.q.d(j2)));
    }
}
