package androidx.compose.foundation.lazy;

import androidx.activity.m0;
import androidx.compose.foundation.MutatePriority;
import androidx.compose.foundation.gestures.f1;
import androidx.compose.foundation.k2;
import androidx.compose.foundation.lazy.layout.c1;
import androidx.compose.foundation.lazy.layout.e1;
import androidx.compose.foundation.lazy.layout.k0;
import androidx.compose.foundation.lazy.layout.z0;
import androidx.compose.foundation.o1;
import androidx.compose.runtime.h1;
import androidx.compose.runtime.s2;
import androidx.compose.runtime.w0;
import androidx.compose.runtime.w2;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes3.dex */
public final class d0 implements f1 {
    public static final androidx.work.impl.model.e y = com.google.android.gms.dynamite.f.z0(new k2(1), new m0(29));

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final x f3756a;
    public boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public u f3757c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f3758d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final z f3759e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final h1 f3760f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final androidx.compose.foundation.interaction.l f3761g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public float f3762h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f3763i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final androidx.compose.foundation.gestures.l f3764j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final boolean f3765k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public androidx.compose.ui.node.f0 f3766l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final c0 f3767m;
    public final androidx.compose.foundation.lazy.layout.d n;
    public final k0 o;
    public final f.b p;
    public final c1 q;
    public final com.airbnb.lottie.network.d r;
    public final z0 s;
    public final h1 t;
    public final h1 u;
    public final h1 v;
    public final h1 w;
    public final e1 x;

    public d0(int i2, int i3, x xVar) {
        this.f3756a = xVar;
        int i4 = 0;
        this.f3759e = new z(i2, i3, 0);
        this.f3760f = androidx.compose.runtime.t.o(g0.f3775a, w0.f6820c);
        this.f3761g = new androidx.compose.foundation.interaction.l();
        this.f3764j = new androidx.compose.foundation.gestures.l(new o1(this, 5));
        this.f3765k = true;
        this.f3767m = new c0(this, i4);
        this.n = new androidx.compose.foundation.lazy.layout.d();
        this.o = new k0();
        this.p = new f.b(13);
        this.q = new c1(new b0(this, i2, i4));
        this.r = new com.airbnb.lottie.network.d(this, 12);
        this.s = new z0();
        this.t = androidx.compose.foundation.lazy.layout.r.f();
        Boolean bool = Boolean.FALSE;
        this.u = androidx.compose.runtime.t.p(bool);
        this.v = androidx.compose.runtime.t.p(bool);
        this.w = androidx.compose.foundation.lazy.layout.r.f();
        this.x = new e1();
    }

    public static void j(d0 d0Var, int i2) {
        if (d0Var.f3764j.a()) {
            kotlinx.coroutines.n.w(((u) ((w2) d0Var.f3760f).getValue()).f4267h, null, null, new LazyListState$requestScrollToItem$1(d0Var, null), 3);
        }
        d0Var.l(i2, 0, false);
    }

    @Override // androidx.compose.foundation.gestures.f1
    public final boolean a() {
        return this.f3764j.a();
    }

    @Override // androidx.compose.foundation.gestures.f1
    public final boolean b() {
        return ((Boolean) ((w2) this.v).getValue()).booleanValue();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0069, code lost:
    
        if (r6.f3764j.c(r7, r8, r0) == r1) goto L23;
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
        LazyListState$scroll$1 lazyListState$scroll$1;
        Function2 function3;
        if (dVar instanceof LazyListState$scroll$1) {
            lazyListState$scroll$1 = (LazyListState$scroll$1) dVar;
            int i2 = lazyListState$scroll$1.f3722e;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                lazyListState$scroll$1.f3722e = i2 - Integer.MIN_VALUE;
            } else {
                lazyListState$scroll$1 = new LazyListState$scroll$1(this, dVar);
            }
        } else {
            lazyListState$scroll$1 = new LazyListState$scroll$1(this, dVar);
        }
        Object obj = lazyListState$scroll$1.f3720c;
        Object obj2 = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = lazyListState$scroll$1.f3722e;
        if (i3 == 0) {
            kotlin.l.b(obj);
            function3 = function2;
            if (((w2) this.f3760f).getValue() == g0.f3775a) {
                lazyListState$scroll$1.f3719a = mutatePriority;
                lazyListState$scroll$1.b = (SuspendLambda) function2;
                lazyListState$scroll$1.f3722e = 1;
                function3 = function2;
                if (this.n.r(lazyListState$scroll$1) != obj2) {
                }
            }
            return obj2;
        }
        if (i3 == 1) {
            Function2 function4 = (Function2) lazyListState$scroll$1.b;
            mutatePriority = lazyListState$scroll$1.f3719a;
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
        lazyListState$scroll$1.f3719a = null;
        lazyListState$scroll$1.b = null;
        lazyListState$scroll$1.f3722e = 2;
    }

    @Override // androidx.compose.foundation.gestures.f1
    public final boolean d() {
        return ((Boolean) ((w2) this.u).getValue()).booleanValue();
    }

