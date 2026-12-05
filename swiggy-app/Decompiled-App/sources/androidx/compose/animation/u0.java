package androidx.compose.animation;

import androidx.compose.runtime.w2;
import androidx.compose.ui.node.y1;
import androidx.core.view.d2;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
public final class u0 extends androidx.compose.ui.p implements androidx.compose.ui.layout.f, androidx.compose.ui.node.o, androidx.compose.ui.modifier.d, androidx.compose.ui.node.j1, androidx.compose.ui.node.h {
    public androidx.compose.ui.geometry.c o;
    public boolean p;
    public y0 q;
    public androidx.compose.ui.graphics.layer.b r;
    public final androidx.compose.ui.modifier.f s;

    public u0(y0 y0Var) {
        this.q = y0Var;
        this.r = (androidx.compose.ui.graphics.layer.b) ((w2) y0Var.f2884m).getValue();
        androidx.compose.ui.modifier.f fVar = new androidx.compose.ui.modifier.f(w0.f2846a);
        ((w2) fVar.f7740d).setValue(y0Var);
        this.s = fVar;
    }

    @Override // androidx.compose.ui.modifier.d
    public final in.swiggy.android.widget.rxcards.viewmodels.rig.o J() {
        return this.s;
    }

    @Override // androidx.compose.ui.node.j1
    public final void Q() {
        this.q.e().e();
        androidx.compose.ui.node.c0.g(this, this.q.e().f2862i);
    }

    @Override // androidx.compose.ui.p
    public final void S0() {
        androidx.compose.ui.node.c0.g(this, this.q.e().f2862i);
        d1();
        ((w2) this.q.f2873a).setValue(Boolean.TRUE);
    }

    @Override // androidx.compose.ui.p
    public final void T0() {
        androidx.compose.ui.layout.c0 c0Var = this.q.e().b.f2717f;
        if (c0Var != null) {
            this.o = (c0Var.f() && this.p) ? kotlin.jvm.internal.u.a(androidx.compose.ui.geometry.b.f(androidx.compose.ui.node.k.i(this).e0(0L), c0Var.e0(0L)), com.facebook.appevents.cloudbridge.c.g0(androidx.compose.ui.node.k.i(this).f7712c)) : null;
        }
        c1(null);
        y0 y0Var = this.q;
        y0Var.f2882k = null;
        y0Var.f2883l = null;
        ((w2) y0Var.f2873a).setValue(Boolean.FALSE);
        this.p = false;
    }

    @Override // androidx.compose.ui.p
    public final void U0() {
        this.o = null;
        androidx.compose.ui.graphics.layer.b bVar = this.r;
        if (bVar != null) {
            androidx.compose.ui.node.k.h(this).b(bVar);
        }
        c1(androidx.compose.ui.node.k.h(this).a());
    }

