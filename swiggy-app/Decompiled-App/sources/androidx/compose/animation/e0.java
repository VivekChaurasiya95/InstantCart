package androidx.compose.animation;

import androidx.compose.runtime.w2;
import androidx.compose.runtime.y2;
import androidx.compose.ui.unit.LayoutDirection;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
public final class e0 extends m0 {
    public androidx.compose.animation.core.q1 o;
    public androidx.compose.animation.core.k1 p;
    public androidx.compose.animation.core.k1 q;
    public androidx.compose.animation.core.k1 r;
    public f0 s;
    public g0 t;
    public Function0 u;
    public y v;
    public long w = -9223372034707292160L;
    public androidx.compose.ui.c x;
    public final Function1 y;
    public final Function1 z;

    public e0(androidx.compose.animation.core.q1 q1Var, androidx.compose.animation.core.k1 k1Var, androidx.compose.animation.core.k1 k1Var2, androidx.compose.animation.core.k1 k1Var3, f0 f0Var, g0 g0Var, Function0 function0, y yVar) {
        this.o = q1Var;
        this.p = k1Var;
        this.q = k1Var2;
        this.r = k1Var3;
        this.s = f0Var;
        this.t = g0Var;
        this.u = function0;
        this.v = yVar;
        androidx.compose.ui.unit.c.b(0, 0, 0, 0, 15);
        this.y = new Function1<androidx.compose.animation.core.l1, androidx.compose.animation.core.b0>() { // from class: androidx.compose.animation.EnterExitTransitionModifierNode$sizeTransitionSpec$1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                androidx.compose.animation.core.l1 l1Var = (androidx.compose.animation.core.l1) obj;
                EnterExitState enterExitState = EnterExitState.PreEnter;
                EnterExitState enterExitState2 = EnterExitState.Visible;
                boolean zC = l1Var.c(enterExitState, enterExitState2);
                Object obj2 = null;
                e0 e0Var = this.b;
                if (zC) {
                    t tVar = e0Var.s.f2709a.f2864c;
                    if (tVar != null) {
                        obj2 = tVar.f2837c;
                    }
                } else if (l1Var.c(enterExitState2, EnterExitState.PostExit)) {
                    t tVar2 = e0Var.t.f2712a.f2864c;
                    if (tVar2 != null) {
                        obj2 = tVar2.f2837c;
                    }
                } else {
                    obj2 = c0.f2382d;
                }
                return obj2 == null ? c0.f2382d : obj2;
            }
        };
        this.z = new Function1<androidx.compose.animation.core.l1, androidx.compose.animation.core.b0>() { // from class: androidx.compose.animation.EnterExitTransitionModifierNode$slideSpec$1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                androidx.compose.animation.core.l1 l1Var = (androidx.compose.animation.core.l1) obj;
                EnterExitState enterExitState = EnterExitState.PreEnter;
                EnterExitState enterExitState2 = EnterExitState.Visible;
                boolean zC = l1Var.c(enterExitState, enterExitState2);
                e0 e0Var = this.b;
                if (zC) {
                    v1 v1Var = e0Var.s.f2709a.b;
                    return v1Var != null ? v1Var.b : c0.f2381c;
                }
                if (!l1Var.c(enterExitState2, EnterExitState.PostExit)) {
                    return c0.f2381c;
                }
                v1 v1Var2 = e0Var.t.f2712a.b;
                return v1Var2 != null ? v1Var2.b : c0.f2381c;
            }
        };
    }

    @Override // androidx.compose.ui.p
    public final void S0() {
        this.w = -9223372034707292160L;
    }

    public final androidx.compose.ui.c a1() {
        if (this.o.f().c(EnterExitState.PreEnter, EnterExitState.Visible)) {
            t tVar = this.s.f2709a.f2864c;
            if (tVar != null) {
                return tVar.f2836a;
            }
            t tVar2 = this.t.f2712a.f2864c;
            if (tVar2 != null) {
                return tVar2.f2836a;
            }
            return null;
        }
        t tVar3 = this.t.f2712a.f2864c;
        if (tVar3 != null) {
            return tVar3.f2836a;
        }
        t tVar4 = this.s.f2709a.f2864c;
        if (tVar4 != null) {
            return tVar4.f2836a;
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:32:0x00bd  */
    @Override // androidx.compose.ui.node.w
    public final androidx.compose.ui.layout.a1 i(androidx.compose.ui.layout.b1 b1Var, androidx.compose.ui.layout.y0 y0Var, long j2) {
        final androidx.compose.ui.graphics.f1 f1Var;
        final androidx.compose.animation.core.j1 j1VarA;
        final long j3;
        long j4;
        androidx.compose.animation.core.j1 j1VarA2 = null;
        if (this.o.f2630a.h() == ((w2) this.o.f2632d).getValue()) {
            this.x = null;
        } else if (this.x == null) {
            androidx.compose.ui.c cVarA1 = a1();
            if (cVarA1 == null) {
                cVarA1 = androidx.compose.ui.b.f6879a;
            }
            this.x = cVarA1;
        }
        if (b1Var.M()) {
            final androidx.compose.ui.layout.t1 t1VarR = y0Var.R(j2);
            long j5 = (((long) t1VarR.f7711a) << 32) | (((long) t1VarR.b) & 4294967295L);
            this.w = j5;
            return b1Var.c0((int) (j5 >> 32), (int) (j5 & 4294967295L), kotlin.collections.p0.c(), new Function1<androidx.compose.ui.layout.s1, Unit>() { // from class: androidx.compose.animation.EnterExitTransitionModifierNode$measure$1
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    ((androidx.compose.ui.layout.s1) obj).f(t1VarR, 0, 0, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                    return Unit.f87273a;
                }
            });
        }
        if (!((Boolean) this.u.invoke()).booleanValue()) {
            final androidx.compose.ui.layout.t1 t1VarR2 = y0Var.R(j2);
            return b1Var.c0(t1VarR2.f7711a, t1VarR2.b, kotlin.collections.p0.c(), new Function1<androidx.compose.ui.layout.s1, Unit>() { // from class: androidx.compose.animation.EnterExitTransitionModifierNode$measure$3$1
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    ((androidx.compose.ui.layout.s1) obj).f(t1VarR2, 0, 0, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                    return Unit.f87273a;
                }
            });
        }
        y yVar = this.v;
        androidx.compose.animation.core.k1 k1Var = yVar.f2868a;
        androidx.compose.animation.core.k1 k1Var2 = yVar.b;
        androidx.compose.animation.core.q1 q1Var = yVar.f2869c;
        final f0 f0Var = yVar.f2870d;
        x1 x1Var = f0Var.f2709a;
        final g0 g0Var = yVar.f2871e;
        androidx.compose.animation.core.k1 k1Var3 = yVar.f2872f;
        final androidx.compose.animation.core.j1 j1VarA3 = k1Var != null ? k1Var.a(new Function1<androidx.compose.animation.core.l1, androidx.compose.animation.core.b0>() { // from class: androidx.compose.animation.EnterExitTransitionKt$createGraphicsLayerBlock$1$1$alpha$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                androidx.compose.animation.core.b0 b0Var;
                androidx.compose.animation.core.b0 b0Var2;
                androidx.compose.animation.core.l1 l1Var = (androidx.compose.animation.core.l1) obj;
                EnterExitState enterExitState = EnterExitState.PreEnter;
                EnterExitState enterExitState2 = EnterExitState.Visible;
                if (l1Var.c(enterExitState, enterExitState2)) {
                    h0 h0Var = f0Var.f2709a.f2863a;
                    return (h0Var == null || (b0Var2 = h0Var.f2795a) == null) ? c0.b : b0Var2;
                }
                if (!l1Var.c(enterExitState2, EnterExitState.PostExit)) {
                    return c0.b;
                }
                h0 h0Var2 = g0Var.f2712a.f2863a;
                return (h0Var2 == null || (b0Var = h0Var2.f2795a) == null) ? c0.b : b0Var;
            }
        }, new Function1<EnterExitState, Float>() { // from class: androidx.compose.animation.EnterExitTransitionKt$createGraphicsLayerBlock$1$1$alpha$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            /* JADX WARN: Code duplicated, block: B:10:0x001e  */
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = z.f2885a[((EnterExitState) obj).ordinal()];
                float f2 = 1.0f;
                if (i2 != 1) {
                    if (i2 != 2) {
                        if (i2 != 3) {
                            androidx.work.impl.model.p.j();
                            return null;
                        }
                        if (g0Var.f2712a.f2863a != null) {
                            f2 = 0.0f;
                        }
                    } else if (f0Var.f2709a.f2863a != null) {
                        f2 = 0.0f;
                    }
                }
                return Float.valueOf(f2);
            }
        }) : null;
        final androidx.compose.animation.core.j1 j1VarA4 = k1Var2 != null ? k1Var2.a(new Function1<androidx.compose.animation.core.l1, androidx.compose.animation.core.b0>() { // from class: androidx.compose.animation.EnterExitTransitionKt$createGraphicsLayerBlock$1$1$scale$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                androidx.compose.animation.core.b0 b0Var;
                androidx.compose.animation.core.b0 b0Var2;
                androidx.compose.animation.core.l1 l1Var = (androidx.compose.animation.core.l1) obj;
                EnterExitState enterExitState = EnterExitState.PreEnter;
                EnterExitState enterExitState2 = EnterExitState.Visible;
                if (l1Var.c(enterExitState, enterExitState2)) {
                    r0 r0Var = f0Var.f2709a.f2865d;
                    return (r0Var == null || (b0Var2 = r0Var.f2833c) == null) ? c0.b : b0Var2;
                }
                if (!l1Var.c(enterExitState2, EnterExitState.PostExit)) {
                    return c0.b;
                }
                r0 r0Var2 = g0Var.f2712a.f2865d;
                return (r0Var2 == null || (b0Var = r0Var2.f2833c) == null) ? c0.b : b0Var;
            }
        }, new Function1<EnterExitState, Float>() { // from class: androidx.compose.animation.EnterExitTransitionKt$createGraphicsLayerBlock$1$1$scale$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = a0.f2373a[((EnterExitState) obj).ordinal()];
                float f2 = 1.0f;
                if (i2 != 1) {
                    if (i2 == 2) {
                        r0 r0Var = f0Var.f2709a.f2865d;
                        if (r0Var != null) {
                            f2 = r0Var.f2832a;
                        }
                    } else {
                        if (i2 != 3) {
                            androidx.work.impl.model.p.j();
                            return null;
                        }
                        r0 r0Var2 = g0Var.f2712a.f2865d;
                        if (r0Var2 != null) {
                            f2 = r0Var2.f2832a;
                        }
                    }
                }
                return Float.valueOf(f2);
            }
        }) : null;
        if (q1Var.f2630a.h() == EnterExitState.PreEnter) {
            r0 r0Var = x1Var.f2865d;
            if (r0Var != null) {
                f1Var = new androidx.compose.ui.graphics.f1(r0Var.b);
            } else {
                r0 r0Var2 = g0Var.f2712a.f2865d;
                if (r0Var2 != null) {
                    f1Var = new androidx.compose.ui.graphics.f1(r0Var2.b);
                } else {
                    f1Var = null;
                }
            }
        } else {
            r0 r0Var3 = g0Var.f2712a.f2865d;
            if (r0Var3 != null) {
                f1Var = new androidx.compose.ui.graphics.f1(r0Var3.b);
            } else {
                r0 r0Var4 = x1Var.f2865d;
                if (r0Var4 != null) {
                    f1Var = new androidx.compose.ui.graphics.f1(r0Var4.b);
                } else {
                    f1Var = null;
                }
            }
        }
        if (k1Var3 != null) {
            j1VarA = k1Var3.a(EnterExitTransitionKt$createGraphicsLayerBlock$1$1$transformOrigin$1.b, new Function1<EnterExitState, androidx.compose.ui.graphics.f1>() { // from class: androidx.compose.animation.EnterExitTransitionKt$createGraphicsLayerBlock$1$1$transformOrigin$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    androidx.compose.ui.graphics.f1 f1Var2;
                    x1 x1Var2 = f0Var.f2709a;
                    int i2 = b0.f2376a[((EnterExitState) obj).ordinal()];
                    if (i2 != 1) {
                        f1Var2 = null;
                        g0 g0Var2 = g0Var;
                        if (i2 == 2) {
                            r0 r0Var5 = x1Var2.f2865d;
                            if (r0Var5 != null) {
                                f1Var2 = new androidx.compose.ui.graphics.f1(r0Var5.b);
                            } else {
                                r0 r0Var6 = g0Var2.f2712a.f2865d;
                                if (r0Var6 != null) {
                                    f1Var2 = new androidx.compose.ui.graphics.f1(r0Var6.b);
                                }
                            }
                        } else {
                            if (i2 != 3) {
                                androidx.work.impl.model.p.j();
                                return null;
                            }
                            r0 r0Var7 = g0Var2.f2712a.f2865d;
                            if (r0Var7 != null) {
                                f1Var2 = new androidx.compose.ui.graphics.f1(r0Var7.b);
                            } else {
                                r0 r0Var8 = x1Var2.f2865d;
                                if (r0Var8 != null) {
                                    f1Var2 = new androidx.compose.ui.graphics.f1(r0Var8.b);
                                }
                            }
                        }
                    } else {
                        f1Var2 = f1Var;
                    }
                    return new androidx.compose.ui.graphics.f1(f1Var2 != null ? f1Var2.f7100a : androidx.compose.ui.graphics.f1.b);
                }
            });
        } else {
            j1VarA = null;
        }
        final Function1<androidx.compose.ui.graphics.w0, Unit> function1 = new Function1<androidx.compose.ui.graphics.w0, Unit>() { // from class: androidx.compose.animation.EnterExitTransitionKt$createGraphicsLayerBlock$1$1$block$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                androidx.compose.ui.graphics.w0 w0Var = (androidx.compose.ui.graphics.w0) obj;
                y2 y2Var = j1VarA3;
                w0Var.b(y2Var != null ? ((Number) y2Var.getValue()).floatValue() : 1.0f);
                y2 y2Var2 = j1VarA4;
                w0Var.o(y2Var2 != null ? ((Number) y2Var2.getValue()).floatValue() : 1.0f);
                w0Var.t(y2Var2 != null ? ((Number) y2Var2.getValue()).floatValue() : 1.0f);
                y2 y2Var3 = j1VarA;
                w0Var.D(y2Var3 != null ? ((androidx.compose.ui.graphics.f1) y2Var3.getValue()).f7100a : androidx.compose.ui.graphics.f1.b);
                return Unit.f87273a;
            }
        };
        final androidx.compose.ui.layout.t1 t1VarR3 = y0Var.R(j2);
        long j6 = (((long) t1VarR3.f7711a) << 32) | (((long) t1VarR3.b) & 4294967295L);
        final long j7 = o.k(this.w) ? this.w : j6;
        androidx.compose.animation.core.k1 k1Var4 = this.p;
        if (k1Var4 != null) {
            j1VarA2 = k1Var4.a(this.y, new Function1<EnterExitState, androidx.compose.ui.unit.m>() { // from class: androidx.compose.animation.EnterExitTransitionModifierNode$measure$animSize$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    int i2 = d0.f2702a[((EnterExitState) obj).ordinal()];
                    long j8 = j7;
                    if (i2 != 1) {
                        e0 e0Var = this.b;
                        if (i2 == 2) {
                            t tVar = e0Var.s.f2709a.f2864c;
                            if (tVar != null) {
                                j8 = ((androidx.compose.ui.unit.m) tVar.b.invoke(new androidx.compose.ui.unit.m(j8))).f8737a;
                            }
                        } else {
                            if (i2 != 3) {
                                androidx.work.impl.model.p.j();
                                return null;
                            }
                            t tVar2 = e0Var.t.f2712a.f2864c;
                            if (tVar2 != null) {
                                j8 = ((androidx.compose.ui.unit.m) tVar2.b.invoke(new androidx.compose.ui.unit.m(j8))).f8737a;
                            }
                        }
                    }
                    return new androidx.compose.ui.unit.m(j8);
                }
            });
        }
        if (j1VarA2 != null) {
            j6 = ((androidx.compose.ui.unit.m) j1VarA2.getValue()).f8737a;
        }
        long jD = androidx.compose.ui.unit.c.d(j2, j6);
        androidx.compose.animation.core.k1 k1Var5 = this.q;
        long jA = 0;
        if (k1Var5 != null) {
            j3 = ((androidx.compose.ui.unit.k) k1Var5.a(EnterExitTransitionModifierNode$measure$offsetDelta$1.b, new Function1<EnterExitState, androidx.compose.ui.unit.k>() { // from class: androidx.compose.animation.EnterExitTransitionModifierNode$measure$offsetDelta$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                /* JADX WARN: Code duplicated, block: B:22:0x006a  */
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    long jC;
                    int i2;
                    EnterExitState enterExitState = (EnterExitState) obj;
                    e0 e0Var = this.b;
                    if (e0Var.x == null || e0Var.a1() == null || Intrinsics.e(e0Var.x, e0Var.a1()) || (i2 = d0.f2702a[enterExitState.ordinal()]) == 1 || i2 == 2) {
                        jC = 0;
                    } else {
                        if (i2 != 3) {
                            androidx.work.impl.model.p.j();
                            return null;
                        }
                        t tVar = e0Var.t.f2712a.f2864c;
                        if (tVar != null) {
                            Function1 function2 = tVar.b;
                            long j8 = j7;
                            long j9 = ((androidx.compose.ui.unit.m) function2.invoke(new androidx.compose.ui.unit.m(j8))).f8737a;
                            androidx.compose.ui.c cVarA2 = e0Var.a1();
                            cVarA2.getClass();
                            LayoutDirection layoutDirection = LayoutDirection.Ltr;
                            long jA2 = ((androidx.compose.ui.g) cVarA2).a(j8, j9, layoutDirection);
                            androidx.compose.ui.c cVar = e0Var.x;
                            cVar.getClass();
                            jC = androidx.compose.ui.unit.k.c(jA2, cVar.a(j8, j9, layoutDirection));
                        } else {
                            jC = 0;
                        }
                    }
                    return new androidx.compose.ui.unit.k(jC);
                }
            }).getValue()).f8732a;
        } else {
            j3 = 0;
        }
        androidx.compose.animation.core.k1 k1Var6 = this.r;
        if (k1Var6 != null) {
            j4 = ((androidx.compose.ui.unit.k) k1Var6.a(this.z, new Function1<EnterExitState, androidx.compose.ui.unit.k>() { // from class: androidx.compose.animation.EnterExitTransitionModifierNode$measure$slideOffset$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    EnterExitState enterExitState = (EnterExitState) obj;
                    e0 e0Var = this.b;
                    v1 v1Var = e0Var.s.f2709a.b;
                    long j8 = j7;
                    long j9 = 0;
                    long j10 = v1Var != null ? ((androidx.compose.ui.unit.k) v1Var.f2844a.invoke(new androidx.compose.ui.unit.m(j8))).f8732a : 0L;
                    v1 v1Var2 = e0Var.t.f2712a.b;
                    long j11 = v1Var2 != null ? ((androidx.compose.ui.unit.k) v1Var2.f2844a.invoke(new androidx.compose.ui.unit.m(j8))).f8732a : 0L;
                    int i2 = d0.f2702a[enterExitState.ordinal()];
                    if (i2 != 1) {
                        if (i2 == 2) {
                            j9 = j10;
                        } else {
                            if (i2 != 3) {
                                androidx.work.impl.model.p.j();
                                return null;
                            }
                            j9 = j11;
                        }
                    }
                    return new androidx.compose.ui.unit.k(j9);
                }
            }).getValue()).f8732a;
        } else {
            j4 = 0;
        }
        androidx.compose.ui.c cVar = this.x;
        if (cVar != null) {
            jA = cVar.a(j7, jD, LayoutDirection.Ltr);
        }
        final long jD2 = androidx.compose.ui.unit.k.d(jA, j4);
        return b1Var.c0((int) (jD >> 32), (int) (jD & 4294967295L), kotlin.collections.p0.c(), new Function1<androidx.compose.ui.layout.s1, Unit>() { // from class: androidx.compose.animation.EnterExitTransitionModifierNode$measure$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                long j8 = jD2;
                long j9 = j3;
                ((androidx.compose.ui.layout.s1) obj).x(t1VarR3, ((int) (j8 >> 32)) + ((int) (j9 >> 32)), ((int) (j8 & 4294967295L)) + ((int) (j9 & 4294967295L)), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, function1);
                return Unit.f87273a;
            }
        });
    }
}