    @Override // androidx.compose.foundation.gestures.f1
    public final float e(float f2) {
        return this.f3764j.e(f2);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v2, types: [java.lang.Object, kotlin.Unit] */
    public final Object f(int i2, int i3, kotlin.coroutines.d dVar) {
        LazyListState$animateScrollToItem$1 lazyListState$animateScrollToItem$1;
        if (dVar instanceof LazyListState$animateScrollToItem$1) {
            lazyListState$animateScrollToItem$1 = (LazyListState$animateScrollToItem$1) dVar;
            int i4 = lazyListState$animateScrollToItem$1.f3713c;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                lazyListState$animateScrollToItem$1.f3713c = i4 - Integer.MIN_VALUE;
            } else {
                lazyListState$animateScrollToItem$1 = new LazyListState$animateScrollToItem$1(this, dVar);
            }
        } else {
            lazyListState$animateScrollToItem$1 = new LazyListState$animateScrollToItem$1(this, dVar);
        }
        Object obj = lazyListState$animateScrollToItem$1.f3712a;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i5 = lazyListState$animateScrollToItem$1.f3713c;
        try {
            if (i5 == 0) {
                kotlin.l.b(obj);
                this.f3763i = true;
                LazyListState$animateScrollToItem$2 lazyListState$animateScrollToItem$2 = new LazyListState$animateScrollToItem$2(this, i2, i3, null);
                lazyListState$animateScrollToItem$1.f3713c = 1;
                if (c(MutatePriority.Default, lazyListState$animateScrollToItem$2, lazyListState$animateScrollToItem$1) == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i5 != 1) {
                    defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                kotlin.l.b(obj);
            }
            this.f3763i = false;
            this = Unit.f87273a;
            return this;
        } catch (Throwable th) {
            this.f3763i = false;
            throw th;
        }
    }

    public final void g(u uVar, boolean z, boolean z2) {
        List list = uVar.f4270k;
        int i2 = uVar.b;
        v vVar = uVar.f4261a;
        this.q.f3952e = list.size();
        e1 e1Var = this.x;
        z zVar = this.f3759e;
        if (!z && this.b) {
            this.f3757c = uVar;
            androidx.compose.runtime.snapshots.f fVarD = androidx.compose.runtime.snapshots.q.d();
            Function1 function1E = fVarD != null ? fVarD.e() : null;
            androidx.compose.runtime.snapshots.f fVarG = androidx.compose.runtime.snapshots.q.g(fVarD);
            try {
                if (e1Var.c() && vVar != null && vVar.f4273a == zVar.a() && i2 == zVar.b()) {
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
        ((w2) this.v).setValue(Boolean.valueOf(((vVar != null ? vVar.f4273a : 0) == 0 && i2 == 0) ? false : true));
        ((w2) this.u).setValue(Boolean.valueOf(uVar.f4262c));
        this.f3762h -= uVar.f4263d;
        ((w2) this.f3760f).setValue(uVar);
        if (z2) {
            zVar.getClass();
            if (!(((float) i2) >= in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO)) {
                androidx.compose.foundation.internal.a.c("scrollOffset should be non-negative");
            }
            ((s2) zVar.f4288c).j(i2);
        } else {
            v vVar2 = (v) CollectionsKt.firstOrNull(list);
            v vVar3 = (v) CollectionsKt.d0(list);
            androidx.camera.camera2.internal.compat.a.v(vVar2 != null ? vVar2.f4273a : -1L, "firstVisibleItem:index");
            androidx.camera.camera2.internal.compat.a.v(vVar3 != null ? vVar3.f4273a : -1L, "lastVisibleItem:index");
            zVar.getClass();
            zVar.f4290e = vVar != null ? vVar.f4282k : null;
            if (zVar.f4289d || uVar.n > 0) {
                zVar.f4289d = true;
                if (!(((float) i2) >= in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO)) {
                    androidx.compose.foundation.internal.a.c("scrollOffset should be non-negative");
                }
                zVar.c(vVar != null ? vVar.f4273a : 0, i2);
            }
            if (this.f3765k) {
                this.f3756a.b(this.r, uVar);
            }
        }
        if (z) {
            e1Var.e(uVar.f4265f, uVar.f4268i, uVar.f4267h);
        }
    }

    public final int h() {
        return this.f3759e.a();
    }

    public final u i() {
        return (u) ((w2) this.f3760f).getValue();
    }

    public final Object k(int i2, int i3, kotlin.coroutines.d dVar) {
        Object objC = c(MutatePriority.Default, new LazyListState$scrollToItem$2(this, i2, i3, null), dVar);
        return objC == CoroutineSingletons.COROUTINE_SUSPENDED ? objC : Unit.f87273a;
    }

    public final void l(int i2, int i3, boolean z) {
        z zVar = this.f3759e;
        if (zVar.a() != i2 || zVar.b() != i3) {
            k0 k0Var = this.o;
            k0Var.e();
            k0Var.b = null;
            k0Var.f4012c = -1;
            Object obj = this.f3756a;
            androidx.compose.foundation.lazy.layout.f fVar = obj instanceof androidx.compose.foundation.lazy.layout.f ? (androidx.compose.foundation.lazy.layout.f) obj : null;
            if (fVar != null) {
                fVar.m();
            }
        }
        zVar.c(i2, i3);
        zVar.f4290e = null;
        if (!z) {
            androidx.compose.foundation.lazy.layout.r.j(this.t);
            return;
        }
        androidx.compose.ui.node.f0 f0Var = this.f3766l;
        if (f0Var != null) {
            f0Var.k();
        }
    }

    public d0(int i2, int i3) {
        a aVar = new a(0);
        aVar.b = -1;
        aVar.f3727d = -1;
        this(i2, i3, aVar);
    }

    public /* synthetic */ d0(int i2, int i3, int i4) {
        this((i3 & 1) != 0 ? 0 : i2, 0);
    }
}
