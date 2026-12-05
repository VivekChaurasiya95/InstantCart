package androidx.compose.animation.core;

import androidx.compose.runtime.w2;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final x1 f2471a;
    public final Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final j f2472c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final androidx.compose.runtime.h1 f2473d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final androidx.compose.runtime.h1 f2474e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final p0 f2475f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final o f2476g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final o f2477h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final o f2478i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final o f2479j;

    public b(Object obj, x1 x1Var, Object obj2) {
        this.f2471a = x1Var;
        this.b = obj2;
        j jVar = new j(x1Var, obj, null, 60);
        this.f2472c = jVar;
        this.f2473d = androidx.compose.runtime.t.p(Boolean.FALSE);
        this.f2474e = androidx.compose.runtime.t.p(obj);
        this.f2475f = new p0();
        new x0(obj2);
        o oVar = jVar.f2572c;
        boolean z = oVar instanceof k;
        o oVar2 = z ? c.f2484e : oVar instanceof l ? c.f2485f : oVar instanceof m ? c.f2486g : c.f2487h;
        this.f2476g = oVar2;
        o oVar3 = z ? c.f2481a : oVar instanceof l ? c.b : oVar instanceof m ? c.f2482c : c.f2483d;
        this.f2477h = oVar3;
        this.f2478i = oVar2;
        this.f2479j = oVar3;
    }

    public static final Object a(b bVar, Object obj) {
        x1 x1Var = bVar.f2471a;
        o oVar = bVar.f2479j;
        o oVar2 = bVar.f2478i;
        if (!Intrinsics.e(oVar2, bVar.f2476g) || !Intrinsics.e(oVar, bVar.f2477h)) {
            o oVar3 = (o) x1Var.f2695a.invoke(obj);
            int iB = oVar3.b();
            boolean z = false;
            for (int i2 = 0; i2 < iB; i2++) {
                if (oVar3.a(i2) < oVar2.a(i2) || oVar3.a(i2) > oVar.a(i2)) {
                    oVar3.e(kotlin.ranges.r.c(oVar3.a(i2), oVar2.a(i2), oVar.a(i2)), i2);
                    z = true;
                }
            }
            if (z) {
                return x1Var.b.invoke(oVar3);
            }
        }
        return obj;
    }

    public static final void b(b bVar) {
        j jVar = bVar.f2472c;
        jVar.f2572c.d();
        jVar.f2573d = Long.MIN_VALUE;
        ((w2) bVar.f2473d).setValue(Boolean.FALSE);
    }

    public static Object c(b bVar, Object obj, i iVar, Float f2, Function1 function1, kotlin.coroutines.d dVar, int i2) {
        Object objInvoke = f2;
        if ((i2 & 4) != 0) {
            objInvoke = bVar.f2471a.b.invoke(bVar.f2472c.f2572c);
        }
        Object obj2 = objInvoke;
        if ((i2 & 8) != 0) {
            function1 = null;
        }
        Function1 function2 = function1;
        return p0.a(bVar.f2475f, new Animatable$runAnimation$2(bVar, obj2, r.a(iVar, bVar.f2471a, bVar.d(), obj, obj2), bVar.f2472c.f2573d, function2, null), dVar);
    }

    public final Object d() {
        return ((w2) this.f2472c.b).getValue();
    }

    public final boolean e() {
        return ((Boolean) ((w2) this.f2473d).getValue()).booleanValue();
    }

    public final Object f(Object obj, kotlin.coroutines.d dVar) {
        Object objA = p0.a(this.f2475f, new Animatable$snapTo$2(this, obj, null), dVar);
        return objA == CoroutineSingletons.COROUTINE_SUSPENDED ? objA : Unit.f87273a;
    }

    public final Object g(SuspendLambda suspendLambda) {
        Object objA = p0.a(this.f2475f, new Animatable$stop$2(this, null), suspendLambda);
        return objA == CoroutineSingletons.COROUTINE_SUSPENDED ? objA : Unit.f87273a;
    }

    public /* synthetic */ b(Object obj, x1 x1Var, Object obj2, int i2) {
        this(obj, x1Var, (i2 & 4) != 0 ? null : obj2);
    }
}
