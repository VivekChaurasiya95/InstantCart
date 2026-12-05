package androidx.compose.foundation.lazy.grid;

import androidx.compose.foundation.MutatePriority;
import androidx.compose.foundation.gestures.f1;
import androidx.compose.foundation.k2;
import androidx.compose.foundation.lazy.b0;
import androidx.compose.foundation.lazy.c0;
import androidx.compose.foundation.lazy.layout.c1;
import androidx.compose.foundation.lazy.layout.e1;
import androidx.compose.foundation.lazy.layout.k0;
import androidx.compose.foundation.lazy.layout.z0;
import androidx.compose.foundation.o1;
import androidx.compose.runtime.h1;
import androidx.compose.runtime.s2;
import androidx.compose.runtime.w0;
import androidx.compose.runtime.w2;
import androidx.compose.ui.node.f0;
import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes3.dex */
public final class y implements f1 {
    public static final androidx.work.impl.model.e w = com.google.android.gms.dynamite.f.z0(new k2(3), new o(1));

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final t f3880a;
    public boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public p f3881c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final androidx.compose.foundation.lazy.z f3882d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final h1 f3883e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final androidx.compose.foundation.interaction.l f3884f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public float f3885g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final androidx.compose.foundation.gestures.l f3886h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final boolean f3887i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public f0 f3888j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final c0 f3889k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final androidx.compose.foundation.lazy.layout.d f3890l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final k0 f3891m;
    public final f.b n;
    public final c1 o;
    public final com.google.android.gms.auth.api.signin.internal.h p;
    public final z0 q;
    public final h1 r;
    public final h1 s;
    public final h1 t;
    public final h1 u;
    public final e1 v;

    public y(int i2, int i3, t tVar) {
        this.f3880a = tVar;
        int i4 = 1;
        this.f3882d = new androidx.compose.foundation.lazy.z(i2, i3, 1);
        this.f3883e = androidx.compose.runtime.t.o(z.f3892a, w0.f6820c);
        this.f3884f = new androidx.compose.foundation.interaction.l();
        this.f3886h = new androidx.compose.foundation.gestures.l(new o1(this, 7));
        this.f3887i = true;
        this.f3889k = new c0(this, i4);
        this.f3890l = new androidx.compose.foundation.lazy.layout.d();
        this.f3891m = new k0();
        this.n = new f.b(13);
        this.o = new c1(new b0(this, i2, i4));
        this.p = new com.google.android.gms.auth.api.signin.internal.h(this, 13);
        this.q = new z0();
        this.r = androidx.compose.foundation.lazy.layout.r.f();
        this.s = androidx.compose.foundation.lazy.layout.r.f();
        Boolean bool = Boolean.FALSE;
        this.t = androidx.compose.runtime.t.p(bool);
        this.u = androidx.compose.runtime.t.p(bool);
        this.v = new e1();
    }

    public static void i(y yVar) {
        if (yVar.f3886h.a()) {
            kotlinx.coroutines.n.w(((p) ((w2) yVar.f3883e).getValue()).f3844h, null, null, new LazyGridState$requestScrollToItem$1(yVar, null), 3);
        }
        yVar.k(0, 0, false);
    }

    @Override // androidx.compose.foundation.gestures.f1
    public final boolean a() {
        return this.f3886h.a();
    }

    @Override // androidx.compose.foundation.gestures.f1
    public final boolean b() {
        return ((Boolean) ((w2) this.u).getValue()).booleanValue();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0069, code lost:
    
        if (r6.f3886h.c(r7, r8, r0) == r1) goto L23;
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
        LazyGridState$scroll$1 lazyGridState$scroll$1;
        Function2 function3;
        if (dVar instanceof LazyGridState$scroll$1) {
            lazyGridState$scroll$1 = (LazyGridState$scroll$1) dVar;
            int i2 = lazyGridState$scroll$1.f3784e;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                lazyGridState$scroll$1.f3784e = i2 - Integer.MIN_VALUE;
            } else {
                lazyGridState$scroll$1 = new LazyGridState$scroll$1(this, dVar);
            }
        } else {
            lazyGridState$scroll$1 = new LazyGridState$scroll$1(this, dVar);
        }
        Object obj = lazyGridState$scroll$1.f3782c;
        Object obj2 = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = lazyGridState$scroll$1.f3784e;
        if (i3 == 0) {
            kotlin.l.b(obj);
            function3 = function2;
            if (((w2) this.f3883e).getValue() == z.f3892a) {
                lazyGridState$scroll$1.f3781a = mutatePriority;
                lazyGridState$scroll$1.b = (SuspendLambda) function2;
                lazyGridState$scroll$1.f3784e = 1;
                function3 = function2;
                if (this.f3890l.r(lazyGridState$scroll$1) != obj2) {
                }
            }
            return obj2;
        }
        if (i3 == 1) {
            Function2 function4 = (Function2) lazyGridState$scroll$1.b;
            mutatePriority = lazyGridState$scroll$1.f3781a;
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
        lazyGridState$scroll$1.f3781a = null;
        lazyGridState$scroll$1.b = null;
        lazyGridState$scroll$1.f3784e = 2;
    }

