package androidx.compose.animation;

import androidx.compose.runtime.w2;
import androidx.compose.runtime.y2;
import androidx.compose.ui.unit.LayoutDirection;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes3.dex */
public final class l implements androidx.compose.animation.core.l1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final androidx.compose.animation.core.q1 f2803a;
    public androidx.compose.ui.c b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public LayoutDirection f2804c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final androidx.compose.runtime.h1 f2805d = androidx.compose.runtime.t.p(new androidx.compose.ui.unit.m(0));

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final androidx.collection.p0 f2806e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public androidx.compose.animation.core.j1 f2807f;

    public l(androidx.compose.animation.core.q1 q1Var, androidx.compose.ui.c cVar, LayoutDirection layoutDirection) {
        this.f2803a = q1Var;
        this.b = cVar;
        this.f2804c = layoutDirection;
        long[] jArr = androidx.collection.w0.f2204a;
        this.f2806e = new androidx.collection.p0();
    }

    public static final long d(l lVar, long j2, long j3) {
        return lVar.b.a(j2, j3, LayoutDirection.Ltr);
    }

    public static final long e(l lVar) {
        androidx.compose.animation.core.j1 j1Var = lVar.f2807f;
        return j1Var != null ? ((androidx.compose.ui.unit.m) j1Var.getValue()).f8737a : ((androidx.compose.ui.unit.m) ((w2) lVar.f2805d).getValue()).f8737a;
    }

    public static f0 f(final l lVar, int i2, androidx.compose.animation.core.w1 w1Var) {
        lVar.getClass();
        if (i2 == 0 || ((i2 == 4 && lVar.f2804c == LayoutDirection.Ltr) || (i2 == 5 && lVar.f2804c == LayoutDirection.Rtl))) {
            return c0.o(w1Var, new Function1<Integer, Integer>() { // from class: androidx.compose.animation.AnimatedContentTransitionScopeImpl$slideIntoContainer$1
                public final /* synthetic */ Function1 b = AnimatedContentTransitionScope$slideIntoContainer$1.b;

                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    int iIntValue = ((Number) obj).intValue();
                    l lVar2 = this.f2250c;
                    long j2 = iIntValue;
                    return (Integer) this.b.invoke(Integer.valueOf(((int) (l.e(lVar2) >> 32)) - ((int) (l.d(lVar2, (j2 & 4294967295L) | (j2 << 32), l.e(lVar2)) >> 32))));
                }
            });
        }
        if (i2 == 1 || ((i2 == 4 && lVar.f2804c == LayoutDirection.Rtl) || (i2 == 5 && lVar.f2804c == LayoutDirection.Ltr))) {
            return c0.o(w1Var, new Function1<Integer, Integer>() { // from class: androidx.compose.animation.AnimatedContentTransitionScopeImpl$slideIntoContainer$2
                public final /* synthetic */ Function1 b = AnimatedContentTransitionScope$slideIntoContainer$1.b;

                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    int iIntValue = ((Number) obj).intValue();
                    long j2 = iIntValue;
                    long j3 = (j2 & 4294967295L) | (j2 << 32);
                    l lVar2 = this.f2251c;
                    return (Integer) this.b.invoke(Integer.valueOf((-((int) (l.d(lVar2, j3, l.e(lVar2)) >> 32))) - iIntValue));
                }
            });
        }
        if (i2 == 2) {
            return c0.p(w1Var, new Function1<Integer, Integer>() { // from class: androidx.compose.animation.AnimatedContentTransitionScopeImpl$slideIntoContainer$3
                public final /* synthetic */ Function1 b = AnimatedContentTransitionScope$slideIntoContainer$1.b;

                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    int iIntValue = ((Number) obj).intValue();
                    l lVar2 = this.f2252c;
                    long j2 = iIntValue;
                    return (Integer) this.b.invoke(Integer.valueOf(((int) (l.e(lVar2) & 4294967295L)) - ((int) (l.d(lVar2, (j2 & 4294967295L) | (j2 << 32), l.e(lVar2)) & 4294967295L))));
                }
            });
        }
        return i2 == 3 ? c0.p(w1Var, new Function1<Integer, Integer>() { // from class: androidx.compose.animation.AnimatedContentTransitionScopeImpl$slideIntoContainer$4
            public final /* synthetic */ Function1 b = AnimatedContentTransitionScope$slideIntoContainer$1.b;

            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int iIntValue = ((Number) obj).intValue();
                long j2 = iIntValue;
                long j3 = (j2 & 4294967295L) | (j2 << 32);
                l lVar2 = this.f2253c;
                return (Integer) this.b.invoke(Integer.valueOf((-((int) (l.d(lVar2, j3, l.e(lVar2)) & 4294967295L))) - iIntValue));
            }
        }) : f0.b;
    }

    public static g0 g(final l lVar, int i2, androidx.compose.animation.core.w1 w1Var) {
        lVar.getClass();
        if (i2 == 0 || ((i2 == 4 && lVar.f2804c == LayoutDirection.Ltr) || (i2 == 5 && lVar.f2804c == LayoutDirection.Rtl))) {
            return c0.r(w1Var, new Function1<Integer, Integer>() { // from class: androidx.compose.animation.AnimatedContentTransitionScopeImpl$slideOutOfContainer$1

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                public final /* synthetic */ Function1 f2254c = AnimatedContentTransitionScope$slideOutOfContainer$1.b;

                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    int iIntValue = ((Number) obj).intValue();
                    l lVar2 = this.b;
                    y2 y2Var = (y2) lVar2.f2806e.g(((w2) lVar2.f2803a.f2632d).getValue());
                    long j2 = y2Var != null ? ((androidx.compose.ui.unit.m) y2Var.getValue()).f8737a : 0L;
                    long j3 = iIntValue;
                    return (Integer) AnimatedContentTransitionScope$slideOutOfContainer$1.b.invoke(Integer.valueOf((-((int) (lVar2.b.a((j3 << 32) | (j3 & 4294967295L), j2, LayoutDirection.Ltr) >> 32))) - iIntValue));
                }
            });
        }
        if (i2 == 1 || ((i2 == 4 && lVar.f2804c == LayoutDirection.Rtl) || (i2 == 5 && lVar.f2804c == LayoutDirection.Ltr))) {
            return c0.r(w1Var, new Function1<Integer, Integer>() { // from class: androidx.compose.animation.AnimatedContentTransitionScopeImpl$slideOutOfContainer$2

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                public final /* synthetic */ Function1 f2255c = AnimatedContentTransitionScope$slideOutOfContainer$1.b;

                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    int iIntValue = ((Number) obj).intValue();
                    l lVar2 = this.b;
                    y2 y2Var = (y2) lVar2.f2806e.g(((w2) lVar2.f2803a.f2632d).getValue());
                    long j2 = y2Var != null ? ((androidx.compose.ui.unit.m) y2Var.getValue()).f8737a : 0L;
                    long j3 = iIntValue;
                    return (Integer) AnimatedContentTransitionScope$slideOutOfContainer$1.b.invoke(Integer.valueOf((-((int) (lVar2.b.a((j3 << 32) | (j3 & 4294967295L), j2, LayoutDirection.Ltr) >> 32))) + ((int) (j2 >> 32))));
                }
            });
        }
        if (i2 == 2) {
            return c0.s(w1Var, new Function1<Integer, Integer>() { // from class: androidx.compose.animation.AnimatedContentTransitionScopeImpl$slideOutOfContainer$3

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                public final /* synthetic */ Function1 f2256c = AnimatedContentTransitionScope$slideOutOfContainer$1.b;

                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    int iIntValue = ((Number) obj).intValue();
                    l lVar2 = this.b;
                    y2 y2Var = (y2) lVar2.f2806e.g(((w2) lVar2.f2803a.f2632d).getValue());
                    long j2 = y2Var != null ? ((androidx.compose.ui.unit.m) y2Var.getValue()).f8737a : 0L;
                    long j3 = iIntValue;
                    return (Integer) AnimatedContentTransitionScope$slideOutOfContainer$1.b.invoke(Integer.valueOf((-((int) (lVar2.b.a((j3 << 32) | (j3 & 4294967295L), j2, LayoutDirection.Ltr) & 4294967295L))) - iIntValue));
                }
            });
        }
        return i2 == 3 ? c0.s(w1Var, new Function1<Integer, Integer>() { // from class: androidx.compose.animation.AnimatedContentTransitionScopeImpl$slideOutOfContainer$4

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public final /* synthetic */ Function1 f2257c = AnimatedContentTransitionScope$slideOutOfContainer$1.b;

            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int iIntValue = ((Number) obj).intValue();
                l lVar2 = this.b;
                y2 y2Var = (y2) lVar2.f2806e.g(((w2) lVar2.f2803a.f2632d).getValue());
                long j2 = y2Var != null ? ((androidx.compose.ui.unit.m) y2Var.getValue()).f8737a : 0L;
                long j3 = iIntValue;
                return (Integer) AnimatedContentTransitionScope$slideOutOfContainer$1.b.invoke(Integer.valueOf((-((int) (lVar2.b.a((j3 << 32) | (j3 & 4294967295L), j2, LayoutDirection.Ltr) & 4294967295L))) + ((int) (j2 & 4294967295L))));
            }
        }) : g0.b;
    }

    @Override // androidx.compose.animation.core.l1
    public final Object a() {
        return this.f2803a.f().a();
    }

    @Override // androidx.compose.animation.core.l1
    public final Object b() {
        return this.f2803a.f().b();
    }
}
