package androidx.compose.ui.layout;

import android.os.Handler;
import android.view.ViewGroup;
import androidx.compose.runtime.PausedCompositionState;
import androidx.compose.runtime.w2;
import androidx.compose.ui.node.LayoutNode$UsageByParent;
import androidx.compose.ui.platform.g3;
import java.util.List;
import kotlin.KotlinNothingValueException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
public final class t0 implements androidx.compose.runtime.k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final androidx.compose.ui.node.f0 f7699a;
    public androidx.compose.runtime.q b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public d2 f7700c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f7701d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f7702e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final androidx.collection.p0 f7703f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final androidx.collection.p0 f7704g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final o0 f7705h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final l0 f7706i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final androidx.collection.p0 f7707j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final c2 f7708k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final androidx.collection.p0 f7709l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final androidx.compose.runtime.collection.c f7710m;
    public int n;
    public int o;
    public final String p;

    public t0(androidx.compose.ui.node.f0 f0Var, d2 d2Var) {
        this.f7699a = f0Var;
        this.f7700c = d2Var;
        long[] jArr = androidx.collection.w0.f2204a;
        this.f7703f = new androidx.collection.p0();
        this.f7704g = new androidx.collection.p0();
        this.f7705h = new o0(this);
        this.f7706i = new l0(this);
        this.f7707j = new androidx.collection.p0();
        this.f7708k = new c2();
        this.f7709l = new androidx.collection.p0();
        this.f7710m = new androidx.compose.runtime.collection.c(new Object[16]);
        this.p = "Asking for intrinsic measurements of SubcomposeLayout layouts is not supported. This includes components that are built on top of SubcomposeLayout, such as lazy lists, BoxWithConstraints, TabRow, etc. To mitigate this:\n- if intrinsic measurements are used to achieve 'match parent' sizing, consider replacing the parent of the component with a custom layout which controls the order in which children are measured, making intrinsic measurement not needed\n- adding a size modifier to the component, in order to fast return the queried intrinsic measurement.";
    }

    public static final void c(t0 t0Var, Object obj) {
        androidx.compose.ui.node.f0 f0Var = t0Var.f7699a;
        t0Var.h();
        androidx.compose.ui.node.f0 f0Var2 = (androidx.compose.ui.node.f0) t0Var.f7707j.k(obj);
        if (f0Var2 != null) {
            if (t0Var.o <= 0) {
                androidx.compose.ui.internal.a.c("No pre-composed items to dispose");
            }
            int i2 = ((androidx.compose.runtime.collection.b) f0Var.o()).f6309a.i(f0Var2);
            if (i2 < ((androidx.compose.runtime.collection.b) f0Var.o()).f6309a.f6311c - t0Var.o) {
                androidx.compose.ui.internal.a.c("Item is not in pre-composed item range");
            }
            t0Var.n++;
            t0Var.o--;
            m0 m0Var = (m0) t0Var.f7703f.g(f0Var2);
            if (m0Var != null) {
                e(m0Var);
            }
            int i3 = (((androidx.compose.runtime.collection.b) f0Var.o()).f6309a.f6311c - t0Var.o) - t0Var.n;
            t0Var.j(i2, i3);
            t0Var.g(i3);
        }
        if (t0Var.f7710m.h(obj)) {
            androidx.compose.ui.node.f0.W(f0Var, true, 6);
        }
    }

    public static void e(m0 m0Var) {
        androidx.collection.q0 q0Var;
        androidx.compose.runtime.r1 r1Var = m0Var.f7666f;
        if (r1Var != null) {
            r1Var.f6639h.set(PausedCompositionState.Cancelled);
            androidx.compose.runtime.internal.l lVar = r1Var.f6642k;
            if (lVar.f6581d.h()) {
                q0Var = lVar.f6581d;
                androidx.collection.q0 q0Var2 = androidx.collection.x0.f2207a;
                lVar.f6581d = new androidx.collection.q0();
                lVar.f6580c.g();
            } else {
                q0Var = null;
            }
            lVar.b();
            androidx.compose.runtime.s sVar = r1Var.f6633a;
            sVar.q = null;
            if (q0Var != null) {
                sVar.u.f6588k = q0Var;
                sVar.w = 2;
            }
            m0Var.f7666f = null;
            androidx.compose.runtime.s sVar2 = m0Var.f7663c;
            if (sVar2 != null) {
                sVar2.dispose();
            }
            m0Var.f7663c = null;
        }
    }

    @Override // androidx.compose.runtime.k
    public final void a() {
        i(true);
    }

    @Override // androidx.compose.runtime.k
    public final void b() {
        i(false);
    }

    public final void d(m0 m0Var, boolean z) {
        androidx.compose.runtime.r1 r1Var = m0Var.f7666f;
        if (r1Var != null) {
            androidx.compose.runtime.snapshots.f fVarD = androidx.compose.runtime.snapshots.q.d();
            Function1 function1E = fVarD != null ? fVarD.e() : null;
            androidx.compose.runtime.snapshots.f fVarG = androidx.compose.runtime.snapshots.q.g(fVarD);
            try {
                androidx.compose.ui.node.f0 f0Var = this.f7699a;
                f0Var.r = true;
                if (z) {
                    while (!r1Var.e()) {
                        try {
                            r1Var.i(new androidx.compose.runtime.f(4));
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                }
                r1Var.a();
                m0Var.f7666f = null;
                f0Var.r = false;
                androidx.compose.runtime.snapshots.q.j(fVarD, fVarG, function1E);
            } catch (Throwable th2) {
                androidx.compose.runtime.snapshots.q.j(fVarD, fVarG, function1E);
                throw th2;
            }
        }
    }

    public final z1 f(Object obj) {
        return !this.f7699a.H() ? new r0() : new s0(this, obj);
    }

    public final void g(int i2) {
        boolean z;
        boolean z2 = false;
        this.n = 0;
        List listO = this.f7699a.o();
        androidx.compose.runtime.collection.b bVar = (androidx.compose.runtime.collection.b) listO;
        int i3 = (bVar.f6309a.f6311c - this.o) - 1;
        if (i2 <= i3) {
            this.f7708k.clear();
            if (i2 <= i3) {
                int i4 = i2;
                while (true) {
                    Object objG = this.f7703f.g((androidx.compose.ui.node.f0) bVar.get(i4));
                    objG.getClass();
                    this.f7708k.f7619a.a(((m0) objG).f7662a);
                    if (i4 == i3) {
                        break;
                    } else {
                        i4++;
                    }
                }
            }
            this.f7700c.a(this.f7708k);
            androidx.compose.runtime.snapshots.f fVarD = androidx.compose.runtime.snapshots.q.d();
            Function1 function1E = fVarD != null ? fVarD.e() : null;
            androidx.compose.runtime.snapshots.f fVarG = androidx.compose.runtime.snapshots.q.g(fVarD);
            z = false;
            while (i3 >= i2) {
                try {
                    androidx.compose.ui.node.f0 f0Var = (androidx.compose.ui.node.f0) ((androidx.compose.runtime.collection.b) listO).get(i3);
                    Object objG2 = this.f7703f.g(f0Var);
                    objG2.getClass();
                    m0 m0Var = (m0) objG2;
                    Object obj = m0Var.f7662a;
                    if (this.f7708k.f7619a.c(obj)) {
                        this.n++;
                        if (((Boolean) ((w2) m0Var.f7667g).getValue()).booleanValue()) {
                            androidx.compose.ui.node.j0 j0Var = f0Var.H;
                            androidx.compose.ui.node.v0 v0Var = j0Var.p;
                            LayoutNode$UsageByParent layoutNode$UsageByParent = LayoutNode$UsageByParent.NotUsed;
                            v0Var.f7900l = layoutNode$UsageByParent;
                            androidx.compose.ui.node.q0 q0Var = j0Var.q;
                            if (q0Var != null) {
                                q0Var.f7860j = layoutNode$UsageByParent;
                            }
                            l(m0Var, false);
                            if (m0Var.f7668h) {
                                z = true;
                            }
                        }
                    } else {
                        androidx.compose.ui.node.f0 f0Var2 = this.f7699a;
                        f0Var2.r = true;
                        this.f7703f.k(f0Var);
                        androidx.compose.runtime.s sVar = m0Var.f7663c;
                        if (sVar != null) {
                            sVar.dispose();
                        }
                        this.f7699a.R(i3, 1);
                        f0Var2.r = false;
                    }
                    this.f7704g.k(obj);
                    i3--;
                } catch (Throwable th) {
                    androidx.compose.runtime.snapshots.q.j(fVarD, fVarG, function1E);
                    throw th;
                }
            }
            androidx.compose.runtime.snapshots.q.j(fVarD, fVarG, function1E);
        } else {
            z = false;
        }
        if (z) {
            synchronized (androidx.compose.runtime.snapshots.m.f6749c) {
                androidx.collection.q0 q0Var2 = androidx.compose.runtime.snapshots.m.f6756j.f6699h;
                if (q0Var2 != null && q0Var2.h()) {
                    z2 = true;
                }
            }
            if (z2) {
                androidx.compose.runtime.snapshots.m.a();
            }
        }
        h();
    }

    public final void h() {
        int i2 = ((androidx.compose.runtime.collection.b) this.f7699a.o()).f6309a.f6311c;
        androidx.collection.p0 p0Var = this.f7703f;
        if (p0Var.f2185e != i2) {
            androidx.compose.ui.internal.a.a("Inconsistency between the count of nodes tracked by the state (" + p0Var.f2185e + ") and the children count on the SubcomposeLayout (" + i2 + "). Are you trying to use the state of the disposed SubcomposeLayout?");
        }
        if ((i2 - this.n) - this.o < 0) {
            StringBuilder sbR = defpackage.w.r(i2, "Incorrect state. Total children ", ". Reusable children ");
            sbR.append(this.n);
            sbR.append(". Precomposed children ");
            sbR.append(this.o);
            androidx.compose.ui.internal.a.a(sbR.toString());
        }
        androidx.collection.p0 p0Var2 = this.f7707j;
        if (p0Var2.f2185e == this.o) {
            return;
        }
        androidx.compose.ui.internal.a.a("Incorrect state. Precomposed children " + this.o + ". Map size " + p0Var2.f2185e);
    }

    public final void i(boolean z) {
        this.o = 0;
        this.f7707j.a();
        List listO = this.f7699a.o();
        int i2 = ((androidx.compose.runtime.collection.b) listO).f6309a.f6311c;
        if (this.n != i2) {
            this.n = i2;
            androidx.compose.runtime.snapshots.f fVarD = androidx.compose.runtime.snapshots.q.d();
            Function1 function1E = fVarD != null ? fVarD.e() : null;
            androidx.compose.runtime.snapshots.f fVarG = androidx.compose.runtime.snapshots.q.g(fVarD);
            for (int i3 = 0; i3 < i2; i3++) {
                try {
                    androidx.compose.ui.node.f0 f0Var = (androidx.compose.ui.node.f0) ((androidx.compose.runtime.collection.b) listO).get(i3);
                    m0 m0Var = (m0) this.f7703f.g(f0Var);
                    if (m0Var != null && ((Boolean) ((w2) m0Var.f7667g).getValue()).booleanValue()) {
                        androidx.compose.ui.node.j0 j0Var = f0Var.H;
                        androidx.compose.ui.node.v0 v0Var = j0Var.p;
                        LayoutNode$UsageByParent layoutNode$UsageByParent = LayoutNode$UsageByParent.NotUsed;
                        v0Var.f7900l = layoutNode$UsageByParent;
                        androidx.compose.ui.node.q0 q0Var = j0Var.q;
                        if (q0Var != null) {
                            q0Var.f7860j = layoutNode$UsageByParent;
                        }
                        l(m0Var, z);
                        m0Var.f7662a = f0.f7627a;
                    }
                } catch (Throwable th) {
                    androidx.compose.runtime.snapshots.q.j(fVarD, fVarG, function1E);
                    throw th;
                }
            }
            androidx.compose.runtime.snapshots.q.j(fVarD, fVarG, function1E);
            this.f7704g.a();
        }
        h();
    }

    public final void j(int i2, int i3) {
        androidx.compose.ui.node.f0 f0Var = this.f7699a;
        f0Var.r = true;
        f0Var.L(i2, i3, 1);
        f0Var.r = false;
    }

    public final void k(Object obj, Function2 function2, boolean z) {
        androidx.compose.ui.node.f0 f0Var = this.f7699a;
        if (f0Var.H()) {
            h();
            if (this.f7704g.c(obj)) {
                return;
            }
            this.f7709l.k(obj);
            androidx.collection.p0 p0Var = this.f7707j;
            Object objG = p0Var.g(obj);
            if (objG == null) {
                objG = n(obj);
                if (objG != null) {
                    j(((androidx.compose.runtime.collection.b) f0Var.o()).f6309a.i(objG), ((androidx.compose.runtime.collection.b) f0Var.o()).f6309a.f6311c);
                    this.o++;
                } else {
                    int i2 = ((androidx.compose.runtime.collection.b) f0Var.o()).f6309a.f6311c;
                    androidx.compose.ui.node.f0 f0Var2 = new androidx.compose.ui.node.f0(2);
                    f0Var.r = true;
                    f0Var.B(i2, f0Var2);
                    f0Var.r = false;
                    this.o++;
                    objG = f0Var2;
                }
                p0Var.m(obj, objG);
            }
            m((androidx.compose.ui.node.f0) objG, obj, z, function2);
        }
    }

    public final void l(final m0 m0Var, boolean z) {
        androidx.compose.runtime.s sVar;
        if (z || !m0Var.f7668h) {
            m0Var.f7667g = androidx.compose.runtime.t.p(Boolean.FALSE);
        } else {
            ((w2) m0Var.f7667g).setValue(Boolean.FALSE);
        }
        if (m0Var.f7666f != null) {
            e(m0Var);
            return;
        }
        if (z) {
            androidx.compose.runtime.s sVar2 = m0Var.f7663c;
            if (sVar2 != null) {
                sVar2.p();
                return;
            }
            return;
        }
        androidx.compose.ui.node.m1 outOfFrameExecutor = androidx.compose.ui.node.i0.a(this.f7699a).getOutOfFrameExecutor();
        if (outOfFrameExecutor == null) {
            if (m0Var.f7668h || (sVar = m0Var.f7663c) == null) {
                return;
            }
            sVar.p();
            return;
        }
        Function0<Unit> function0 = new Function0<Unit>() { // from class: androidx.compose.ui.layout.LayoutNodeSubcompositionsState$deactivateOutOfFrame$1
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                androidx.compose.runtime.s sVar3;
                m0 m0Var2 = m0Var;
                if (!((Boolean) ((w2) m0Var2.f7667g).getValue()).booleanValue() && (sVar3 = m0Var2.f7663c) != null) {
                    sVar3.p();
                }
                return Unit.f87273a;
            }
        };
        androidx.compose.ui.platform.u uVar = (androidx.compose.ui.platform.u) outOfFrameExecutor;
        kotlin.collections.r rVar = uVar.f8142i;
        boolean zIsEmpty = rVar.isEmpty();
        rVar.addLast(function0);
        if (zIsEmpty) {
            Handler handler = uVar.getHandler();
            if (handler != null) {
                handler.postAtFrontOfQueue(uVar.f8143j);
            } else {
                com.google.gson.internal.c.t("schedule is called when outOfFrameExecutor is not available (view is detached)");
            }
        }
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final void m(androidx.compose.ui.node.f0 f0Var, Object obj, boolean z, Function2 function2) {
        boolean z2;
        androidx.compose.runtime.s sVar;
        androidx.collection.p0 p0Var = this.f7703f;
        Object objG = p0Var.g(f0Var);
        Object obj2 = objG;
        if (objG == null) {
            androidx.compose.runtime.internal.f fVar = m.f7661a;
            m0 m0Var = new m0();
            m0Var.f7662a = obj;
            m0Var.b = fVar;
            m0Var.f7663c = null;
            m0Var.f7667g = androidx.compose.runtime.t.p(Boolean.TRUE);
            p0Var.m(f0Var, m0Var);
            obj2 = m0Var;
        }
        final m0 m0Var2 = (m0) obj2;
        boolean z3 = m0Var2.b != function2;
        if (m0Var2.f7666f != null) {
            if (z3) {
                e(m0Var2);
            } else if (z) {
                return;
            } else {
                d(m0Var2, true);
            }
        }
        androidx.compose.runtime.s sVar2 = m0Var2.f7663c;
        if (sVar2 != null) {
            synchronized (sVar2.f6652d) {
                z2 = sVar2.n.f2185e > 0;
            }
        } else {
            z2 = true;
        }
        if (z3 || z2 || m0Var2.f7664d) {
            m0Var2.b = function2;
            if (m0Var2.f7666f != null) {
                androidx.compose.ui.internal.a.a("new subcompose call while paused composition is still active");
            }
            androidx.compose.runtime.snapshots.f fVarD = androidx.compose.runtime.snapshots.q.d();
            Function1 function1E = fVarD != null ? fVarD.e() : null;
            androidx.compose.runtime.snapshots.f fVarG = androidx.compose.runtime.snapshots.q.g(fVarD);
            try {
                androidx.compose.ui.node.f0 f0Var2 = this.f7699a;
                f0Var2.r = true;
                androidx.compose.runtime.s sVar3 = m0Var2.f7663c;
                androidx.compose.runtime.q qVar = this.b;
                if (qVar == null) {
                    androidx.compose.ui.internal.a.d("parent composition reference not set");
                    throw new KotlinNothingValueException();
                }
                if (sVar3 == null || sVar3.isDisposed()) {
                    if (z) {
                        ViewGroup.LayoutParams layoutParams = g3.f8053a;
                        sVar = new androidx.compose.runtime.s(qVar, new androidx.compose.ui.node.c2(f0Var));
                    } else {
                        ViewGroup.LayoutParams layoutParams2 = g3.f8053a;
                        sVar = new androidx.compose.runtime.s(qVar, new androidx.compose.ui.node.c2(f0Var));
                    }
                    sVar3 = sVar;
                }
                m0Var2.f7663c = sVar3;
                final Function2 fVar2 = m0Var2.b;
                if (androidx.compose.ui.node.i0.a(this.f7699a).getOutOfFrameExecutor() != null) {
                    m0Var2.f7668h = false;
                } else {
                    m0Var2.f7668h = true;
                    fVar2 = new androidx.compose.runtime.internal.f(new Function2<androidx.compose.runtime.m, Integer, Unit>() { // from class: androidx.compose.ui.layout.LayoutNodeSubcompositionsState$subcompose$4$1$composable$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX WARN: Type inference fix 'apply assigned field type' failed
                        java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
                        	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
                        	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
                        	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
                        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
                        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
                        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
                        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
                         */
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj3, Object obj4) {
                            androidx.compose.runtime.m mVar = (androidx.compose.runtime.m) obj3;
                            int iIntValue = ((Number) obj4).intValue();
                            androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
                            if (i0Var.Z(iIntValue & 1, (iIntValue & 3) != 2)) {
                                Boolean bool = (Boolean) ((w2) m0Var2.f7667g).getValue();
                                boolean zBooleanValue = bool.booleanValue();
                                i0Var.m0(bool);
                                boolean zH = i0Var.h(zBooleanValue);
                                if (zBooleanValue) {
                                    fVar2.invoke(i0Var, 0);
                                } else {
                                    if (i0Var.f6549l != 0) {
                                        androidx.compose.runtime.o.a("No nodes can be emitted before calling deactivateToEndGroup");
                                    }
                                    if (!i0Var.S) {
                                        if (zH) {
                                            androidx.compose.runtime.composer.gapbuffer.g gVar = i0Var.G;
                                            int i2 = gVar.f6390g;
                                            int i3 = gVar.f6391h;
                                            androidx.compose.runtime.composer.gapbuffer.changelist.b bVar = i0Var.M;
                                            bVar.getClass();
                                            bVar.d(false);
                                            bVar.b.b.T(androidx.compose.runtime.composer.gapbuffer.changelist.i.f6343c);
                                            androidx.compose.runtime.t.a(i2, i3, i0Var.s);
                                            i0Var.G.t();
                                        } else {
                                            i0Var.b0();
                                        }
                                    }
                                }
                                if (i0Var.y && i0Var.G.f6392i == i0Var.z) {
                                    i0Var.z = -1;
                                    i0Var.y = false;
                                }
                                i0Var.s(false);
                            } else {
                                i0Var.c0();
                            }
                            return Unit.f87273a;
                        }
                    }, true, 1524156494);
                }
                if (z) {
                    if (m0Var2.f7665e) {
                        sVar3.m();
                        sVar3.t();
                        m0Var2.f7666f = sVar3.o(true, fVar2);
                    } else {
                        m0Var2.f7666f = sVar3.o(sVar3.m(), fVar2);
                    }
                } else if (m0Var2.f7665e) {
                    sVar3.m();
                    sVar3.t();
                    androidx.compose.runtime.i0 i0Var = sVar3.v;
                    i0Var.z = 0;
                    i0Var.y = true;
                    sVar3.x = fVar2;
                    sVar3.f6650a.a(sVar3, fVar2);
                    i0Var.x();
                } else {
                    sVar3.b(fVar2);
                }
                m0Var2.f7665e = false;
                f0Var2.r = false;
                androidx.compose.runtime.snapshots.q.j(fVarD, fVarG, function1E);
                m0Var2.f7664d = false;
            } catch (Throwable th) {
                androidx.compose.runtime.snapshots.q.j(fVarD, fVarG, function1E);
                throw th;
            }
        }
    }

    public final androidx.compose.ui.node.f0 n(Object obj) {
        androidx.collection.p0 p0Var;
        int i2;
        if (this.n == 0) {
            return null;
        }
        androidx.compose.runtime.collection.b bVar = (androidx.compose.runtime.collection.b) this.f7699a.o();
        int i3 = bVar.f6309a.f6311c - this.o;
        int i4 = i3 - this.n;
        int i5 = i3 - 1;
        int i6 = i5;
        while (true) {
            p0Var = this.f7703f;
            if (i6 < i4) {
                i2 = -1;
                break;
            }
            Object objG = p0Var.g((androidx.compose.ui.node.f0) bVar.get(i6));
            objG.getClass();
            if (Intrinsics.e(((m0) objG).f7662a, obj)) {
                i2 = i6;
                break;
            }
            i6--;
        }
        if (i2 == -1) {
            while (true) {
                if (i5 < i4) {
                    i6 = i5;
                    break;
                }
                Object objG2 = p0Var.g((androidx.compose.ui.node.f0) bVar.get(i5));
                objG2.getClass();
                m0 m0Var = (m0) objG2;
                Object obj2 = m0Var.f7662a;
                if (obj2 == f0.f7627a || this.f7700c.b(obj, obj2)) {
                    m0Var.f7662a = obj;
                    i6 = i5;
                    i2 = i6;
                    break;
                }
                i5--;
            }
        }
        if (i2 == -1) {
            return null;
        }
        if (i6 != i4) {
            j(i6, i4);
        }
        this.n--;
        androidx.compose.ui.node.f0 f0Var = (androidx.compose.ui.node.f0) bVar.get(i4);
        Object objG3 = p0Var.g(f0Var);
        objG3.getClass();
        m0 m0Var2 = (m0) objG3;
        m0Var2.f7667g = androidx.compose.runtime.t.p(Boolean.TRUE);
        m0Var2.f7665e = true;
        m0Var2.f7664d = true;
        return f0Var;
    }

    /* JADX WARN: Code duplicated, block: B:16:0x004d A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:17:0x004f A[LOOP:0: B:5:0x0014->B:17:0x004f, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:21:0x0052 A[EDGE_INSN: B:21:0x0052->B:18:0x0052 BREAK  A[LOOP:0: B:5:0x0014->B:17:0x004f], SYNTHETIC] */
    @Override // androidx.compose.runtime.k
    public final void onRelease() {
        androidx.compose.runtime.s sVar;
        androidx.compose.ui.node.f0 f0Var = this.f7699a;
        f0Var.r = true;
        androidx.collection.p0 p0Var = this.f7703f;
        Object[] objArr = p0Var.f2183c;
        long[] jArr = p0Var.f2182a;
        int length = jArr.length - 2;
        if (length >= 0) {
            int i2 = 0;
            while (true) {
                long j2 = jArr[i2];
                if ((((~j2) << 7) & j2 & (-9187201950435737472L)) == -9187201950435737472L) {
                    if (i2 != length) {
                        break;
                        break;
                    }
                    i2++;
                } else {
                    int i3 = 8 - ((~(i2 - length)) >>> 31);
                    for (int i4 = 0; i4 < i3; i4++) {
                        if ((255 & j2) < 128 && (sVar = ((m0) objArr[(i2 << 3) + i4]).f7663c) != null) {
                            sVar.dispose();
                        }
                        j2 >>= 8;
                    }
                    if (i3 != 8) {
                        break;
                    } else if (i2 != length) {
                        break;
                    } else {
                        i2++;
                    }
                }
            }
        }
        f0Var.Q();
        f0Var.r = false;
        p0Var.a();
        this.f7704g.a();
        this.o = 0;
        this.n = 0;
        this.f7707j.a();
        h();
    }
}
