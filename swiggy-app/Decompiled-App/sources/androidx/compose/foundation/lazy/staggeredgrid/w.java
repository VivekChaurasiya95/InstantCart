package androidx.compose.foundation.lazy.staggeredgrid;

import androidx.collection.b0;
import androidx.compose.foundation.MutatePriority;
import androidx.compose.foundation.gestures.Orientation;
import androidx.compose.foundation.gestures.f1;
import androidx.compose.foundation.k2;
import androidx.compose.foundation.lazy.c0;
import androidx.compose.foundation.lazy.layout.b1;
import androidx.compose.foundation.lazy.layout.c1;
import androidx.compose.foundation.lazy.layout.e1;
import androidx.compose.foundation.lazy.layout.k0;
import androidx.compose.foundation.lazy.layout.z0;
import androidx.compose.foundation.o1;
import androidx.compose.runtime.g1;
import androidx.compose.runtime.h1;
import androidx.compose.runtime.s2;
import androidx.compose.runtime.w0;
import androidx.compose.runtime.w2;
import androidx.compose.ui.node.f0;
import java.util.Arrays;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes3.dex */
public final class w implements f1 {
    public static final androidx.work.impl.model.e x = com.google.android.gms.dynamite.f.z0(new k2(6), new androidx.compose.foundation.lazy.grid.o(5));

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f4244a;
    public q b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final t f4245c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final h1 f4246d = androidx.compose.runtime.t.o(r.f4220a, w0.f6820c);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final j f4247e = new j(0);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final h1 f4248f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final h1 f4249g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public f0 f4250h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final c0 f4251i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final androidx.compose.foundation.lazy.layout.d f4252j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final f.b f4253k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final boolean f4254l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final c1 f4255m;
    public final androidx.compose.foundation.gestures.l n;
    public float o;
    public int p;
    public final b0 q;
    public final androidx.compose.foundation.interaction.l r;
    public final z0 s;
    public final k0 t;
    public final h1 u;
    public final h1 v;
    public final e1 w;

    public w(int[] iArr, int[] iArr2) {
        this.f4245c = new t(iArr, iArr2, new LazyStaggeredGridState$scrollPosition$1(2, this, w.class, "fillNearestIndices", "fillNearestIndices(II)[I", 0));
        Boolean bool = Boolean.FALSE;
        this.f4248f = androidx.compose.runtime.t.p(bool);
        this.f4249g = androidx.compose.runtime.t.p(bool);
        this.f4251i = new c0(this, 2);
        this.f4252j = new androidx.compose.foundation.lazy.layout.d();
        this.f4253k = new f.b(13);
        this.f4254l = true;
        this.f4255m = new c1(null);
        this.n = new androidx.compose.foundation.gestures.l(new o1(this, 9));
        this.p = -1;
        b0 b0Var = androidx.collection.q.f2187a;
        this.q = new b0();
        this.r = new androidx.compose.foundation.interaction.l();
        this.s = new z0();
        this.t = new k0();
        this.u = androidx.compose.foundation.lazy.layout.r.f();
        this.v = androidx.compose.foundation.lazy.layout.r.f();
        this.w = new e1();
    }

    @Override // androidx.compose.foundation.gestures.f1
    public final boolean a() {
        return this.n.a();
    }

