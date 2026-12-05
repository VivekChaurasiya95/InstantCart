package androidx.compose.animation.core;

import androidx.compose.runtime.w2;
import java.util.concurrent.CancellationException;
import kotlin.Unit;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref$ObjectRef;

/* JADX INFO: loaded from: classes3.dex */
public abstract class r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final float[] f2641a = new float[91];

    public static final f1 a(i iVar, x1 x1Var, Object obj, Object obj2, Object obj3) {
        return new f1(iVar, x1Var, obj, obj2, (o) x1Var.f2695a.invoke(obj3));
    }

    public static final Object b(float f2, float f3, float f4, i iVar, Function2 function2, ContinuationImpl continuationImpl) {
        x1 x1Var = c.f2488i;
        Float f5 = new Float(f2);
        Float f6 = new Float(f3);
        Float f7 = new Float(f4);
        Function1 function1 = x1Var.f2695a;
        o oVarC = (o) function1.invoke(f7);
        if (oVarC == null) {
            oVarC = ((o) function1.invoke(f5)).c();
        }
        o oVar = oVarC;
        Object objC = c(new j(x1Var, f5, oVar, 56), new f1(iVar, x1Var, f5, f6, oVar), Long.MIN_VALUE, new e1(0, function2), continuationImpl);
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        if (objC != coroutineSingletons) {
            objC = Unit.f87273a;
        }
        return objC == coroutineSingletons ? objC : Unit.f87273a;
    }

    /* JADX WARN: Code duplicated, block: B:65:0x015d  */
    /* JADX WARN: Code duplicated, block: B:68:0x016c  */
    /* JADX WARN: Code duplicated, block: B:8:0x0018  */
    public static final Object c(j jVar, f fVar, long j2, final Function1 function1, ContinuationImpl continuationImpl) {
        SuspendAnimationKt$animate$4 suspendAnimationKt$animate$4;
        final Ref$ObjectRef ref$ObjectRef;
        final j jVar2;
        j jVar3;
        Ref$ObjectRef ref$ObjectRef2;
        Object objV;
        Function1 function2;
        h hVar;
        h hVar2;
        Object objV2;
        final f fVar2 = fVar;
        if (continuationImpl instanceof SuspendAnimationKt$animate$4) {
            suspendAnimationKt$animate$4 = (SuspendAnimationKt$animate$4) continuationImpl;
            int i2 = suspendAnimationKt$animate$4.f2450f;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                suspendAnimationKt$animate$4.f2450f = i2 - Integer.MIN_VALUE;
            } else {
                suspendAnimationKt$animate$4 = new SuspendAnimationKt$animate$4(continuationImpl);
            }
        } else {
            suspendAnimationKt$animate$4 = new SuspendAnimationKt$animate$4(continuationImpl);
        }
        SuspendAnimationKt$animate$4 suspendAnimationKt$animate$5 = suspendAnimationKt$animate$4;
        Object obj = suspendAnimationKt$animate$5.f2449e;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = suspendAnimationKt$animate$5.f2450f;
        int i4 = 0;
        if (i3 == 0) {
            kotlin.l.b(obj);
            final Object objF = fVar2.f(0L);
            final o oVarB = fVar2.b(0L);
            ref$ObjectRef = new Ref$ObjectRef();
            if (j2 == Long.MIN_VALUE) {
                try {
                    final float fI = i(suspendAnimationKt$animate$5.getContext());
                    jVar2 = jVar;
                    try {
                        Function1 function3 = new Function1() { // from class: androidx.compose.animation.core.a1
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj2) {
                                long jLongValue = ((Long) obj2).longValue();
                                f fVar3 = fVar2;
                                x1 x1VarE = fVar3.e();
                                Object objG = fVar3.g();
                                j jVar4 = jVar2;
                                h hVar3 = new h(objF, x1VarE, oVarB, jLongValue, objG, jLongValue, new b1(1, jVar4));
                                r.h(hVar3, jLongValue, fI, fVar3, jVar4, function1);
                                ref$ObjectRef.f87429a = hVar3;
                                return Unit.f87273a;
                            }
                        };
                        ref$ObjectRef2 = ref$ObjectRef;
                        try {
                            suspendAnimationKt$animate$5.f2446a = jVar2;
                            suspendAnimationKt$animate$5.b = fVar2;
                            suspendAnimationKt$animate$5.f2447c = function1;
                            suspendAnimationKt$animate$5.f2448d = ref$ObjectRef2;
                            suspendAnimationKt$animate$5.f2450f = 1;
                            if (fVar2.a()) {
                                objV = k(function3, suspendAnimationKt$animate$5);
                            } else {
                                objV = androidx.compose.runtime.j.m(suspendAnimationKt$animate$5.getContext()).v(new d1(i4, function3), suspendAnimationKt$animate$5);
                            }
                            if (objV != coroutineSingletons) {
                                jVar3 = jVar2;
                                function2 = function1;
                                ref$ObjectRef = ref$ObjectRef2;
                            }
                            return coroutineSingletons;
                        } catch (CancellationException e2) {
                            e = e2;
                            jVar3 = jVar2;
                            ref$ObjectRef = ref$ObjectRef2;
                            hVar = (h) ref$ObjectRef.f87429a;
                            if (hVar != null) {
                                ((w2) hVar.f2551i).setValue(Boolean.FALSE);
                            }
                            hVar2 = (h) ref$ObjectRef.f87429a;
                            if (hVar2 != null) {
                                jVar3.f2575f = false;
                            }
                            throw e;
                        }
                    } catch (CancellationException e3) {
                        e = e3;
                        jVar3 = jVar2;
                        hVar = (h) ref$ObjectRef.f87429a;
                        if (hVar != null) {
                            ((w2) hVar.f2551i).setValue(Boolean.FALSE);
                        }
                        hVar2 = (h) ref$ObjectRef.f87429a;
                        if (hVar2 != null) {
                            jVar3.f2575f = false;
                        }
                        throw e;
                    }
                } catch (CancellationException e4) {
                    e = e4;
                    jVar2 = jVar;
                }
            } else {
                ref$ObjectRef2 = ref$ObjectRef;
                try {
                    h hVar3 = new h(objF, fVar2.e(), oVarB, j2, fVar2.g(), j2, new b1(i4, jVar));
                    h(hVar3, j2, i(suspendAnimationKt$animate$5.getContext()), fVar2, jVar, function1);
                    ref$ObjectRef2.f87429a = hVar3;
                    jVar3 = jVar;
                    fVar2 = fVar;
                    function2 = function1;
                    ref$ObjectRef = ref$ObjectRef2;
                } catch (CancellationException e5) {
                    e = e5;
                    jVar3 = jVar;
                    ref$ObjectRef = ref$ObjectRef2;
                    hVar = (h) ref$ObjectRef.f87429a;
                    if (hVar != null) {
                        ((w2) hVar.f2551i).setValue(Boolean.FALSE);
                    }
                    hVar2 = (h) ref$ObjectRef.f87429a;
                    if (hVar2 != null && hVar2.f2549g == jVar3.f2573d) {
                        jVar3.f2575f = false;
                    }
                    throw e;
                }
            }
        } else {
            if (i3 != 1 && i3 != 2) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ref$ObjectRef = suspendAnimationKt$animate$5.f2448d;
            function2 = suspendAnimationKt$animate$5.f2447c;
            fVar2 = suspendAnimationKt$animate$5.b;
            jVar3 = suspendAnimationKt$animate$5.f2446a;
            try {
                kotlin.l.b(obj);
            } catch (CancellationException e6) {
                e = e6;
                hVar = (h) ref$ObjectRef.f87429a;
                if (hVar != null) {
                    ((w2) hVar.f2551i).setValue(Boolean.FALSE);
                }
                hVar2 = (h) ref$ObjectRef.f87429a;
                if (hVar2 != null) {
                    jVar3.f2575f = false;
                }
                throw e;
            }
        }
        do {
            Object obj2 = ref$ObjectRef.f87429a;
            obj2.getClass();
            if (!((Boolean) ((w2) ((h) obj2).f2551i).getValue()).booleanValue()) {
                return Unit.f87273a;
            }
            Ref$ObjectRef ref$ObjectRef3 = ref$ObjectRef;
            Function1 function4 = function2;
            f fVar3 = fVar2;
            j jVar4 = jVar3;
            try {
                c1 c1Var = new c1(ref$ObjectRef3, i(suspendAnimationKt$animate$5.getContext()), fVar3, jVar4, function4);
                ref$ObjectRef = ref$ObjectRef3;
                fVar2 = fVar3;
                jVar3 = jVar4;
                function2 = function4;
                suspendAnimationKt$animate$5.f2446a = jVar3;
                suspendAnimationKt$animate$5.b = fVar2;
                suspendAnimationKt$animate$5.f2447c = function2;
                suspendAnimationKt$animate$5.f2448d = ref$ObjectRef;
                suspendAnimationKt$animate$5.f2450f = 2;
                if (fVar2.a()) {
                    objV2 = k(c1Var, suspendAnimationKt$animate$5);
                } else {
                    objV2 = androidx.compose.runtime.j.m(suspendAnimationKt$animate$5.getContext()).v(new d1(i4, c1Var), suspendAnimationKt$animate$5);
                }
            } catch (CancellationException e7) {
                e = e7;
                ref$ObjectRef = ref$ObjectRef3;
                jVar3 = jVar4;
                hVar = (h) ref$ObjectRef.f87429a;
                if (hVar != null) {
                    ((w2) hVar.f2551i).setValue(Boolean.FALSE);
                }
                hVar2 = (h) ref$ObjectRef.f87429a;
                if (hVar2 != null) {
                    jVar3.f2575f = false;
                }
                throw e;
            }
        } while (objV2 != coroutineSingletons);
        return coroutineSingletons;
    }

    public static /* synthetic */ Object d(float f2, float f3, i iVar, Function2 function2, SuspendLambda suspendLambda, int i2) {
        if ((i2 & 8) != 0) {
            iVar = c.h(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, 7);
        }
        return b(f2, f3, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, iVar, function2, suspendLambda);
    }

    public static final Object e(j jVar, u uVar, boolean z, Function1 function1, ContinuationImpl continuationImpl) {
        Object objC = c(jVar, new t(uVar, jVar.f2571a, ((w2) jVar.b).getValue(), jVar.f2572c), z ? jVar.f2573d : Long.MIN_VALUE, function1, continuationImpl);
        return objC == CoroutineSingletons.COROUTINE_SUSPENDED ? objC : Unit.f87273a;
    }

    public static final Object f(j jVar, Float f2, i iVar, boolean z, Function1 function1, ContinuationImpl continuationImpl) {
        Object objC = c(jVar, new f1(iVar, jVar.f2571a, ((w2) jVar.b).getValue(), f2, jVar.f2572c), z ? jVar.f2573d : Long.MIN_VALUE, function1, continuationImpl);
        return objC == CoroutineSingletons.COROUTINE_SUSPENDED ? objC : Unit.f87273a;
    }

    public static /* synthetic */ Object g(j jVar, Float f2, i iVar, boolean z, Function1 function1, ContinuationImpl continuationImpl, int i2) {
        if ((i2 & 2) != 0) {
            iVar = c.h(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, 7);
        }
        i iVar2 = iVar;
        if ((i2 & 4) != 0) {
            z = false;
        }
        boolean z2 = z;
        if ((i2 & 8) != 0) {
            function1 = new androidx.activity.m0(3);
        }
        return f(jVar, f2, iVar2, z2, function1, continuationImpl);
    }

    public static final void h(h hVar, long j2, float f2, f fVar, j jVar, Function1 function1) {
        long jD = f2 == in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO ? fVar.d() : (long) ((j2 - hVar.f2545c) / f2);
        hVar.f2549g = j2;
        ((w2) hVar.f2547e).setValue(fVar.f(jD));
        hVar.f2548f = fVar.b(jD);
        if (fVar.c(jD)) {
            hVar.f2550h = hVar.f2549g;
            ((w2) hVar.f2551i).setValue(Boolean.FALSE);
        }
        j(hVar, jVar);
        function1.invoke(hVar);
    }

    public static final float i(CoroutineContext coroutineContext) {
        androidx.compose.ui.r rVar = (androidx.compose.ui.r) coroutineContext.get(androidx.compose.ui.b.p);
        float fU = rVar != null ? rVar.u() : 1.0f;
        if (fU >= in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
            return fU;
        }
        q0.b("negative scale factor");
        return fU;
    }

    public static final void j(h hVar, j jVar) {
        ((w2) jVar.b).setValue(((w2) hVar.f2547e).getValue());
        o oVar = jVar.f2572c;
        o oVar2 = hVar.f2548f;
        int iB = oVar.b();
        for (int i2 = 0; i2 < iB; i2++) {
            oVar.e(oVar2.a(i2), i2);
        }
        jVar.f2574e = hVar.f2550h;
        jVar.f2573d = hVar.f2549g;
        jVar.f2575f = ((Boolean) ((w2) hVar.f2551i).getValue()).booleanValue();
    }

    public static final Object k(Function1 function1, ContinuationImpl continuationImpl) {
        if (continuationImpl.getContext().get(androidx.compose.ui.platform.r1.f8126a) == null) {
            return androidx.compose.runtime.j.m(continuationImpl.getContext()).v(function1, continuationImpl);
        }
        defpackage.e.c();
        return null;
    }
}