    @Override // androidx.compose.foundation.gestures.f1
    public final boolean d() {
        return ((Boolean) ((w2) this.t).getValue()).booleanValue();
    }

    @Override // androidx.compose.foundation.gestures.f1
    public final float e(float f2) {
        return this.f3886h.e(f2);
    }

    public final Object f(int i2, int i3, kotlin.coroutines.d dVar) {
        Object objC = c(MutatePriority.Default, new LazyGridState$animateScrollToItem$2(this, i2, i3, null), dVar);
        return objC == CoroutineSingletons.COROUTINE_SUSPENDED ? objC : Unit.f87273a;
    }

    public final void g(p pVar, boolean z, boolean z2) {
        q qVar;
        q qVar2;
        q qVar3;
        List list = pVar.f3849m;
        r rVar = pVar.f3838a;
        int i2 = pVar.b;
        this.o.f3952e = list.size();
        Object obj = null;
        obj = null;
        androidx.compose.foundation.lazy.z zVar = this.f3882d;
        e1 e1Var = this.v;
        if (!z && this.b) {
            this.f3881c = pVar;
            androidx.compose.runtime.snapshots.f fVarD = androidx.compose.runtime.snapshots.q.d();
            Function1 function1E = fVarD != null ? fVarD.e() : null;
            androidx.compose.runtime.snapshots.f fVarG = androidx.compose.runtime.snapshots.q.g(fVarD);
            try {
                if (e1Var.c() && i2 == zVar.b() && rVar != null && (qVar3 = (q) kotlin.collections.x.y(rVar.b)) != null && qVar3.f3850a == zVar.a()) {
                    e1Var.d();
                }
                return;
            } finally {
                androidx.compose.runtime.snapshots.q.j(fVarD, fVarG, function1E);
            }
        }
        if (z) {
            this.b = true;
        }
        this.f3885g -= pVar.f3840d;
        ((w2) this.f3883e).setValue(pVar);
        int i3 = 0;
        ((w2) this.u).setValue(Boolean.valueOf(((rVar != null ? rVar.f3862a : 0) == 0 && i2 == 0) ? false : true));
        ((w2) this.t).setValue(Boolean.valueOf(pVar.f3839c));
        if (z2) {
            zVar.getClass();
            if (!(((float) i2) >= in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO)) {
                androidx.compose.foundation.internal.a.c("scrollOffset should be non-negative");
            }
            ((s2) zVar.f4288c).j(i2);
        } else {
            zVar.getClass();
            if (rVar != null && (qVar2 = (q) kotlin.collections.x.y(rVar.b)) != null) {
                obj = qVar2.b;
            }
            zVar.f4290e = obj;
            if (zVar.f4289d || pVar.p > 0) {
                zVar.f4289d = true;
                if (!(((float) i2) >= in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO)) {
                    androidx.compose.foundation.internal.a.c("scrollOffset should be non-negative (" + i2 + ')');
                }
                if (rVar != null && (qVar = (q) kotlin.collections.x.y(rVar.b)) != null) {
                    i3 = qVar.f3850a;
                }
                zVar.c(i3, i2);
            }
            if (this.f3887i) {
                this.f3880a.e(this.p, pVar);
            }
        }
        if (z) {
            e1Var.e(pVar.f3842f, pVar.f3845i, pVar.f3844h);
        }
    }

    public final p h() {
        return (p) ((w2) this.f3883e).getValue();
    }

    public final Object j(int i2, int i3, kotlin.coroutines.d dVar) {
        Object objC = c(MutatePriority.Default, new LazyGridState$scrollToItem$2(this, i2, i3, null), dVar);
        return objC == CoroutineSingletons.COROUTINE_SUSPENDED ? objC : Unit.f87273a;
    }

    public final void k(int i2, int i3, boolean z) {
        androidx.compose.foundation.lazy.z zVar = this.f3882d;
        if (zVar.a() != i2 || zVar.b() != i3) {
            k0 k0Var = this.f3891m;
            k0Var.e();
            k0Var.b = null;
            k0Var.f4012c = -1;
            Object obj = this.f3880a;
            androidx.compose.foundation.lazy.layout.f fVar = obj instanceof androidx.compose.foundation.lazy.layout.f ? (androidx.compose.foundation.lazy.layout.f) obj : null;
            if (fVar != null) {
                fVar.m();
            }
        }
        zVar.c(i2, i3);
        zVar.f4290e = null;
        if (!z) {
            androidx.compose.foundation.lazy.layout.r.j(this.s);
            return;
        }
        f0 f0Var = this.f3888j;
        if (f0Var != null) {
            f0Var.k();
        }
    }

    public y(int i2, int i3) {
        this(i2, i3, new androidx.compose.foundation.lazy.a(1));
    }

    public y(androidx.compose.foundation.lazy.layout.l lVar, int i2, int i3) {
        this(i2, i3, new androidx.compose.foundation.lazy.h(lVar, 1));
    }
}