    @Override // androidx.compose.foundation.gestures.f1
    public final boolean b() {
        return ((Boolean) ((w2) this.f4249g).getValue()).booleanValue();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0069, code lost:
    
        if (r6.n.c(r7, r8, r0) == r1) goto L23;
     */
    /* JADX WARN: Multi-variable type inference failed */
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
    @Override // androidx.compose.foundation.gestures.f1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object c(MutatePriority mutatePriority, Function2 function2, kotlin.coroutines.d dVar) {
        LazyStaggeredGridState$scroll$1 lazyStaggeredGridState$scroll$1;
        Function2 function3;
        if (dVar instanceof LazyStaggeredGridState$scroll$1) {
            lazyStaggeredGridState$scroll$1 = (LazyStaggeredGridState$scroll$1) dVar;
            int i2 = lazyStaggeredGridState$scroll$1.f4141e;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                lazyStaggeredGridState$scroll$1.f4141e = i2 - Integer.MIN_VALUE;
            } else {
                lazyStaggeredGridState$scroll$1 = new LazyStaggeredGridState$scroll$1(this, dVar);
            }
        } else {
            lazyStaggeredGridState$scroll$1 = new LazyStaggeredGridState$scroll$1(this, dVar);
        }
        Object obj = lazyStaggeredGridState$scroll$1.f4139c;
        Object obj2 = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = lazyStaggeredGridState$scroll$1.f4141e;
        if (i3 == 0) {
            kotlin.l.b(obj);
            function3 = function2;
            if (((w2) this.f4246d).getValue() == r.f4220a) {
                lazyStaggeredGridState$scroll$1.f4138a = mutatePriority;
                lazyStaggeredGridState$scroll$1.b = (SuspendLambda) function2;
                lazyStaggeredGridState$scroll$1.f4141e = 1;
                function3 = function2;
                if (this.f4252j.r(lazyStaggeredGridState$scroll$1) != obj2) {
                }
            }
            return obj2;
        }
        if (i3 == 1) {
            Function2 function4 = (Function2) lazyStaggeredGridState$scroll$1.b;
            mutatePriority = lazyStaggeredGridState$scroll$1.f4138a;
            kotlin.l.b(obj);
            function3 = function4;
        } else {
            if (i3 != 2) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            kotlin.l.b(obj);
        }
        return Unit.f87273a;
        lazyStaggeredGridState$scroll$1.f4138a = null;
        lazyStaggeredGridState$scroll$1.b = null;
        lazyStaggeredGridState$scroll$1.f4141e = 2;
    }

    @Override // androidx.compose.foundation.gestures.f1
    public final boolean d() {
        return ((Boolean) ((w2) this.f4248f).getValue()).booleanValue();
    }

    @Override // androidx.compose.foundation.gestures.f1
    public final float e(float f2) {
        return this.n.e(f2);
    }

    /* JADX WARN: Code duplicated, block: B:71:0x0151 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:72:0x0153 A[LOOP:1: B:62:0x0117->B:72:0x0153, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:95:0x0157 A[EDGE_INSN: B:95:0x0157->B:73:0x0157 BREAK  A[LOOP:1: B:62:0x0117->B:72:0x0153], SYNTHETIC] */
    public final void f(q qVar, boolean z, boolean z2) {
        Object obj;
        Function1 function1E;
        t tVar = this.f4245c;
        e1 e1Var = this.w;
        if (!z && this.f4244a) {
            this.b = qVar;
            androidx.compose.runtime.snapshots.f fVarD = androidx.compose.runtime.snapshots.q.d();
            function1E = fVarD != null ? fVarD.e() : null;
            androidx.compose.runtime.snapshots.f fVarG = androidx.compose.runtime.snapshots.q.g(fVarD);
            try {
                if (e1Var.c() && Arrays.equals(qVar.f4208a, (int[]) tVar.f4234c) && Arrays.equals(qVar.b, (int[]) tVar.f4235d)) {
                    e1Var.d();
                }
                return;
            } finally {
                androidx.compose.runtime.snapshots.q.j(fVarD, fVarG, function1E);
            }
        }
        if (z) {
            this.f4244a = true;
        }
        float f2 = this.o;
        float f3 = qVar.f4209c;
        List list = qVar.f4219m;
        int[] iArr = qVar.f4208a;
        int[] iArr2 = qVar.b;
        this.o = f2 - f3;
        ((w2) this.f4246d).setValue(qVar);
        if (z2) {
            tVar.f4235d = iArr2;
            ((s2) ((g1) tVar.f4237f)).j(t.c((int[]) tVar.f4234c, iArr2));
        } else {
            tVar.getClass();
            int iB = t.b(iArr);
            List list2 = list;
            int size = list2.size();
            int i2 = 0;
            while (true) {
                if (i2 >= size) {
                    obj = null;
                    break;
                }
                obj = list.get(i2);
                if (((s) obj).f4221a == iB) {
                    break;
                } else {
                    i2++;
                }
            }
            s sVar = (s) obj;
            tVar.f4238g = sVar != null ? sVar.b : null;
            ((androidx.compose.foundation.lazy.layout.w0) tVar.f4239h).b(iB);
            if (tVar.f4233a || qVar.f4218l > 0) {
                tVar.f4233a = true;
                androidx.compose.runtime.snapshots.f fVarD2 = androidx.compose.runtime.snapshots.q.d();
                function1E = fVarD2 != null ? fVarD2.e() : null;
                androidx.compose.runtime.snapshots.f fVarG2 = androidx.compose.runtime.snapshots.q.g(fVarD2);
                try {
                    tVar.f4234c = iArr;
                    ((s2) ((g1) tVar.f4236e)).j(t.b(iArr));
                    tVar.f4235d = iArr2;
                    ((s2) ((g1) tVar.f4237f)).j(t.c(iArr, iArr2));
                    androidx.compose.runtime.snapshots.q.j(fVarD2, fVarG2, function1E);
                } catch (Throwable th) {
                    androidx.compose.runtime.snapshots.q.j(fVarD2, fVarG2, function1E);
                    throw th;
                }
            }
            if (this.p != -1 && !list2.isEmpty()) {
                int i3 = ((s) CollectionsKt.U(list)).f4221a;
                int i4 = ((s) CollectionsKt.c0(list)).f4221a;
                int i5 = this.p;
                if (i3 > i5 || i5 > i4) {
                    this.p = -1;
                    b0 b0Var = this.q;
                    Object[] objArr = b0Var.f2179c;
                    long[] jArr = b0Var.f2178a;
                    int length = jArr.length - 2;
                    if (length >= 0) {
                        int i6 = 0;
                        while (true) {
                            long j2 = jArr[i6];
                            if ((((~j2) << 7) & j2 & (-9187201950435737472L)) == -9187201950435737472L) {
                                if (i6 != length) {
                                    break;
                                    break;
                                }
                                i6++;
                            } else {
                                int i7 = 8 - ((~(i6 - length)) >>> 31);
                                for (int i8 = 0; i8 < i7; i8++) {
                                    if ((j2 & 255) < 128) {
                                        ((b1) objArr[(i6 << 3) + i8]).cancel();
                                    }
                                    j2 >>= 8;
                                }
                                if (i7 != 8) {
                                    break;
                                } else if (i6 != length) {
                                    break;
                                } else {
                                    i6++;
                                }
                            }
                        }
                    }
                    b0Var.c();
                }
            }
        }
        ((w2) this.f4249g).setValue(Boolean.valueOf(iArr[0] != 0 || iArr2[0] > 0));
        ((w2) this.f4248f).setValue(Boolean.valueOf(qVar.f4212f));
        if (z) {
            e1Var.e(qVar.f4211e, qVar.f4217k, qVar.t);
        }
    }

    public final q g() {
        return (q) ((w2) this.f4246d).getValue();
    }

    public final void h(float f2, q qVar) {
        b0 b0Var;
        int iO;
        long jH;
        if (!this.f4254l || qVar.f4219m.isEmpty()) {
            return;
        }
        boolean z = f2 < in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        List list = qVar.f4219m;
        int i2 = z ? ((s) CollectionsKt.c0(list)).f4221a : ((s) CollectionsKt.U(list)).f4221a;
        if (i2 == this.p) {
            return;
        }
        this.p = i2;
        int[] iArr = androidx.collection.r.f2192a;
        androidx.collection.c0 c0Var = new androidx.collection.c0();
        int[] iArr2 = (int[]) qVar.f4215i.b;
        int length = iArr2.length;
        int i3 = 0;
        while (true) {
            b0Var = this.q;
            if (i3 >= length) {
                break;
            }
            j jVar = this.f4247e;
            if (z) {
                iO = i2 + 1;
                int length2 = jVar.f4173a + ((int[]) jVar.b).length;
                while (true) {
                    if (iO >= length2) {
                        iO = jVar.f4173a + ((int[]) jVar.b).length;
                        break;
                    } else if (jVar.f(iO, i3)) {
                        break;
                    } else {
                        iO++;
                    }
                }
            } else {
                iO = jVar.o(i2, i3);
            }
            int i4 = iO;
            if (i4 < 0 || i4 >= qVar.f4218l || c0Var.c(i4)) {
                break;
            }
            c0Var.b[c0Var.d(i4)] = i4;
            if (!b0Var.a(i4)) {
                qVar.f4216j.G(i4);
                int i5 = iArr2[i3];
                if (qVar.u == Orientation.Vertical) {
                    if (i5 < 0) {
                        androidx.compose.ui.unit.j.a("width must be >= 0");
                    }
                    jH = androidx.compose.ui.unit.c.h(i5, i5, 0, Integer.MAX_VALUE);
                } else {
                    if (i5 < 0) {
                        androidx.compose.ui.unit.j.a("height must be >= 0");
                    }
                    jH = androidx.compose.ui.unit.c.h(0, Integer.MAX_VALUE, i5, i5);
                }
                b0Var.i(i4, this.f4255m.a(i4, jH, true, null));
            }
            i3++;
            i2 = i4;
        }
        long[] jArr = b0Var.f2178a;
        int length3 = jArr.length - 2;
        if (length3 < 0) {
            return;
        }
        int i6 = 0;
        while (true) {
            long j2 = jArr[i6];
            if ((((~j2) << 7) & j2 & (-9187201950435737472L)) != -9187201950435737472L) {
                int i7 = 8 - ((~(i6 - length3)) >>> 31);
                for (int i8 = 0; i8 < i7; i8++) {
                    if ((255 & j2) < 128) {
                        int i9 = (i6 << 3) + i8;
                        int i10 = b0Var.b[i9];
                        b1 b1Var = (b1) b0Var.f2179c[i9];
                        boolean zC = c0Var.c(i10);
                        if (!zC) {
                            b1Var.cancel();
                        }
                        if (!zC) {
                            b0Var.h(i9);
                        }
                    }
                    j2 >>= 8;
                }
                if (i7 != 8) {
                    return;
                }
            }
            if (i6 == length3) {
                return;
            } else {
                i6++;
            }
        }
    }
}
