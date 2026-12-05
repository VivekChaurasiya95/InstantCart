package androidx.compose.animation;

import androidx.compose.runtime.q2;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes3.dex */
public final class p0 extends androidx.compose.ui.p implements androidx.compose.ui.node.w, androidx.compose.ui.node.o, androidx.compose.ui.modifier.d {
    public g1 o;
    public Function0 p;
    public boolean r;
    public o0 t;
    public final q2 q = androidx.compose.runtime.j.o(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
    public long s = 0;

    public p0(g1 g1Var, Function0 function0) {
        this.o = g1Var;
        this.p = function0;
    }

    @Override // androidx.compose.ui.p
    public final void S0() {
        o0 o0Var = new o0(this, androidx.compose.ui.node.k.h(this).a());
        this.o.f2719h.add(o0Var);
        this.t = o0Var;
    }

    @Override // androidx.compose.ui.p
    public final void T0() {
        o0 o0Var = this.t;
        if (o0Var != null) {
            this.o.f2719h.remove(o0Var);
            androidx.compose.ui.node.k.h(this).b(o0Var.f2821a);
        }
    }

    @Override // androidx.compose.ui.node.o
    public final void c(final androidx.compose.ui.node.h0 h0Var) {
        o0 o0Var = this.t;
        androidx.compose.ui.graphics.layer.b bVar = o0Var != null ? o0Var.f2821a : null;
        if (bVar == null) {
            com.google.gson.internal.c.t("Error: layer never initialized");
            return;
        }
        Function1<androidx.compose.ui.graphics.drawscope.d, Unit> function1 = new Function1<androidx.compose.ui.graphics.drawscope.d, Unit>() { // from class: androidx.compose.animation.RenderInTransitionOverlayNode$draw$1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                h0Var.a();
                return Unit.f87273a;
            }
        };
        long jH = h0Var.f7814a.h();
        h0Var.c((((long) ((int) Float.intBitsToFloat((int) (jH >> 32)))) << 32) | (((long) ((int) Float.intBitsToFloat((int) (jH & 4294967295L)))) & 4294967295L), bVar, function1);
        if (this.r) {
            return;
        }
        com.facebook.appevents.internal.e.o(h0Var, bVar);
    }

    @Override // androidx.compose.ui.node.w
    public final androidx.compose.ui.layout.a1 i(final androidx.compose.ui.layout.b1 b1Var, androidx.compose.ui.layout.y0 y0Var, long j2) {
        final androidx.compose.ui.layout.t1 t1VarR = y0Var.R(j2);
        return b1Var.c0(t1VarR.f7711a, t1VarR.b, kotlin.collections.p0.c(), new Function1<androidx.compose.ui.layout.s1, Unit>() { // from class: androidx.compose.animation.RenderInTransitionOverlayNode$measure$1$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                androidx.compose.ui.layout.s1 s1Var = (androidx.compose.ui.layout.s1) obj;
                if (!b1Var.M()) {
                    p0 p0Var = this;
                    if (((Boolean) ((SharedTransitionScope$renderInSharedTransitionScopeOverlay$1) p0Var.p).invoke()).booleanValue()) {
                        if (s1Var.c() != null) {
                            if (true != p0Var.r) {
                                Function0 function0 = p0Var.o.f2714c;
                                if (function0 != null) {
                                    ((SharedTransitionScopeRootModifierNode$onAttach$1) function0).invoke();
                                }
                                androidx.compose.ui.node.k.f(p0Var);
                                p0Var.r = true;
                            }
                            androidx.compose.ui.layout.c0 c0Var = p0Var.o.f2717f;
                            if (c0Var == null) {
                                com.google.gson.internal.c.t("Error: Uninitialized LayoutCoordinates. Please make sure when using the SharedTransitionScope composable function, the modifier passed to the child content is being used, or use SharedTransitionLayout instead.");
                                return null;
                            }
                            long jD = c0Var.d(androidx.compose.ui.node.k.i(p0Var), 0L);
                            if (!androidx.compose.ui.geometry.b.b(jD, p0Var.s)) {
                                Function0 function1 = p0Var.o.f2714c;
                                if (function1 != null) {
                                    ((SharedTransitionScopeRootModifierNode$onAttach$1) function1).invoke();
                                }
                                androidx.compose.ui.node.k.f(p0Var);
                                p0Var.s = jD;
                            }
                        }
                    } else if (p0Var.r) {
                        Function0 function2 = p0Var.o.f2714c;
                        if (function2 != null) {
                            ((SharedTransitionScopeRootModifierNode$onAttach$1) function2).invoke();
                        }
                        androidx.compose.ui.node.k.f(p0Var);
                        p0Var.r = false;
                    }
                }
                s1Var.f(t1VarR, 0, 0, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                return Unit.f87273a;
            }
        });
    }
}