    public final androidx.compose.ui.layout.a1 a1(androidx.compose.ui.layout.g gVar, androidx.compose.ui.layout.y0 y0Var, long j2) {
        long jA;
        androidx.compose.ui.geometry.c cVarC = this.q.d().c();
        if (cVarC == null) {
            n1 n1Var = this.q.e().f2856c;
            n1Var.c();
            cVarC = n1Var.a().f((x0) n1Var.f2815c);
        }
        if (cVarC != null) {
            long jV = com.facebook.appevents.cloudbridge.c.V(cVarC.c());
            int i2 = (int) (jV >> 32);
            int i3 = (int) (jV & 4294967295L);
            if (i2 == Integer.MAX_VALUE || i3 == Integer.MAX_VALUE) {
                StringBuilder sb = new StringBuilder("Error: Infinite width/height is invalid. animated bounds: ");
                sb.append(this.q.d().c());
                d2.m(sb, ", current bounds: ", this.q.e().f2856c.a().c());
                return null;
            }
            if (i2 < 0) {
                i2 = 0;
            }
            if (i3 < 0) {
                i3 = 0;
            }
            if (!((i3 >= 0) & (i2 >= 0))) {
                androidx.compose.ui.unit.j.a("width and height must be >= 0");
            }
            j2 = androidx.compose.ui.unit.c.h(i2, i2, i3, i3);
        }
        final androidx.compose.ui.layout.t1 t1VarR = y0Var.R(j2);
        if (this.q.e().f2856c.a().d()) {
            jA = ((d1) ((w2) this.q.f2877f).getValue()).a(this.q.e().b.f2713a.b(androidx.compose.ui.node.k.i(this)).g(), (((long) t1VarR.f7711a) << 32) | (((long) t1VarR.b) & 4294967295L));
        } else {
            jA = (((long) t1VarR.b) & 4294967295L) | (((long) t1VarR.f7711a) << 32);
        }
        return gVar.c0((int) (jA >> 32), (int) (jA & 4294967295L), kotlin.collections.p0.c(), new Function1<androidx.compose.ui.layout.s1, Unit>() { // from class: androidx.compose.animation.SharedBoundsNode$approachPlace$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                long j3;
                androidx.compose.ui.geometry.c cVarA;
                long jD;
                androidx.compose.ui.layout.s1 s1Var = (androidx.compose.ui.layout.s1) obj;
                u0 u0Var = this.b;
                u0Var.p = true;
                androidx.compose.ui.geometry.b bVar = null;
                u0Var.o = null;
                l1 l1VarA = u0Var.q.e().f2856c.a();
                boolean zJ = u0Var.q.j();
                androidx.compose.ui.layout.t1 t1Var = t1VarR;
                if (zJ && l1VarA.d()) {
                    androidx.appcompat.view.f fVarE = l1VarA.e();
                    if (fVarE == null) {
                        kotlinx.io.a.x(l1VarA, "Match State is configured, but target data is null. State = ");
                        return null;
                    }
                    androidx.compose.ui.geometry.c cVarC2 = l1VarA.c();
                    if (cVarC2 == null) {
                        kotlinx.io.a.x(l1VarA, "Match State is configured, but current bounds is null. State = ");
                        return null;
                    }
                    long jT = 0;
                    if (u0Var.q.e().b.c()) {
                        androidx.compose.ui.layout.c0 c0VarC = s1Var.c();
                        if (c0VarC == null) {
                            s1Var.f(t1Var, 0, 0, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                        } else {
                            boolean zB = u0Var.q.e().f2856c.a().b();
                            androidx.compose.ui.layout.c0 c0Var = u0Var.q.e().b.f2717f;
                            if (c0Var == null) {
                                com.google.gson.internal.c.t("Error: Uninitialized LayoutCoordinates. Please make sure when using the SharedTransitionScope composable function, the modifier passed to the child content is being used, or use SharedTransitionLayout instead.");
                                return null;
                            }
                            long jD2 = c0Var.d(c0VarC, 0L);
                            f.g(fVarE);
                            y0 y0Var2 = u0Var.q;
                            if (zB) {
                                y0Var2.d().a(cVarC2, f.g(fVarE), null);
                            } else {
                                y0Var2.d().a(cVarC2, f.g(fVarE), new t0(0));
                            }
                            androidx.compose.ui.geometry.c cVarC3 = u0Var.q.d().c();
                            if (cVarC3 != null) {
                                bVar = new androidx.compose.ui.geometry.b(androidx.compose.ui.geometry.b.g(androidx.compose.ui.geometry.b.f(cVarC3.d(), ((androidx.compose.ui.geometry.b) ((w2) ((androidx.compose.runtime.h1) fVarE.f369c)).getValue()).f6991a), ((androidx.compose.ui.geometry.b) ((w2) ((androidx.compose.runtime.h1) fVarE.f371e)).getValue()).f6991a));
                            }
                            if (u0Var.q.d().b() || !zB) {
                                long j4 = bVar != null ? bVar.f6991a : jD2;
                                if (bVar == null) {
                                    j3 = jD2;
                                    cVarA = kotlin.jvm.internal.u.a(j3, com.facebook.appevents.cloudbridge.c.g0(c0VarC.g()));
                                } else {
                                    j3 = jD2;
                                    cVarA = kotlin.jvm.internal.u.a(bVar.f6991a, cVarC3.c());
                                }
                                u0Var.q.e().f2856c.a().i(cVarA);
                                jD = j4;
                            } else {
                                jD = bVar != null ? bVar.f6991a : cVarC2.d();
                                j3 = jD2;
                            }
                            long jF = androidx.compose.ui.geometry.b.f(jD, j3);
                            s1Var.f(t1Var, Math.round(Float.intBitsToFloat((int) (jF >> 32))), Math.round(Float.intBitsToFloat((int) (jF & 4294967295L))), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                        }
                    } else if (u0Var.q.d().b()) {
                        s1Var.f(t1Var, 0, 0, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                    } else {
                        androidx.compose.ui.layout.c0 c0VarC2 = s1Var.c();
                        if (c0VarC2 != null) {
                            androidx.compose.ui.layout.c0 c0Var2 = u0Var.q.e().b.f2717f;
                            if (c0Var2 == null) {
                                com.google.gson.internal.c.t("Error: Uninitialized LayoutCoordinates. Please make sure when using the SharedTransitionScope composable function, the modifier passed to the child content is being used, or use SharedTransitionLayout instead.");
                                return null;
                            }
                            jT = com.facebook.appevents.c.T(androidx.compose.ui.geometry.b.f(cVarC2.d(), c0Var2.d(c0VarC2, 0L)));
                        }
                        s1Var.f(t1Var, (int) (jT >> 32), (int) (jT & 4294967295L), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                    }
                } else {
                    s1Var.f(t1Var, 0, 0, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                }
                return Unit.f87273a;
            }
        });
    }

    public final boolean b1() {
        return this.q.j() && this.q.e().a() && this.q.e().b.c();
    }

    @Override // androidx.compose.ui.node.o
    public final void c(final androidx.compose.ui.node.h0 h0Var) {
        final x0 x0VarE = this.q.e();
        final androidx.compose.ui.geometry.c cVarC = x0VarE.f2856c.a().c();
        y0 y0Var = this.q;
        androidx.compose.ui.graphics.l lVar = null;
        if (y0Var.i() && cVarC != null) {
            h1 h1Var = (h1) ((w2) this.q.f2879h).getValue();
            e1 e1Var = (e1) ((w2) this.q.f2880i).getValue();
            h0Var.getLayoutDirection();
            androidx.compose.ui.unit.d dVar = androidx.compose.ui.node.k.j(this).z;
            h1Var.getClass();
            y0 y0Var2 = (y0) ((w2) e1Var.f2708c).getValue();
            if (y0Var2 == null) {
                com.google.gson.internal.c.t("Error: SharedContentState has not been added to a sharedElement/sharedBoundsmodifier yet. Therefore the internal state has not been initialized.");
                return;
            }
            y0 y0Var3 = y0Var2.f2882k;
            e1 e1Var2 = y0Var3 != null ? (e1) ((w2) y0Var3.f2880i).getValue() : null;
            if (e1Var2 != null) {
                y0 y0Var4 = (y0) ((w2) e1Var2.f2708c).getValue();
                if (y0Var4 == null) {
                    com.google.gson.internal.c.t("Error: SharedContentState has not been added to a sharedElement/sharedBoundsmodifier yet. Therefore the internal state has not been initialized.");
                    return;
                }
                lVar = y0Var4.f2881j;
            }
        }
        y0Var.f2881j = lVar;
        androidx.compose.ui.graphics.layer.b bVar = (androidx.compose.ui.graphics.layer.b) ((w2) this.q.f2884m).getValue();
        if (bVar == null) {
            StringBuilder sb = new StringBuilder("Error: Layer is null when accessed for shared bounds/element : ");
            sb.append(x0VarE.f2855a);
            boolean zB = this.q.d().b();
            boolean z = this.n;
            sb.append(",target: ");
            sb.append(zB);
            sb.append(", is attached: ");
            sb.append(z);
            throw new IllegalArgumentException(sb.toString().toString());
        }
        Function1<androidx.compose.ui.graphics.drawscope.d, Unit> function1 = new Function1<androidx.compose.ui.graphics.drawscope.d, Unit>(cVarC, x0VarE) { // from class: androidx.compose.animation.SharedBoundsNode$draw$2
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                this.b.a();
                return Unit.f87273a;
            }
        };
        long jH = h0Var.f7814a.h();
        h0Var.c((((long) ((int) Float.intBitsToFloat((int) (jH & 4294967295L)))) & 4294967295L) | (((long) ((int) Float.intBitsToFloat((int) (jH >> 32)))) << 32), bVar, function1);
        y0 y0Var5 = this.q;
        if (!y0Var5.e().f2856c.a().d() || (!y0Var5.i() && y0Var5.h())) {
            com.facebook.appevents.internal.e.o(h0Var, bVar);
        }
    }

    public final void c1(androidx.compose.ui.graphics.layer.b bVar) {
        if (bVar == null) {
            androidx.compose.ui.graphics.layer.b bVar2 = this.r;
            if (bVar2 != null) {
                androidx.compose.ui.node.k.h(this).b(bVar2);
            }
        } else {
            ((w2) this.q.f2884m).setValue(bVar);
        }
        this.r = bVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v10 */
    /* JADX WARN: Type inference failed for: r5v11, types: [androidx.compose.ui.p] */
    /* JADX WARN: Type inference failed for: r5v12, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r5v13 */
    /* JADX WARN: Type inference failed for: r5v14 */
    /* JADX WARN: Type inference failed for: r5v15 */
    /* JADX WARN: Type inference failed for: r5v16 */
    /* JADX WARN: Type inference failed for: r5v17 */
    /* JADX WARN: Type inference failed for: r5v18 */
    /* JADX WARN: Type inference failed for: r5v7 */
    /* JADX WARN: Type inference failed for: r5v8, types: [androidx.compose.ui.p] */
    /* JADX WARN: Type inference failed for: r7v0 */
    /* JADX WARN: Type inference failed for: r7v1 */
    /* JADX WARN: Type inference failed for: r7v10 */
    /* JADX WARN: Type inference failed for: r7v11 */
    /* JADX WARN: Type inference failed for: r7v2 */
    /* JADX WARN: Type inference failed for: r7v3, types: [androidx.compose.runtime.collection.c] */
    /* JADX WARN: Type inference failed for: r7v4 */
    /* JADX WARN: Type inference failed for: r7v5 */
    /* JADX WARN: Type inference failed for: r7v6, types: [androidx.compose.runtime.collection.c] */
    /* JADX WARN: Type inference failed for: r7v8 */
    /* JADX WARN: Type inference failed for: r7v9 */
    /* JADX WARN: Type inference failed for: r8v6 */
    public final void d1() {
        Object objInvoke;
        androidx.compose.ui.node.c1 c1Var;
        androidx.compose.ui.modifier.e eVar = w0.f2846a;
        y0 y0Var = this.q;
        androidx.compose.ui.modifier.a aVar = androidx.compose.ui.modifier.a.f7737c;
        androidx.compose.ui.modifier.f fVar = this.s;
        if (fVar == aVar) {
            androidx.compose.ui.internal.a.a("In order to provide locals you must override providedValues: ModifierLocalMap");
        }
        if (!fVar.t(eVar)) {
            androidx.compose.ui.internal.a.a("Any provided key must be initially provided in the overridden providedValues: ModifierLocalMap property. Key " + eVar + " was not found.");
        }
        if (eVar != fVar.f7739c) {
            androidx.compose.ui.internal.a.c("Check failed.");
        }
        ((w2) fVar.f7740d).setValue(y0Var);
        y0 y0Var2 = this.q;
        if (!this.f7911a.n) {
            androidx.compose.ui.internal.a.a("ModifierLocal accessed from an unattached node");
        }
        if (!this.f7911a.n) {
            androidx.compose.ui.internal.a.c("visitAncestors called on an unattached node");
        }
        androidx.compose.ui.p pVar = this.f7911a.f7914e;
        androidx.compose.ui.node.f0 f0VarJ = androidx.compose.ui.node.k.j(this);
        while (f0VarJ != null) {
            if ((((androidx.compose.ui.p) f0VarJ.G.f7783g).f7913d & 32) != 0) {
                while (pVar != null) {
                    if ((pVar.f7912c & 32) != 0) {
                        ?? C = pVar;
                        ?? cVar = 0;
                        while (C != 0) {
                            if (C instanceof androidx.compose.ui.modifier.d) {
                                androidx.compose.ui.modifier.d dVar = (androidx.compose.ui.modifier.d) C;
                                if (dVar.J().t(eVar)) {
                                    objInvoke = dVar.J().A(eVar);
                                    y0Var2.f2882k = (y0) objInvoke;
                                    c1(androidx.compose.ui.node.k.h(this).a());
                                    this.p = false;
                                    this.q.f2883l = this;
                                }
                            } else if ((C.f7912c & 32) != 0 && (C instanceof androidx.compose.ui.node.j)) {
                                androidx.compose.ui.p pVar2 = ((androidx.compose.ui.node.j) C).p;
                                int i2 = 0;
                                C = C;
                                cVar = cVar;
                                while (pVar2 != null) {
                                    if ((pVar2.f7912c & 32) != 0) {
                                        i2++;
                                        cVar = cVar;
                                        if (i2 == 1) {
                                            C = pVar2;
                                        } else {
                                            if (cVar == 0) {
                                                cVar = new androidx.compose.runtime.collection.c(new androidx.compose.ui.p[16]);
                                            }
                                            if (C != 0) {
                                                cVar.b(C);
                                                C = 0;
                                            }
                                            cVar.b(pVar2);
                                        }
                                    }
                                    pVar2 = pVar2.f7915f;
                                    C = C;
                                    cVar = cVar;
                                }
                                if (i2 == 1) {
                                }
                            }
                            C = androidx.compose.ui.node.k.c(cVar);
                        }
                    }
                    pVar = pVar.f7914e;
                }
            }
            f0VarJ = f0VarJ.v();
            pVar = (f0VarJ == null || (c1Var = f0VarJ.G) == null) ? null : (y1) c1Var.f7782f;
        }
        objInvoke = ((Function0) eVar.f7738a).invoke();
        y0Var2.f2882k = (y0) objInvoke;
        c1(androidx.compose.ui.node.k.h(this).a());
        this.p = false;
        this.q.f2883l = this;
    }

    @Override // androidx.compose.ui.node.w
    public final androidx.compose.ui.layout.a1 i(androidx.compose.ui.layout.b1 b1Var, androidx.compose.ui.layout.y0 y0Var, long j2) {
        final androidx.compose.ui.layout.t1 t1VarR = y0Var.R(j2);
        return b1Var.c0(t1VarR.f7711a, t1VarR.b, kotlin.collections.p0.c(), new Function1<androidx.compose.ui.layout.s1, Unit>(this) { // from class: androidx.compose.animation.SharedBoundsNode$measure$1

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public final /* synthetic */ u0 f2343c;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
                this.f2343c = this;
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                androidx.compose.ui.layout.c0 c0VarC;
                androidx.compose.ui.layout.s1 s1Var = (androidx.compose.ui.layout.s1) obj;
                s1Var.f(t1VarR, 0, 0, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                u0 u0Var = this.f2343c;
                x0 x0VarE = u0Var.q.e();
                y0 y0Var2 = u0Var.q;
                n1 n1Var = x0VarE.f2856c;
                n1Var.c();
                if (!Intrinsics.e(n1Var.a(), n0.f2813a) && y0Var2.j()) {
                    l1 l1VarA = n1Var.a();
                    if (y0Var2.d().b() && l1VarA.b() && (c0VarC = s1Var.c()) != null) {
                        long jG0 = com.facebook.appevents.cloudbridge.c.g0(c0VarC.g());
                        g1 g1Var = y0Var2.e().b;
                        androidx.compose.ui.layout.c0 c0Var = y0Var2.e().b.f2718g;
                        if (c0Var == null) {
                            com.google.gson.internal.c.t("Error: Uninitialized LayoutCoordinates. Please make sure when using the SharedTransitionScope composable function, the modifier passed to the child content is being used, or use SharedTransitionLayout instead.");
                            return null;
                        }
                        long jA = g1Var.f2713a.a(c0Var, c0VarC);
                        g1 g1Var2 = y0Var2.e().b;
                        androidx.compose.ui.layout.c0 c0Var2 = y0Var2.e().b.f2718g;
                        if (c0Var2 == null) {
                            com.google.gson.internal.c.t("Error: Uninitialized LayoutCoordinates. Please make sure when using the SharedTransitionScope composable function, the modifier passed to the child content is being used, or use SharedTransitionLayout instead.");
                            return null;
                        }
                        long jC = c0Var2.c(c0VarC, 0L, (6 & 4) != 0);
                        l1 l1VarA2 = n1Var.a();
                        x0 x0Var = (x0) n1Var.f2815c;
                        u0 u0Var2 = (u0) n1Var.f2820h;
                        u0Var2.getClass();
                        ((w2) ((androidx.compose.runtime.h1) n1Var.f2816d)).setValue(l1VarA2.a(x0Var, u0Var2, jG0, jA, jC));
                    }
                }
                return Unit.f87273a;
            }
        });
    }
}
