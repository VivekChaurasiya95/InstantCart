package androidx.compose.animation;

import androidx.compose.animation.core.k2;
import androidx.compose.runtime.w2;
import in.swiggy.android.commonapp_kit.deeplink.BaseLinkProcessor;
import java.util.LinkedHashMap;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
public abstract class c0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final androidx.compose.animation.core.x1 f2380a = new androidx.compose.animation.core.x1(EnterExitTransitionKt$TransformOriginVectorConverter$1.b, EnterExitTransitionKt$TransformOriginVectorConverter$2.b);
    public static final androidx.compose.animation.core.x0 b = androidx.compose.animation.core.c.h(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 400.0f, null, 5);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final androidx.compose.animation.core.x0 f2381c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final androidx.compose.animation.core.x0 f2382d;

    static {
        androidx.compose.animation.core.c.h(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 400.0f, null, 5);
        androidx.compose.ui.geometry.c cVar = k2.f2589a;
        f2381c = androidx.compose.animation.core.c.h(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 400.0f, new androidx.compose.ui.unit.k(4294967297L), 1);
        f2382d = androidx.compose.animation.core.c.h(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 400.0f, new androidx.compose.ui.unit.m(4294967297L), 1);
    }

    public static final androidx.compose.ui.q a(androidx.compose.animation.core.q1 q1Var, f0 f0Var, g0 g0Var, Function0 function0, String str, androidx.compose.runtime.m mVar, int i2, int i3) {
        final Function0 function1;
        f0 f0VarU;
        androidx.compose.runtime.i0 i0Var;
        g0 g0VarV;
        androidx.compose.runtime.i0 i0Var2;
        androidx.compose.animation.core.k1 k1Var;
        androidx.compose.animation.core.k1 k1Var2;
        androidx.compose.animation.core.k1 k1Var3;
        androidx.compose.animation.core.k1 k1VarF;
        androidx.compose.animation.core.k1 k1VarF2;
        androidx.compose.animation.core.q1 q1Var2;
        f0 f0Var2;
        g0 g0Var2;
        androidx.compose.animation.core.x1 x1Var = androidx.compose.animation.core.c.o;
        boolean z = true;
        boolean z2 = (i3 & 4) != 0;
        int i4 = i3 & 8;
        androidx.compose.runtime.w0 w0Var = androidx.compose.runtime.l.f6605a;
        if (i4 != 0) {
            androidx.compose.runtime.i0 i0Var3 = (androidx.compose.runtime.i0) mVar;
            Object objU = i0Var3.U();
            if (objU == w0Var) {
                objU = EnterExitTransitionKt$createModifier$1$1.b;
                i0Var3.t0(objU);
            }
            function1 = (Function0) objU;
        } else {
            function1 = function0;
        }
        if (z2) {
            i0Var = (androidx.compose.runtime.i0) mVar;
            i0Var.j0(-167965831);
            f0VarU = u(q1Var, f0Var, i0Var, 0);
        } else {
            f0VarU = f0Var;
            i0Var = (androidx.compose.runtime.i0) mVar;
            i0Var.j0(-167964673);
        }
        i0Var.s(false);
        f0 f0Var3 = f0VarU;
        if (z2) {
            i0Var2 = (androidx.compose.runtime.i0) mVar;
            i0Var2.j0(-167962954);
            g0VarV = v(q1Var, g0Var, i0Var2, 0);
        } else {
            g0VarV = g0Var;
            i0Var2 = (androidx.compose.runtime.i0) mVar;
            i0Var2.j0(-167961890);
        }
        i0Var2.s(false);
        g0 g0Var3 = g0VarV;
        x1 x1Var2 = f0Var3.f2709a;
        x1 x1Var3 = g0Var3.f2712a;
        boolean z3 = (x1Var2.b == null && x1Var3.b == null) ? false : true;
        boolean z4 = (x1Var2.f2864c == null && x1Var3.f2864c == null) ? false : true;
        androidx.compose.animation.core.k1 k1VarF3 = null;
        if (z3) {
            androidx.compose.runtime.i0 i0Var4 = (androidx.compose.runtime.i0) mVar;
            i0Var4.j0(-911488127);
            Object objU2 = i0Var4.U();
            if (objU2 == w0Var) {
                objU2 = str.concat(" slide");
                i0Var4.t0(objU2);
            }
            androidx.compose.animation.core.k1 k1VarF4 = androidx.compose.animation.core.u1.f(q1Var, x1Var, (String) objU2, i0Var4, 384, 0);
            i0Var4.s(false);
            k1Var = k1VarF4;
        } else {
            androidx.compose.runtime.i0 i0Var5 = (androidx.compose.runtime.i0) mVar;
            i0Var5.j0(-911382324);
            i0Var5.s(false);
            k1Var = null;
        }
        if (z4) {
            androidx.compose.runtime.i0 i0Var6 = (androidx.compose.runtime.i0) mVar;
            i0Var6.j0(-911290533);
            androidx.compose.animation.core.x1 x1Var4 = androidx.compose.animation.core.c.p;
            Object objU3 = i0Var6.U();
            if (objU3 == w0Var) {
                objU3 = str.concat(" shrink/expand");
                i0Var6.t0(objU3);
            }
            androidx.compose.animation.core.k1 k1VarF5 = androidx.compose.animation.core.u1.f(q1Var, x1Var4, (String) objU3, i0Var6, 384, 0);
            i0Var6.s(false);
            k1Var2 = k1VarF5;
        } else {
            androidx.compose.runtime.i0 i0Var7 = (androidx.compose.runtime.i0) mVar;
            i0Var7.j0(-911179709);
            i0Var7.s(false);
            k1Var2 = null;
        }
        if (z4) {
            androidx.compose.runtime.i0 i0Var8 = (androidx.compose.runtime.i0) mVar;
            i0Var8.j0(-911106083);
            Object objU4 = i0Var8.U();
            if (objU4 == w0Var) {
                objU4 = str.concat(" InterruptionHandlingOffset");
                i0Var8.t0(objU4);
            }
            androidx.compose.animation.core.k1 k1VarF6 = androidx.compose.animation.core.u1.f(q1Var, x1Var, (String) objU4, i0Var8, 384, 0);
            i0Var8.s(false);
            k1Var3 = k1VarF6;
        } else {
            androidx.compose.runtime.i0 i0Var9 = (androidx.compose.runtime.i0) mVar;
            i0Var9.j0(-910935677);
            i0Var9.s(false);
            k1Var3 = null;
        }
        final boolean z5 = !z4;
        float[] fArr = androidx.compose.ui.graphics.colorspace.c.f7030a;
        androidx.compose.runtime.i0 i0Var10 = (androidx.compose.runtime.i0) mVar;
        i0Var10.j0(-910130296);
        i0Var10.s(false);
        x1 x1Var5 = g0Var3.f2712a;
        androidx.compose.animation.core.x1 x1Var6 = androidx.compose.animation.core.c.f2488i;
        boolean z6 = (x1Var2.f2863a == null && x1Var5.f2863a == null) ? false : true;
        if (x1Var2.f2865d == null && x1Var5.f2865d == null) {
            z = false;
        }
        if (z6) {
            i0Var10.j0(-703879421);
            Object objU5 = i0Var10.U();
            if (objU5 == w0Var) {
                objU5 = str.concat(" alpha");
                i0Var10.t0(objU5);
            }
            k1VarF = androidx.compose.animation.core.u1.f(q1Var, x1Var6, (String) objU5, i0Var10, 384, 0);
            i0Var10.s(false);
        } else {
            i0Var10.j0(-703709976);
            i0Var10.s(false);
            k1VarF = null;
        }
        if (z) {
            i0Var10.j0(-703642333);
            Object objU6 = i0Var10.U();
            if (objU6 == w0Var) {
                objU6 = str.concat(" scale");
                i0Var10.t0(objU6);
            }
            k1VarF2 = androidx.compose.animation.core.u1.f(q1Var, x1Var6, (String) objU6, i0Var10, 384, 0);
            i0Var10.s(false);
        } else {
            i0Var10.j0(-703472888);
            i0Var10.s(false);
            k1VarF2 = null;
        }
        if (z) {
            i0Var10.j0(-703395232);
            k1VarF3 = androidx.compose.animation.core.u1.f(q1Var, f2380a, "TransformOriginInterruptionHandling", i0Var10, 384, 0);
            q1Var2 = q1Var;
            i0Var10.s(false);
        } else {
            q1Var2 = q1Var;
            i0Var10.j0(-703222904);
            i0Var10.s(false);
        }
        boolean zI = i0Var10.i(k1VarF) | i0Var10.g(f0Var3) | i0Var10.g(g0Var3) | i0Var10.i(k1VarF2) | i0Var10.g(q1Var2) | i0Var10.i(k1VarF3);
        Object objU7 = i0Var10.U();
        if (zI || objU7 == w0Var) {
            objU7 = new y(k1VarF, k1VarF2, q1Var2, f0Var3, g0Var3, k1VarF3);
            f0Var2 = f0Var3;
            g0Var2 = g0Var3;
            i0Var10.t0(objU7);
        } else {
            f0Var2 = f0Var3;
            g0Var2 = g0Var3;
        }
        y yVar = (y) objU7;
        boolean zH = i0Var10.h(z5) | i0Var10.g(function1);
        Object objU8 = i0Var10.U();
        if (zH || objU8 == w0Var) {
            objU8 = new Function1<androidx.compose.ui.graphics.w0, Unit>() { // from class: androidx.compose.animation.EnterExitTransitionKt$createModifier$2$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    ((androidx.compose.ui.graphics.w0) obj).d(!z5 && ((Boolean) function1.invoke()).booleanValue());
                    return Unit.f87273a;
                }
            };
            i0Var10.t0(objU8);
        }
        androidx.compose.ui.n nVar = androidx.compose.ui.n.b;
        return androidx.compose.ui.graphics.i0.h(nVar, (Function1) objU8).then(new x(q1Var, k1Var2, k1Var3, k1Var, f0Var2, g0Var2, function1, yVar)).then(nVar);
    }

    public static f0 b(androidx.compose.animation.core.w1 w1Var, androidx.compose.ui.e eVar, int i2) {
        androidx.compose.ui.g gVar;
        androidx.compose.ui.e eVar2 = androidx.compose.ui.b.o;
        androidx.compose.animation.core.b0 b0VarH = w1Var;
        if ((i2 & 1) != 0) {
            androidx.compose.ui.geometry.c cVar = k2.f2589a;
            b0VarH = androidx.compose.animation.core.c.h(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 400.0f, new androidx.compose.ui.unit.m(4294967297L), 1);
        }
        if ((i2 & 2) != 0) {
            eVar = eVar2;
        }
        if (Intrinsics.e(eVar, androidx.compose.ui.b.f6890m)) {
            gVar = androidx.compose.ui.b.f6881d;
        } else {
            gVar = Intrinsics.e(eVar, eVar2) ? androidx.compose.ui.b.f6883f : androidx.compose.ui.b.f6882e;
        }
        return c(b0VarH, gVar, new Function1<androidx.compose.ui.unit.m, androidx.compose.ui.unit.m>() { // from class: androidx.compose.animation.EnterExitTransitionKt$expandHorizontally$2
            public final /* synthetic */ Function1 b = EnterExitTransitionKt$expandHorizontally$1.b;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                long j2 = ((androidx.compose.ui.unit.m) obj).f8737a;
                EnterExitTransitionKt$expandHorizontally$1.b.invoke(Integer.valueOf((int) (j2 >> 32)));
                Integer num = 0;
                return new androidx.compose.ui.unit.m((((long) ((int) (j2 & 4294967295L))) & 4294967295L) | (((long) num.intValue()) << 32));
            }
        });
    }

    public static final f0 c(androidx.compose.animation.core.b0 b0Var, androidx.compose.ui.g gVar, Function1 function1) {
        return new f0(new x1((h0) null, (v1) null, new t(b0Var, gVar, function1), (r0) null, (LinkedHashMap) null, BaseLinkProcessor.ACTIVITY_RESULT_CODE_MENU));
    }

    public static f0 d(androidx.compose.animation.core.b0 b0Var, int i2) {
        androidx.compose.ui.g gVar;
        androidx.compose.ui.f fVar = androidx.compose.ui.b.f6889l;
        androidx.compose.ui.f fVar2 = androidx.compose.ui.b.f6887j;
        if ((i2 & 1) != 0) {
            androidx.compose.ui.geometry.c cVar = k2.f2589a;
            b0Var = androidx.compose.animation.core.c.h(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 400.0f, new androidx.compose.ui.unit.m(4294967297L), 1);
        }
        androidx.compose.ui.f fVar3 = (i2 & 2) != 0 ? fVar : fVar2;
        if (Intrinsics.e(fVar3, fVar2)) {
            gVar = androidx.compose.ui.b.b;
        } else {
            gVar = Intrinsics.e(fVar3, fVar) ? androidx.compose.ui.b.f6885h : androidx.compose.ui.b.f6882e;
        }
        return c(b0Var, gVar, new Function1<androidx.compose.ui.unit.m, androidx.compose.ui.unit.m>() { // from class: androidx.compose.animation.EnterExitTransitionKt$expandVertically$2
            public final /* synthetic */ Function1 b = EnterExitTransitionKt$expandVertically$1.b;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                long j2 = ((androidx.compose.ui.unit.m) obj).f8737a;
                int i3 = (int) (j2 >> 32);
                EnterExitTransitionKt$expandVertically$1.b.invoke(Integer.valueOf((int) (j2 & 4294967295L)));
                Integer num = 0;
                return new androidx.compose.ui.unit.m((((long) num.intValue()) & 4294967295L) | (((long) i3) << 32));
            }
        });
    }

    public static f0 e(androidx.compose.animation.core.b0 b0Var, int i2) {
        if ((i2 & 1) != 0) {
            b0Var = androidx.compose.animation.core.c.h(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 400.0f, null, 5);
        }
        return new f0(new x1(new h0(b0Var), (v1) null, (t) null, (r0) null, (LinkedHashMap) null, 126));
    }

    public static g0 f(androidx.compose.animation.core.w1 w1Var, int i2) {
        androidx.compose.animation.core.b0 b0VarH = w1Var;
        if ((i2 & 1) != 0) {
            b0VarH = androidx.compose.animation.core.c.h(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 400.0f, null, 5);
        }
        return new g0(new x1(new h0(b0VarH), (v1) null, (t) null, (r0) null, (LinkedHashMap) null, 126));
    }

    public static final f0 g(androidx.compose.animation.core.w1 w1Var, float f2, long j2) {
        return new f0(new x1((h0) null, (v1) null, (t) null, new r0(f2, j2, w1Var), (LinkedHashMap) null, 119));
    }

    public static f0 h(androidx.compose.animation.core.w1 w1Var, long j2, int i2) {
        float f2 = (i2 & 2) != 0 ? in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO : 0.92f;
        if ((i2 & 4) != 0) {
            j2 = androidx.compose.ui.graphics.f1.b;
        }
        return g(w1Var, f2, j2);
    }

    public static final g0 i(float f2, long j2, androidx.compose.animation.core.b0 b0Var) {
        return new g0(new x1((h0) null, (v1) null, (t) null, new r0(f2, j2, b0Var), (LinkedHashMap) null, 119));
    }

    public static g0 j(androidx.compose.animation.core.w1 w1Var, long j2, int i2) {
        int i3 = i2 & 1;
        float f2 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        androidx.compose.animation.core.b0 b0VarH = w1Var;
        if (i3 != 0) {
            b0VarH = androidx.compose.animation.core.c.h(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 400.0f, null, 5);
        }
        if ((i2 & 2) == 0) {
            f2 = 0.7f;
        }
        if ((i2 & 4) != 0) {
            j2 = androidx.compose.ui.graphics.f1.b;
        }
        return i(f2, j2, b0VarH);
    }

    public static g0 k(androidx.compose.animation.core.w1 w1Var, androidx.compose.ui.e eVar, int i2) {
        androidx.compose.ui.g gVar;
        androidx.compose.ui.e eVar2 = androidx.compose.ui.b.o;
        androidx.compose.animation.core.b0 b0VarH = w1Var;
        if ((i2 & 1) != 0) {
            androidx.compose.ui.geometry.c cVar = k2.f2589a;
            b0VarH = androidx.compose.animation.core.c.h(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 400.0f, new androidx.compose.ui.unit.m(4294967297L), 1);
        }
        if ((i2 & 2) != 0) {
            eVar = eVar2;
        }
        if (Intrinsics.e(eVar, androidx.compose.ui.b.f6890m)) {
            gVar = androidx.compose.ui.b.f6881d;
        } else {
            gVar = Intrinsics.e(eVar, eVar2) ? androidx.compose.ui.b.f6883f : androidx.compose.ui.b.f6882e;
        }
        return l(b0VarH, gVar, new Function1<androidx.compose.ui.unit.m, androidx.compose.ui.unit.m>() { // from class: androidx.compose.animation.EnterExitTransitionKt$shrinkHorizontally$2
            public final /* synthetic */ Function1 b = EnterExitTransitionKt$shrinkHorizontally$1.b;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                long j2 = ((androidx.compose.ui.unit.m) obj).f8737a;
                EnterExitTransitionKt$shrinkHorizontally$1.b.invoke(Integer.valueOf((int) (j2 >> 32)));
                Integer num = 0;
                return new androidx.compose.ui.unit.m((((long) ((int) (j2 & 4294967295L))) & 4294967295L) | (((long) num.intValue()) << 32));
            }
        });
    }

    public static final g0 l(androidx.compose.animation.core.b0 b0Var, androidx.compose.ui.g gVar, Function1 function1) {
        return new g0(new x1((h0) null, (v1) null, new t(b0Var, gVar, function1), (r0) null, (LinkedHashMap) null, BaseLinkProcessor.ACTIVITY_RESULT_CODE_MENU));
    }

    public static /* synthetic */ g0 m() {
        androidx.compose.ui.geometry.c cVar = k2.f2589a;
        return l(androidx.compose.animation.core.c.h(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 400.0f, new androidx.compose.ui.unit.m(4294967297L), 1), androidx.compose.ui.b.f6886i, EnterExitTransitionKt$shrinkOut$1.b);
    }

    public static g0 n(androidx.compose.animation.core.w1 w1Var, int i2) {
        androidx.compose.ui.g gVar;
        androidx.compose.ui.f fVar = androidx.compose.ui.b.f6889l;
        androidx.compose.ui.f fVar2 = androidx.compose.ui.b.f6887j;
        androidx.compose.animation.core.b0 b0VarH = w1Var;
        if ((i2 & 1) != 0) {
            androidx.compose.ui.geometry.c cVar = k2.f2589a;
            b0VarH = androidx.compose.animation.core.c.h(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 400.0f, new androidx.compose.ui.unit.m(4294967297L), 1);
        }
        androidx.compose.ui.f fVar3 = (i2 & 2) != 0 ? fVar : fVar2;
        if (Intrinsics.e(fVar3, fVar2)) {
            gVar = androidx.compose.ui.b.b;
        } else {
            gVar = Intrinsics.e(fVar3, fVar) ? androidx.compose.ui.b.f6885h : androidx.compose.ui.b.f6882e;
        }
        return l(b0VarH, gVar, new Function1<androidx.compose.ui.unit.m, androidx.compose.ui.unit.m>() { // from class: androidx.compose.animation.EnterExitTransitionKt$shrinkVertically$2
            public final /* synthetic */ Function1 b = EnterExitTransitionKt$shrinkVertically$1.b;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                long j2 = ((androidx.compose.ui.unit.m) obj).f8737a;
                int i3 = (int) (j2 >> 32);
                EnterExitTransitionKt$shrinkVertically$1.b.invoke(Integer.valueOf((int) (j2 & 4294967295L)));
                Integer num = 0;
                return new androidx.compose.ui.unit.m((((long) num.intValue()) & 4294967295L) | (((long) i3) << 32));
            }
        });
    }

    public static final f0 o(androidx.compose.animation.core.w1 w1Var, final Function1 function1) {
        return new f0(new x1((h0) null, new v1(w1Var, new Function1<androidx.compose.ui.unit.m, androidx.compose.ui.unit.k>() { // from class: androidx.compose.animation.EnterExitTransitionKt$slideInHorizontally$2
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return new androidx.compose.ui.unit.k(((long) ((Number) function1.invoke(Integer.valueOf((int) (((androidx.compose.ui.unit.m) obj).f8737a >> 32)))).intValue()) << 32);
            }
        }), (t) null, (r0) null, (LinkedHashMap) null, 125));
    }

    public static final f0 p(androidx.compose.animation.core.b0 b0Var, final Function1 function1) {
        return new f0(new x1((h0) null, new v1(b0Var, new Function1<androidx.compose.ui.unit.m, androidx.compose.ui.unit.k>() { // from class: androidx.compose.animation.EnterExitTransitionKt$slideInVertically$2
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return new androidx.compose.ui.unit.k(((long) ((Number) function1.invoke(Integer.valueOf((int) (((androidx.compose.ui.unit.m) obj).f8737a & 4294967295L)))).intValue()) & 4294967295L);
            }
        }), (t) null, (r0) null, (LinkedHashMap) null, 125));
    }

    public static /* synthetic */ f0 q(Function1 function1) {
        androidx.compose.ui.geometry.c cVar = k2.f2589a;
        return p(androidx.compose.animation.core.c.h(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 400.0f, new androidx.compose.ui.unit.k(4294967297L), 1), function1);
    }

    public static final g0 r(androidx.compose.animation.core.w1 w1Var, final Function1 function1) {
        return new g0(new x1((h0) null, new v1(w1Var, new Function1<androidx.compose.ui.unit.m, androidx.compose.ui.unit.k>() { // from class: androidx.compose.animation.EnterExitTransitionKt$slideOutHorizontally$2
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return new androidx.compose.ui.unit.k(((long) ((Number) function1.invoke(Integer.valueOf((int) (((androidx.compose.ui.unit.m) obj).f8737a >> 32)))).intValue()) << 32);
            }
        }), (t) null, (r0) null, (LinkedHashMap) null, 125));
    }

    public static final g0 s(androidx.compose.animation.core.b0 b0Var, final Function1 function1) {
        return new g0(new x1((h0) null, new v1(b0Var, new Function1<androidx.compose.ui.unit.m, androidx.compose.ui.unit.k>() { // from class: androidx.compose.animation.EnterExitTransitionKt$slideOutVertically$2
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return new androidx.compose.ui.unit.k(((long) ((Number) function1.invoke(Integer.valueOf((int) (((androidx.compose.ui.unit.m) obj).f8737a & 4294967295L)))).intValue()) & 4294967295L);
            }
        }), (t) null, (r0) null, (LinkedHashMap) null, 125));
    }

    public static /* synthetic */ g0 t(Function1 function1) {
        androidx.compose.ui.geometry.c cVar = k2.f2589a;
        return s(androidx.compose.animation.core.c.h(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 400.0f, new androidx.compose.ui.unit.k(4294967297L), 1), function1);
    }

    public static final f0 u(androidx.compose.animation.core.q1 q1Var, f0 f0Var, androidx.compose.runtime.m mVar, int i2) {
        boolean z = (((i2 & 14) ^ 6) > 4 && ((androidx.compose.runtime.i0) mVar).g(q1Var)) || (i2 & 6) == 4;
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        Object objU = i0Var.U();
        if (z || objU == androidx.compose.runtime.l.f6605a) {
            objU = androidx.compose.runtime.t.p(f0Var);
            i0Var.t0(objU);
        }
        androidx.compose.runtime.h1 h1Var = (androidx.compose.runtime.h1) objU;
        androidx.compose.animation.core.v1 v1Var = q1Var.f2630a;
        w2 w2Var = (w2) q1Var.f2632d;
        if (v1Var.h() == w2Var.getValue() && q1Var.f2630a.h() == EnterExitState.Visible) {
            if (q1Var.g()) {
                h1Var.setValue(f0Var);
            } else {
                h1Var.setValue(f0.b);
            }
        } else if (w2Var.getValue() == EnterExitState.Visible) {
            h1Var.setValue(((f0) h1Var.getValue()).a(f0Var));
        }
        return (f0) h1Var.getValue();
    }

    public static final g0 v(androidx.compose.animation.core.q1 q1Var, g0 g0Var, androidx.compose.runtime.m mVar, int i2) {
        boolean z = (((i2 & 14) ^ 6) > 4 && ((androidx.compose.runtime.i0) mVar).g(q1Var)) || (i2 & 6) == 4;
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        Object objU = i0Var.U();
        if (z || objU == androidx.compose.runtime.l.f6605a) {
            objU = androidx.compose.runtime.t.p(g0Var);
            i0Var.t0(objU);
        }
        androidx.compose.runtime.h1 h1Var = (androidx.compose.runtime.h1) objU;
        androidx.compose.animation.core.v1 v1Var = q1Var.f2630a;
        w2 w2Var = (w2) q1Var.f2632d;
        if (v1Var.h() == w2Var.getValue() && q1Var.f2630a.h() == EnterExitState.Visible) {
            if (q1Var.g()) {
                h1Var.setValue(g0Var);
            } else {
                h1Var.setValue(g0.b);
            }
        } else if (w2Var.getValue() != EnterExitState.Visible) {
            h1Var.setValue(((g0) h1Var.getValue()).a(g0Var));
        }
        return (g0) h1Var.getValue();
    }
}
