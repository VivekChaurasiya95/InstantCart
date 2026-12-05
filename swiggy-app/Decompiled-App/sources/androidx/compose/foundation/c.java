package androidx.compose.foundation;

import android.view.KeyEvent;
import androidx.compose.ui.input.pointer.PointerEventPass;
import androidx.compose.ui.platform.r2;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$BooleanRef;

/* JADX INFO: loaded from: classes.dex */
public abstract class c extends androidx.compose.ui.node.j implements androidx.compose.ui.node.t1, androidx.compose.ui.input.key.e, androidx.compose.ui.node.x1, androidx.compose.ui.node.b2, androidx.compose.ui.node.h, androidx.compose.ui.node.j1, androidx.compose.ui.input.indirect.c, u0 {
    public static final b K = new b();
    public androidx.compose.ui.node.i A;
    public androidx.compose.foundation.interaction.n B;
    public androidx.compose.foundation.interaction.i C;
    public final androidx.collection.e0 D;
    public long E;
    public androidx.compose.foundation.interaction.n F;
    public androidx.compose.foundation.interaction.l G;
    public boolean H;
    public kotlinx.coroutines.u1 I;
    public final b J;
    public androidx.compose.foundation.interaction.l q;
    public h1 r;
    public boolean s;
    public String t;
    public androidx.compose.ui.semantics.k u;
    public boolean v;
    public Function0 w;
    public final s0 x;
    public h1 y;
    public w0 z;

    public c(androidx.compose.foundation.interaction.l lVar, h1 h1Var, boolean z, boolean z2, String str, androidx.compose.ui.semantics.k kVar, Function0 function0) {
        this.q = lVar;
        this.r = h1Var;
        this.s = z;
        this.t = str;
        this.u = kVar;
        this.v = z2;
        this.w = function0;
        this.x = new s0(lVar, 0, new AbstractClickableNode$focusableNode$1(1, this, c.class, "onFocusChange", "onFocusChange(Z)V", 0));
        int i2 = androidx.collection.s.f2194a;
        this.D = new androidx.collection.e0(6);
        this.E = 0L;
        androidx.compose.foundation.interaction.l lVar2 = this.q;
        this.G = lVar2;
        this.H = lVar2 == null;
        this.J = K;
    }

    @Override // androidx.compose.ui.node.x1
    public final void I0(androidx.compose.ui.semantics.b0 b0Var) {
        androidx.compose.ui.semantics.k kVar = this.u;
        if (kVar != null) {
            androidx.compose.ui.semantics.y.l(b0Var, kVar.f8227a);
        }
        androidx.compose.ui.semantics.y.e(b0Var, this.t, new a(this, 1));
        if (this.v) {
            this.x.I0(b0Var);
        } else {
            b0Var.a(androidx.compose.ui.semantics.w.f8263j, Unit.f87273a);
        }
        d1(b0Var);
    }

    @Override // androidx.compose.ui.node.x1
    public final boolean L0() {
        return true;
    }

    @Override // androidx.compose.ui.p
    public final boolean P0() {
        return false;
    }

    @Override // androidx.compose.ui.node.j1
    public final void Q() {
        if (this.s) {
            androidx.compose.ui.node.c0.g(this, new a(this, 0));
        }
    }

    @Override // androidx.compose.ui.p
    public final void S0() {
        Q();
        if (!this.H) {
            k1();
        }
        if (this.v) {
            a1(this.x);
        }
    }

    @Override // androidx.compose.ui.p
    public final void T0() {
        e1();
        if (this.G == null) {
            this.q = null;
        }
        androidx.compose.ui.node.i iVar = this.A;
        if (iVar != null) {
            b1(iVar);
        }
        this.A = null;
        w0 w0Var = this.z;
        if (w0Var != null) {
            b1(w0Var);
        }
        this.z = null;
    }

    @Override // androidx.compose.ui.input.key.e
    public final boolean Y(KeyEvent keyEvent) {
        return false;
    }

    public void d1(androidx.compose.ui.semantics.b0 b0Var) {
    }

