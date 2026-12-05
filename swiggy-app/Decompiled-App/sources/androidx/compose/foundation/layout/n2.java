package androidx.compose.foundation.layout;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public abstract class n2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final k0 f3606a;
    public static final k0 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final k0 f3607c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final c3 f3608d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final c3 f3609e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final c3 f3610f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final c3 f3611g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final c3 f3612h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final c3 f3613i;

    static {
        Direction direction = Direction.Horizontal;
        f3606a = new k0(direction, 1.0f);
        Direction direction2 = Direction.Vertical;
        b = new k0(direction2, 1.0f);
        Direction direction3 = Direction.Both;
        f3607c = new k0(direction3, 1.0f);
        androidx.compose.ui.e eVar = androidx.compose.ui.b.n;
        int i2 = 0;
        f3608d = new c3(direction, false, new b3(eVar, i2), eVar);
        androidx.compose.ui.e eVar2 = androidx.compose.ui.b.f6890m;
        f3609e = new c3(direction, false, new b3(eVar2, i2), eVar2);
        androidx.compose.ui.f fVar = androidx.compose.ui.b.f6888k;
        int i3 = 1;
        f3610f = new c3(direction2, false, new b3(fVar, i3), fVar);
        androidx.compose.ui.f fVar2 = androidx.compose.ui.b.f6887j;
        f3611g = new c3(direction2, false, new b3(fVar2, i3), fVar2);
        androidx.compose.ui.g gVar = androidx.compose.ui.b.f6882e;
        int i4 = 2;
        f3612h = new c3(direction3, false, new b3(gVar, i4), gVar);
        androidx.compose.ui.g gVar2 = androidx.compose.ui.b.f6879a;
        f3613i = new c3(direction3, false, new b3(gVar2, i4), gVar2);
    }

    public static final androidx.compose.ui.q a(androidx.compose.ui.q qVar, float f2, float f3) {
        return qVar.then(new s2(f2, f3));
    }

    public static /* synthetic */ androidx.compose.ui.q b(float f2, float f3, int i2, androidx.compose.ui.q qVar) {
        if ((i2 & 1) != 0) {
            f2 = Float.NaN;
        }
        if ((i2 & 2) != 0) {
            f3 = Float.NaN;
        }
        return a(qVar, f2, f3);
    }

    public static final androidx.compose.ui.q c(androidx.compose.ui.q qVar, float f2) {
        return qVar.then(f2 == 1.0f ? b : new k0(Direction.Vertical, f2));
    }

    public static androidx.compose.ui.q d(androidx.compose.ui.q qVar) {
        return qVar.then(f3607c);
    }

    public static final androidx.compose.ui.q e(androidx.compose.ui.q qVar, float f2) {
        return qVar.then(f2 == 1.0f ? f3606a : new k0(Direction.Horizontal, f2));
    }

    public static final androidx.compose.ui.q g(androidx.compose.ui.q qVar, float f2) {
        return qVar.then(new m2(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, f2, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, f2, true, androidx.compose.ui.platform.t1.a(), 5));
    }

    public static final androidx.compose.ui.q h(androidx.compose.ui.q qVar, float f2, float f3) {
        return qVar.then(new m2(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, f2, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, f3, true, androidx.compose.ui.platform.t1.a(), 5));
    }

    public static /* synthetic */ androidx.compose.ui.q i(float f2, float f3, int i2, androidx.compose.ui.q qVar) {
        if ((i2 & 1) != 0) {
            f2 = Float.NaN;
        }
        if ((i2 & 2) != 0) {
            f3 = Float.NaN;
        }
        return h(qVar, f2, f3);
    }

    public static final androidx.compose.ui.q j(androidx.compose.ui.q qVar, float f2) {
        return qVar.then(new m2(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, f2, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, f2, false, androidx.compose.ui.platform.t1.a(), 5));
    }

    public static final androidx.compose.ui.q k(androidx.compose.ui.q qVar, float f2) {
        return qVar.then(new m2(f2, f2, f2, f2, false, androidx.compose.ui.platform.t1.a()));
    }

    public static final androidx.compose.ui.q l(androidx.compose.ui.q qVar, float f2, float f3) {
        return qVar.then(new m2(f2, f3, f2, f3, false, androidx.compose.ui.platform.t1.a()));
    }

    public static androidx.compose.ui.q m(androidx.compose.ui.q qVar, float f2, float f3, float f4, float f5, int i2) {
        return qVar.then(new m2(f2, (i2 & 2) != 0 ? Float.NaN : f3, (i2 & 4) != 0 ? Float.NaN : f4, (i2 & 8) != 0 ? Float.NaN : f5, false, androidx.compose.ui.platform.t1.a()));
    }

    public static final androidx.compose.ui.q n(androidx.compose.ui.q qVar, float f2) {
        return qVar.then(new m2(f2, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, f2, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, false, androidx.compose.ui.platform.t1.a(), 10));
    }

    public static final androidx.compose.ui.q o(androidx.compose.ui.q qVar, float f2) {
        return qVar.then(new m2(f2, f2, f2, f2, true, androidx.compose.ui.platform.t1.a()));
    }

    public static final androidx.compose.ui.q p(androidx.compose.ui.q qVar, float f2, float f3) {
        return qVar.then(new m2(f2, f3, f2, f3, true, androidx.compose.ui.platform.t1.a()));
    }

    public static final androidx.compose.ui.q q(androidx.compose.ui.q qVar, float f2, float f3, float f4, float f5) {
        return qVar.then(new m2(f2, f3, f4, f5, true, androidx.compose.ui.platform.t1.a()));
    }

    public static /* synthetic */ androidx.compose.ui.q r(androidx.compose.ui.q qVar, float f2, float f3, float f4, float f5, int i2) {
        if ((i2 & 1) != 0) {
            f2 = Float.NaN;
        }
        if ((i2 & 2) != 0) {
            f3 = Float.NaN;
        }
        if ((i2 & 4) != 0) {
            f4 = Float.NaN;
        }
        if ((i2 & 8) != 0) {
            f5 = Float.NaN;
        }
        return q(qVar, f2, f3, f4, f5);
    }

    public static final androidx.compose.ui.q s(androidx.compose.ui.q qVar, float f2) {
        return qVar.then(new m2(f2, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, f2, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, true, androidx.compose.ui.platform.t1.a(), 10));
    }

    public static final androidx.compose.ui.q t(androidx.compose.ui.q qVar, float f2, float f3) {
        return qVar.then(new m2(f2, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, f3, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, true, androidx.compose.ui.platform.t1.a(), 10));
    }

    public static /* synthetic */ androidx.compose.ui.q u(float f2, float f3, int i2, androidx.compose.ui.q qVar) {
        if ((i2 & 1) != 0) {
            f2 = Float.NaN;
        }
        if ((i2 & 2) != 0) {
            f3 = Float.NaN;
        }
        return t(qVar, f2, f3);
    }

    public static final androidx.compose.ui.q v(androidx.compose.ui.q qVar, androidx.compose.ui.f fVar, boolean z) {
        c3 c3Var;
        if (!Intrinsics.e(fVar, androidx.compose.ui.b.f6888k) || z) {
            c3Var = (!Intrinsics.e(fVar, androidx.compose.ui.b.f6887j) || z) ? new c3(Direction.Vertical, z, new b3(fVar, 1), fVar) : f3611g;
        } else {
            c3Var = f3610f;
        }
        return qVar.then(c3Var);
    }

    public static /* synthetic */ androidx.compose.ui.q w(androidx.compose.ui.q qVar, androidx.compose.ui.f fVar, int i2) {
        if ((i2 & 1) != 0) {
            fVar = androidx.compose.ui.b.f6888k;
        }
        return v(qVar, fVar, (i2 & 2) == 0);
    }

    public static final androidx.compose.ui.q x(androidx.compose.ui.q qVar, androidx.compose.ui.c cVar, boolean z) {
        c3 c3Var;
        if (!Intrinsics.e(cVar, androidx.compose.ui.b.f6882e) || z) {
            c3Var = (!Intrinsics.e(cVar, androidx.compose.ui.b.f6879a) || z) ? new c3(Direction.Both, z, new b3(cVar, 2), cVar) : f3613i;
        } else {
            c3Var = f3612h;
        }
        return qVar.then(c3Var);
    }

    public static /* synthetic */ androidx.compose.ui.q y(androidx.compose.ui.q qVar, androidx.compose.ui.g gVar, int i2) {
        if ((i2 & 1) != 0) {
            gVar = androidx.compose.ui.b.f6882e;
        }
        return x(qVar, gVar, (i2 & 2) == 0);
    }

    public static androidx.compose.ui.q z(androidx.compose.ui.q qVar, androidx.compose.ui.e eVar, int i2) {
        c3 c3Var;
        androidx.compose.ui.e eVar2 = androidx.compose.ui.b.n;
        if ((i2 & 1) != 0) {
            eVar = eVar2;
        }
        int i3 = 0;
        boolean z = (i2 & 2) == 0;
        if (!eVar.equals(eVar2) || z) {
            c3Var = (!eVar.equals(androidx.compose.ui.b.f6890m) || z) ? new c3(Direction.Horizontal, z, new b3(eVar, i3), eVar) : f3609e;
        } else {
            c3Var = f3608d;
        }
        return qVar.then(c3Var);
    }
}
