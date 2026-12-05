package androidx.compose.animation.core;

import com.google.mlkit.common.MlKitException;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes.dex */
public abstract class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final k f2481a = new k(Float.POSITIVE_INFINITY);
    public static final l b = new l(Float.POSITIVE_INFINITY, Float.POSITIVE_INFINITY);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final m f2482c = new m(Float.POSITIVE_INFINITY, Float.POSITIVE_INFINITY, Float.POSITIVE_INFINITY);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final n f2483d = new n(Float.POSITIVE_INFINITY, Float.POSITIVE_INFINITY, Float.POSITIVE_INFINITY, Float.POSITIVE_INFINITY);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final k f2484e = new k(Float.NEGATIVE_INFINITY);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final l f2485f = new l(Float.NEGATIVE_INFINITY, Float.NEGATIVE_INFINITY);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final m f2486g = new m(Float.NEGATIVE_INFINITY, Float.NEGATIVE_INFINITY, Float.NEGATIVE_INFINITY);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final n f2487h = new n(Float.NEGATIVE_INFINITY, Float.NEGATIVE_INFINITY, Float.NEGATIVE_INFINITY, Float.NEGATIVE_INFINITY);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final x1 f2488i = new x1(new androidx.activity.n0(1), new androidx.activity.n0(18));

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final x1 f2489j = new x1(new androidx.activity.n0(2), new androidx.activity.n0(3));

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final x1 f2490k = new x1(new androidx.activity.n0(4), new androidx.activity.n0(5));

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final x1 f2491l = new x1(new androidx.activity.n0(6), new androidx.activity.n0(7));

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final x1 f2492m = new x1(new androidx.activity.n0(8), new androidx.activity.n0(9));
    public static final x1 n = new x1(new androidx.activity.n0(10), new androidx.activity.n0(11));
    public static final x1 o = new x1(new androidx.activity.n0(12), new androidx.activity.n0(13));
    public static final x1 p = new x1(new androidx.activity.n0(14), new androidx.activity.n0(15));
    public static final x1 q = new x1(new androidx.activity.n0(16), new androidx.activity.n0(17));

    public static b a(float f2) {
        return new b(Float.valueOf(f2), f2488i, Float.valueOf(0.01f), 8);
    }

    public static final float b(u uVar, float f2) {
        return ((k) new androidx.appcompat.view.f(uVar.f2673a).K(new k(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO), new k(f2))).f2585a;
    }

    public static final o c(o oVar) {
        o oVarC = oVar.c();
        int iB = oVarC.b();
        for (int i2 = 0; i2 < iB; i2++) {
            oVarC.e(oVar.a(i2), i2);
        }
        return oVarC;
    }

    public static f0 d(int i2, long j2, v vVar, RepeatMode repeatMode) {
        if ((i2 & 2) != 0) {
            repeatMode = RepeatMode.Restart;
        }
        if ((i2 & 4) != 0) {
            j2 = u1.d(0);
        }
        return new f0(vVar, repeatMode, j2);
    }

    public static final m0 e(Function1 function1) {
        l0 l0Var = new l0();
        function1.invoke(l0Var);
        return new m0(l0Var);
    }

    public static r0 f(int i2, v vVar, RepeatMode repeatMode, long j2, int i3) {
        if ((i3 & 4) != 0) {
            repeatMode = RepeatMode.Restart;
        }
        RepeatMode repeatMode2 = repeatMode;
        if ((i3 & 8) != 0) {
            j2 = u1.d(0);
        }
        return new r0(i2, j2, vVar, repeatMode2);
    }

    public static v0 g() {
        return new v0(0);
    }

    public static x0 h(float f2, float f3, Object obj, int i2) {
        if ((i2 & 1) != 0) {
            f2 = 1.0f;
        }
        if ((i2 & 2) != 0) {
            f3 = 1500.0f;
        }
        if ((i2 & 4) != 0) {
            obj = null;
        }
        return new x0(f2, f3, obj);
    }

    public static w1 i(int i2, int i3, w wVar, int i4) {
        if ((i4 & 1) != 0) {
            i2 = MlKitException.LOW_LIGHT_AUTO_EXPOSURE_COMPUTATION_FAILURE;
        }
        if ((i4 & 2) != 0) {
            i3 = 0;
        }
        if ((i4 & 4) != 0) {
            wVar = a0.f2462a;
        }
        return new w1(i2, i3, wVar);
    }
}
