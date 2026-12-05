package kotlin;

import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt$createSimpleCoroutineForSuspendFunction$1;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt$createSimpleCoroutineForSuspendFunction$2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public abstract class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final CoroutineSingletons f87275a;

    static {
        k kVar = Result.b;
        f87275a = CoroutineSingletons.COROUTINE_SUSPENDED;
    }

    public static final Object a(in.swiggy.dls.dodigitalmenu.databinding.f fVar, Unit unit) {
        Object objInvoke;
        kotlin.jvm.functions.c cVar = (kotlin.jvm.functions.c) fVar.f83356a;
        c cVar2 = new c(null);
        cVar2.f87277a = cVar;
        cVar2.b = unit;
        cVar2.f87278c = cVar2;
        CoroutineSingletons coroutineSingletons = f87275a;
        cVar2.f87279d = coroutineSingletons;
        while (true) {
            Object obj = cVar2.f87279d;
            kotlin.coroutines.d dVar = cVar2.f87278c;
            if (dVar == null) {
                l.b(obj);
                return obj;
            }
            k kVar = Result.b;
            if (Intrinsics.e(coroutineSingletons, obj)) {
                try {
                    kotlin.jvm.functions.c cVar3 = cVar2.f87277a;
                    Object obj2 = cVar2.b;
                    if (cVar3 == null) {
                        cVar3.getClass();
                        CoroutineContext context = dVar.getContext();
                        Object intrinsicsKt__IntrinsicsJvmKt$createSimpleCoroutineForSuspendFunction$1 = context == EmptyCoroutineContext.f87364a ? new IntrinsicsKt__IntrinsicsJvmKt$createSimpleCoroutineForSuspendFunction$1(dVar) : new IntrinsicsKt__IntrinsicsJvmKt$createSimpleCoroutineForSuspendFunction$2(dVar, context);
                        kotlin.jvm.internal.u.m(3, cVar3);
                        objInvoke = cVar3.invoke(cVar2, obj2, intrinsicsKt__IntrinsicsJvmKt$createSimpleCoroutineForSuspendFunction$1);
                    } else {
                        kotlin.jvm.internal.u.m(3, cVar3);
                        objInvoke = cVar3.invoke(cVar2, obj2, dVar);
                    }
                    if (objInvoke != CoroutineSingletons.COROUTINE_SUSPENDED) {
                        dVar.resumeWith(objInvoke);
                    }
                } catch (Throwable th) {
                    k kVar2 = Result.b;
                    dVar.resumeWith(new Result.Failure(th));
                }
            } else {
                cVar2.f87279d = coroutineSingletons;
                dVar.resumeWith(obj);
            }
        }
    }
}
