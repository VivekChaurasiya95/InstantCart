package kotlin.coroutines.intrinsics;

import defpackage.e;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.d;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.RestrictedContinuationImpl;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.u;
import kotlin.l;

/* JADX INFO: loaded from: classes3.dex */
public class a {
    /* JADX WARN: Multi-variable type inference failed */
    public static d a(final Function1 function1, final d dVar) {
        dVar.getClass();
        if (function1 instanceof BaseContinuationImpl) {
            return ((BaseContinuationImpl) function1).create(dVar);
        }
        final CoroutineContext context = dVar.getContext();
        return context == EmptyCoroutineContext.f87364a ? new RestrictedContinuationImpl(dVar) { // from class: kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt$createCoroutineUnintercepted$$inlined$createCoroutineFromSuspendFunction$IntrinsicsKt__IntrinsicsJvmKt$1

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public int f87367a;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(dVar);
                dVar.getClass();
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                int i2 = this.f87367a;
                if (i2 == 0) {
                    this.f87367a = 1;
                    l.b(obj);
                    Function1 function2 = this.b;
                    u.m(1, function2);
                    return function2.invoke(this);
                }
                if (i2 != 1) {
                    e.f("This coroutine had already completed");
                    return null;
                }
                this.f87367a = 2;
                l.b(obj);
                return obj;
            }
        } : new ContinuationImpl(dVar, context, function1) { // from class: kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt$createCoroutineUnintercepted$$inlined$createCoroutineFromSuspendFunction$IntrinsicsKt__IntrinsicsJvmKt$2

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public int f87368a;
            public final /* synthetic */ Function1 b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(dVar, context);
                this.b = function1;
                dVar.getClass();
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                int i2 = this.f87368a;
                if (i2 == 0) {
                    this.f87368a = 1;
                    l.b(obj);
                    Function1 function2 = this.b;
                    u.m(1, function2);
                    return function2.invoke(this);
                }
                if (i2 != 1) {
                    e.f("This coroutine had already completed");
                    return null;
                }
                this.f87368a = 2;
                l.b(obj);
                return obj;
            }
        };
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static d b(final Function2 function2, final Object obj, final d dVar) {
        function2.getClass();
        dVar.getClass();
        if (function2 instanceof BaseContinuationImpl) {
            return ((BaseContinuationImpl) function2).create(obj, dVar);
        }
        final CoroutineContext context = dVar.getContext();
        return context == EmptyCoroutineContext.f87364a ? new RestrictedContinuationImpl(obj, dVar) { // from class: kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt$createCoroutineUnintercepted$$inlined$createCoroutineFromSuspendFunction$IntrinsicsKt__IntrinsicsJvmKt$3

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public int f87369a;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public final /* synthetic */ Object f87370c;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(dVar);
                dVar.getClass();
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj2) {
                int i2 = this.f87369a;
                if (i2 != 0) {
                    if (i2 != 1) {
                        e.f("This coroutine had already completed");
                        return null;
                    }
                    this.f87369a = 2;
                    l.b(obj2);
                    return obj2;
                }
                this.f87369a = 1;
                l.b(obj2);
                Function2 function3 = this.b;
                function3.getClass();
                u.m(2, function3);
                return function3.invoke(this.f87370c, this);
            }
        } : new ContinuationImpl(dVar, context, function2, obj) { // from class: kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt$createCoroutineUnintercepted$$inlined$createCoroutineFromSuspendFunction$IntrinsicsKt__IntrinsicsJvmKt$4

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public int f87371a;
            public final /* synthetic */ Function2 b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public final /* synthetic */ Object f87372c;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(dVar, context);
                this.b = function2;
                this.f87372c = obj;
                dVar.getClass();
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj2) {
                int i2 = this.f87371a;
                if (i2 != 0) {
                    if (i2 != 1) {
                        e.f("This coroutine had already completed");
                        return null;
                    }
                    this.f87371a = 2;
                    l.b(obj2);
                    return obj2;
                }
                this.f87371a = 1;
                l.b(obj2);
                Function2 function3 = this.b;
                function3.getClass();
                u.m(2, function3);
                return function3.invoke(this.f87372c, this);
            }
        };
    }

    public static d c(d dVar) {
        d<Object> dVarIntercepted;
        dVar.getClass();
        ContinuationImpl continuationImpl = dVar instanceof ContinuationImpl ? (ContinuationImpl) dVar : null;
        return (continuationImpl == null || (dVarIntercepted = continuationImpl.intercepted()) == null) ? dVar : dVarIntercepted;
    }

    public static Object d(Function2 function2, Object obj, d dVar) {
        function2.getClass();
        CoroutineContext context = dVar.getContext();
        Object intrinsicsKt__IntrinsicsJvmKt$createSimpleCoroutineForSuspendFunction$1 = context == EmptyCoroutineContext.f87364a ? new IntrinsicsKt__IntrinsicsJvmKt$createSimpleCoroutineForSuspendFunction$1(dVar) : new IntrinsicsKt__IntrinsicsJvmKt$createSimpleCoroutineForSuspendFunction$2(dVar, context);
        u.m(2, function2);
        return function2.invoke(obj, intrinsicsKt__IntrinsicsJvmKt$createSimpleCoroutineForSuspendFunction$1);
    }
}