    /* JADX WARN: Code duplicated, block: B:25:0x0071 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:26:0x0073 A[LOOP:0: B:16:0x0037->B:26:0x0073, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:30:0x0076 A[EDGE_INSN: B:30:0x0076->B:27:0x0076 BREAK  A[LOOP:0: B:16:0x0037->B:26:0x0073], SYNTHETIC] */
    public final void e1() {
        androidx.compose.foundation.interaction.l lVar = this.q;
        androidx.collection.e0 e0Var = this.D;
        if (lVar != null) {
            androidx.compose.foundation.interaction.n nVar = this.B;
            if (nVar != null) {
                lVar.b(new androidx.compose.foundation.interaction.m(nVar));
            }
            androidx.compose.foundation.interaction.n nVar2 = this.F;
            if (nVar2 != null) {
                lVar.b(new androidx.compose.foundation.interaction.m(nVar2));
            }
            androidx.compose.foundation.interaction.i iVar = this.C;
            if (iVar != null) {
                lVar.b(new androidx.compose.foundation.interaction.j(iVar));
            }
            Object[] objArr = e0Var.f2119c;
            long[] jArr = e0Var.f2118a;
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
                            if ((255 & j2) < 128) {
                                lVar.b(new androidx.compose.foundation.interaction.m((androidx.compose.foundation.interaction.n) objArr[(i2 << 3) + i4]));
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
        }
        this.B = null;
        this.F = null;
        this.C = null;
        e0Var.a();
    }

    public final long f1(long j2) {
        long jH0 = androidx.compose.ui.node.k.j(this).z.H0(((r2) androidx.compose.ui.node.c0.a(this, androidx.compose.ui.platform.i1.t)).d());
        float fMax = Math.max(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, Float.intBitsToFloat((int) (jH0 >> 32)) - ((int) (j2 >> 32))) / 2.0f;
        return (((long) Float.floatToRawIntBits(Math.max(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, Float.intBitsToFloat((int) (jH0 & 4294967295L)) - ((int) (j2 & 4294967295L))) / 2.0f)) & 4294967295L) | (Float.floatToRawIntBits(fMax) << 32);
    }

    /* JADX WARN: Code duplicated, block: B:32:0x007f A[RETURN] */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // androidx.compose.ui.input.key.e
    public final boolean g0(KeyEvent keyEvent) {
        boolean z;
        k1();
        long jM = in.swiggy.android.feature.fingerprint.e.M(keyEvent);
        boolean z2 = this.v;
        androidx.collection.e0 e0Var = this.D;
        if (z2 && in.swiggy.android.widget.list.unserviceable.restaurant.di.b.n(in.swiggy.android.feature.fingerprint.e.Q(keyEvent), 2) && p.o(keyEvent)) {
            if (e0Var.b(jM)) {
                z = false;
            } else {
                androidx.compose.foundation.interaction.n nVar = new androidx.compose.foundation.interaction.n(this.E);
                e0Var.g(jM, nVar);
                if (this.q != null) {
                    kotlinx.coroutines.n.w(O0(), null, null, new AbstractClickableNode$onKeyEvent$1(this, nVar, null), 3);
                }
                z = true;
            }
            if (m1(keyEvent) || z) {
                return true;
            }
            return false;
        }
        if (this.v && in.swiggy.android.widget.list.unserviceable.restaurant.di.b.n(in.swiggy.android.feature.fingerprint.e.Q(keyEvent), 1) && p.o(keyEvent)) {
            androidx.compose.foundation.interaction.n nVar2 = (androidx.compose.foundation.interaction.n) e0Var.f(jM);
            if (nVar2 != null) {
                if (this.q != null) {
                    kotlinx.coroutines.n.w(O0(), null, null, new AbstractClickableNode$onKeyEvent$2(this, nVar2, null), 3);
                }
                n1(keyEvent);
            }
            if (nVar2 != null) {
                return true;
            }
        }
        return false;
    }

    public final void g1(boolean z) {
        androidx.compose.foundation.interaction.l lVar = this.q;
        if (lVar != null) {
            kotlinx.coroutines.u1 u1Var = this.I;
            int i2 = 1;
            if (u1Var == null || !u1Var.a()) {
                androidx.compose.foundation.interaction.n nVar = z ? this.F : this.B;
                if (nVar != null) {
                    androidx.compose.foundation.interaction.m mVar = new androidx.compose.foundation.interaction.m(nVar);
                    kotlinx.coroutines.g1 g1Var = (kotlinx.coroutines.g1) ((androidx.concurrent.futures.q) O0()).b.get(kotlinx.coroutines.a0.b);
                    kotlinx.coroutines.n.w(O0(), null, null, new AbstractClickableNode$handlePressInteractionCancel$1$1$1(lVar, mVar, g1Var != null ? g1Var.E(new androidx.activity.compose.i(i2, lVar, mVar)) : null, null), 3);
                }
            } else {
                kotlinx.coroutines.u1 u1Var2 = this.I;
                if (u1Var2 != null) {
                    u1Var2.e(null);
                }
            }
            if (z) {
                this.F = null;
            } else {
                this.B = null;
            }
        }
    }

    public final void h1(long j2, boolean z) {
        androidx.compose.foundation.interaction.l lVar = this.q;
        if (lVar != null) {
            kotlinx.coroutines.u1 u1Var = this.I;
            if (u1Var == null || !u1Var.a()) {
                androidx.compose.foundation.interaction.n nVar = z ? this.F : this.B;
                if (nVar != null) {
                    kotlinx.coroutines.n.w(O0(), null, null, new AbstractClickableNode$handlePressInteractionRelease$1$2$1(lVar, nVar, null), 3);
                }
            } else {
                u1Var.e(null);
                kotlinx.coroutines.n.w(O0(), null, null, new AbstractClickableNode$handlePressInteractionRelease$1$1(u1Var, j2, lVar, null), 3);
            }
            if (z) {
                this.F = null;
            } else {
                this.B = null;
            }
        }
    }

    public final void i1(androidx.compose.ui.input.indirect.b bVar) {
        androidx.compose.foundation.interaction.l lVar = this.q;
        if (lVar != null) {
            androidx.compose.foundation.interaction.n nVar = new androidx.compose.foundation.interaction.n(bVar.b());
            Ref$BooleanRef ref$BooleanRef = new Ref$BooleanRef();
            f2.h(this, new androidx.activity.compose.i(4, bVar, ref$BooleanRef));
            if (ref$BooleanRef.f87424a || h0.a(this)) {
                this.I = kotlinx.coroutines.n.w(O0(), null, null, new AbstractClickableNode$handlePressInteractionStart$1$1(lVar, nVar, this, null), 3);
            } else {
                this.F = nVar;
                kotlinx.coroutines.n.w(O0(), null, null, new AbstractClickableNode$handlePressInteractionStart$1$2(lVar, nVar, null), 3);
            }
        }
    }

    public final void j1(androidx.compose.ui.input.pointer.q qVar) {
        androidx.compose.foundation.interaction.l lVar = this.q;
        if (lVar != null) {
            androidx.compose.foundation.interaction.n nVar = new androidx.compose.foundation.interaction.n(qVar.e());
            Ref$BooleanRef ref$BooleanRef = new Ref$BooleanRef();
            f2.h(this, new androidx.activity.compose.i(5, qVar, ref$BooleanRef));
            if (ref$BooleanRef.f87424a || h0.a(this)) {
                this.I = kotlinx.coroutines.n.w(O0(), null, null, new AbstractClickableNode$handlePressInteractionStart$2$1(lVar, nVar, this, null), 3);
            } else {
                this.B = nVar;
                kotlinx.coroutines.n.w(O0(), null, null, new AbstractClickableNode$handlePressInteractionStart$2$2(lVar, nVar, null), 3);
            }
        }
    }

    @Override // androidx.compose.ui.node.t1
    public void k0() {
        androidx.compose.foundation.interaction.i iVar;
        androidx.compose.foundation.interaction.l lVar = this.q;
        if (lVar != null && (iVar = this.C) != null) {
            lVar.b(new androidx.compose.foundation.interaction.j(iVar));
        }
        this.C = null;
    }

    public final void k1() {
        if (this.A != null) {
            return;
        }
        h1 h1Var = this.s ? this.y : this.r;
        if (h1Var != null) {
            if (this.q == null) {
                this.q = new androidx.compose.foundation.interaction.l();
            }
            this.x.e1(this.q);
            androidx.compose.foundation.interaction.l lVar = this.q;
            lVar.getClass();
            androidx.compose.ui.node.i iVarA = h1Var.a(lVar);
            a1(iVarA);
            this.A = iVarA;
        }
    }

    public void l1() {
    }

    @Override // androidx.compose.ui.node.b2
    public final Object m() {
        return this.J;
    }

    public abstract boolean m1(KeyEvent keyEvent);

    public abstract void n1(KeyEvent keyEvent);

    /* JADX WARN: Code duplicated, block: B:39:0x0075  */
    public final void o1(androidx.compose.foundation.interaction.l lVar, h1 h1Var, boolean z, boolean z2, String str, androidx.compose.ui.semantics.k kVar, Function0 function0) {
        boolean z3;
        boolean z4;
        androidx.compose.ui.node.i iVar;
        if (Intrinsics.e(this.G, lVar)) {
            z3 = false;
        } else {
            e1();
            this.G = lVar;
            this.q = lVar;
            z3 = true;
        }
        if (!Intrinsics.e(this.r, h1Var)) {
            this.r = h1Var;
            z3 = true;
        }
        if (this.s != z) {
            this.s = z;
            if (z) {
                Q();
            }
            z3 = true;
        }
        boolean z5 = this.v;
        s0 s0Var = this.x;
        if (z5 != z2) {
            if (z2) {
                a1(s0Var);
            } else {
                b1(s0Var);
                e1();
            }
            androidx.compose.ui.node.c0.e(this);
            this.v = z2;
        }
        if (!Intrinsics.e(this.t, str)) {
            this.t = str;
            androidx.compose.ui.node.c0.e(this);
        }
        if (!Intrinsics.e(this.u, kVar)) {
            this.u = kVar;
            androidx.compose.ui.node.c0.e(this);
        }
        this.w = function0;
        boolean z6 = this.H;
        androidx.compose.foundation.interaction.l lVar2 = this.G;
        if (z6 != (lVar2 == null)) {
            boolean z7 = lVar2 == null;
            this.H = z7;
            z4 = (z7 || this.A != null) ? z3 : true;
        }
        if (z4 && ((iVar = this.A) != null || !this.H)) {
            if (iVar != null) {
                b1(iVar);
            }
            this.A = null;
            k1();
        }
        s0Var.e1(this.q);
    }

    @Override // androidx.compose.ui.node.t1
    public void x(androidx.compose.ui.input.pointer.j jVar, PointerEventPass pointerEventPass, long j2) {
        long j3 = (((j2 << 32) >> 33) & 4294967295L) | ((j2 >> 33) << 32);
        this.E = (((long) Float.floatToRawIntBits((int) (j3 & 4294967295L))) & 4294967295L) | (Float.floatToRawIntBits((int) (j3 >> 32)) << 32);
        k1();
        if (this.v) {
            if (this.z == null) {
                w0 w0VarD = f2.d(this);
                a1(w0VarD);
                this.z = w0VarD;
            }
            if (pointerEventPass == PointerEventPass.Main) {
                int i2 = jVar.f7549f;
                if (i2 == 4) {
                    kotlinx.coroutines.n.w(O0(), null, null, new AbstractClickableNode$onPointerEvent$1(this, null), 3);
                } else if (i2 == 5) {
                    kotlinx.coroutines.n.w(O0(), null, null, new AbstractClickableNode$onPointerEvent$2(this, null), 3);
                }
            }
        }
    }
}
