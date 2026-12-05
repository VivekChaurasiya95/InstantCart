package com.bureau.devicefingerprint.tools;

import defpackage.b2;
import defpackage.e;
import defpackage.o1;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.c;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;
import kotlin.l;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a\u0015\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000¢\u0006\u0004\b\u0003\u0010\u0004\u001aG\u0010\u000b\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u00052\u000e\b\u0004\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\u00062\u0006\u0010\b\u001a\u00028\u00002\u0014\b\u0006\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\tH\u0086\bø\u0001\u0000¢\u0006\u0004\b\u000b\u0010\f\u001a?\u0010\u000b\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u00052\u000e\b\u0004\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\u00062\u0014\b\u0004\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00028\u00000\tH\u0086\bø\u0001\u0000¢\u0006\u0004\b\u000b\u0010\r\u001a#\u0010\u000b\u001a\u00020\u00022\u000e\b\u0004\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00020\u0006H\u0086\bø\u0001\u0000¢\u0006\u0004\b\u000b\u0010\u000e\u001ag\u0010\u0012\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u00052\u001e\b\u0004\u0010\u0007\u001a\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u000f\u0012\u0006\u0012\u0004\u0018\u00010\u00100\t2\u0006\u0010\b\u001a\u00028\u00002$\b\u0004\u0010\n\u001a\u001e\b\u0001\u0012\u0004\u0012\u00020\u0000\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u000f\u0012\u0006\u0012\u0004\u0018\u00010\u00100\u0011H\u0086Hø\u0001\u0001¢\u0006\u0004\b\u0012\u0010\u0013\u001a_\u0010\u0012\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u00052\u001e\b\u0004\u0010\u0007\u001a\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u000f\u0012\u0006\u0012\u0004\u0018\u00010\u00100\t2$\b\u0004\u0010\n\u001a\u001e\b\u0001\u0012\u0004\u0012\u00020\u0000\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u000f\u0012\u0006\u0012\u0004\u0018\u00010\u00100\u0011H\u0086Hø\u0001\u0001¢\u0006\u0004\b\u0012\u0010\u0014\u001a3\u0010\u0012\u001a\u00020\u00022\u001e\b\u0004\u0010\u0007\u001a\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u000f\u0012\u0006\u0012\u0004\u0018\u00010\u00100\tH\u0086Hø\u0001\u0001¢\u0006\u0004\b\u0012\u0010\u0015\u0082\u0002\u000b\n\u0005\b\u009920\u0001\n\u0002\b\u0019¨\u0006\u0016"}, d2 = {"", "th", "", "logError", "(Ljava/lang/Throwable;)V", "T", "Lkotlin/Function0;", "onTry", "defaultValue", "Lkotlin/Function1;", "onCatch", "executeSafe", "(Lkotlin/jvm/functions/Function0;Ljava/lang/Object;Lkotlin/jvm/functions/Function1;)Ljava/lang/Object;", "(Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;)Ljava/lang/Object;", "(Lkotlin/jvm/functions/Function0;)V", "Lkotlin/coroutines/d;", "", "Lkotlin/Function2;", "executeSafeAndSuspend", "(Lkotlin/jvm/functions/Function1;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/d;)Ljava/lang/Object;", "(Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/d;)Ljava/lang/Object;", "(Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/d;)Ljava/lang/Object;", "devicefingerprint_release"}, k = 2, mv = {1, 6, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class ExceptionSafeExecutorKt {

    public static final class LPT9 extends Lambda implements Function1<Throwable, Unit> {
        public static final LPT9 b = new LPT9(1);

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            ((Throwable) obj).getClass();
            return Unit.f87273a;
        }
    }

    @c(c = "com.bureau.devicefingerprint.tools.ExceptionSafeExecutorKt", f = "ExceptionSafeExecutor.kt", l = {53, 56}, m = "executeSafeAndSuspend")
    public static final class a0b1c2<T> extends ContinuationImpl {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public Object f15736a;
        public /* synthetic */ Object b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f15737c;

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.b = obj;
            this.f15737c |= Integer.MIN_VALUE;
            return ExceptionSafeExecutorKt.executeSafeAndSuspend(null, null, null, this);
        }
    }

    @c(c = "com.bureau.devicefingerprint.tools.ExceptionSafeExecutorKt", f = "ExceptionSafeExecutor.kt", l = {65, 68}, m = "executeSafeAndSuspend")
    public static final class key<T> extends ContinuationImpl {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public /* synthetic */ Object f15738a;
        public int b;

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.f15738a = obj;
            this.b |= Integer.MIN_VALUE;
            return ExceptionSafeExecutorKt.executeSafeAndSuspend(null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.bureau.devicefingerprint.tools.ExceptionSafeExecutorKt$while, reason: invalid class name */
    @c(c = "com.bureau.devicefingerprint.tools.ExceptionSafeExecutorKt", f = "ExceptionSafeExecutor.kt", l = {81}, m = "executeSafeAndSuspend")
    public static final class Cwhile extends ContinuationImpl {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public /* synthetic */ Object f15739a;
        public int b;

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.f15739a = obj;
            this.b |= Integer.MIN_VALUE;
            return ExceptionSafeExecutorKt.executeSafeAndSuspend(null, this);
        }
    }

    public static final <T> T executeSafe(@NotNull Function0<? extends T> function0, @NotNull Function1<? super Throwable, ? extends T> function1) {
        function0.getClass();
        function1.getClass();
        try {
            return (T) function0.invoke();
        } catch (Throwable th) {
            logError(th);
            return (T) function1.invoke(th);
        }
    }

    public static /* synthetic */ Object executeSafe$default(Function0 function0, Object obj, Function1 function1, int i2, Object obj2) {
        if ((i2 & 4) != 0) {
            function1 = LPT9.b;
        }
        function0.getClass();
        function1.getClass();
        try {
            return function0.invoke();
        } catch (Throwable th) {
            logError(th);
            function1.invoke(th);
            return obj;
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final <T> Object executeSafeAndSuspend(@NotNull Function1<? super d<? super T>, ? extends Object> function1, T t, @NotNull Function2<? super Throwable, ? super d<? super Unit>, ? extends Object> function2, @NotNull d<? super T> dVar) {
        a0b1c2 a0b1c2Var;
        if (dVar instanceof a0b1c2) {
            a0b1c2Var = (a0b1c2) dVar;
            int i2 = a0b1c2Var.f15737c;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                a0b1c2Var.f15737c = i2 - Integer.MIN_VALUE;
            } else {
                a0b1c2Var = new a0b1c2(dVar);
            }
        } else {
            a0b1c2Var = new a0b1c2(dVar);
        }
        Object obj = a0b1c2Var.b;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = a0b1c2Var.f15737c;
        try {
            if (i3 == 0) {
                l.b(obj);
                a0b1c2Var.f15736a = t;
                a0b1c2Var.L$1 = function2;
                a0b1c2Var.f15737c = 1;
                Object objInvoke = function1.invoke(a0b1c2Var);
                return objInvoke == coroutineSingletons ? coroutineSingletons : objInvoke;
            }
            if (i3 == 1) {
                Object obj2 = a0b1c2Var.f15736a;
                l.b(obj);
                return obj;
            }
            if (i3 != 2) {
                e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            Object obj3 = a0b1c2Var.f15736a;
            l.b(obj);
            return obj3;
        } catch (Throwable th) {
            logError(th);
            a0b1c2Var.f15736a = t;
            a0b1c2Var.L$1 = null;
            a0b1c2Var.f15737c = 2;
            if (function2.invoke(th, a0b1c2Var) != coroutineSingletons) {
                return t;
            }
        }
    }

    private static final <T> Object executeSafeAndSuspend$$forInline(Function1<? super d<? super T>, ? extends Object> function1, Function2<? super Throwable, ? super d<? super T>, ? extends Object> function2, d<? super T> dVar) {
        try {
            return function1.invoke(dVar);
        } catch (Throwable th) {
            logError(th);
            return function2.invoke(th, dVar);
        }
    }

    public static final void logError(@NotNull Throwable th) {
        th.getClass();
        b2.z.getClass();
        o1 o1Var = b2.C;
        if (o1Var != null) {
            o1Var.b("HandledCrash", th);
        }
    }

    public static final <T> T executeSafe(@NotNull Function0<? extends T> function0, T t, @NotNull Function1<? super Throwable, Unit> function1) {
        function0.getClass();
        function1.getClass();
        try {
            return (T) function0.invoke();
        } catch (Throwable th) {
            logError(th);
            function1.invoke(th);
            return t;
        }
    }

    private static final Object executeSafeAndSuspend$$forInline(Function1<? super d<? super Unit>, ? extends Object> function1, d<? super Unit> dVar) {
        try {
            function1.invoke(dVar);
        } catch (Throwable th) {
            logError(th);
        }
        return Unit.f87273a;
    }

    public static final void executeSafe(@NotNull Function0<Unit> function0) {
        function0.getClass();
        try {
            function0.invoke();
        } catch (Throwable th) {
            logError(th);
        }
    }

    private static final <T> Object executeSafeAndSuspend$$forInline(Function1<? super d<? super T>, ? extends Object> function1, T t, Function2<? super Throwable, ? super d<? super Unit>, ? extends Object> function2, d<? super T> dVar) {
        try {
            return function1.invoke(dVar);
        } catch (Throwable th) {
            logError(th);
            function2.invoke(th, dVar);
            return t;
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object executeSafeAndSuspend(@NotNull Function1<? super d<? super Unit>, ? extends Object> function1, @NotNull d<? super Unit> dVar) {
        Cwhile cwhile;
        if (dVar instanceof Cwhile) {
            cwhile = (Cwhile) dVar;
            int i2 = cwhile.b;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                cwhile.b = i2 - Integer.MIN_VALUE;
            } else {
                cwhile = new Cwhile(dVar);
            }
        } else {
            cwhile = new Cwhile(dVar);
        }
        Object obj = cwhile.f15739a;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = cwhile.b;
        try {
            if (i3 == 0) {
                l.b(obj);
                cwhile.L$0 = Unit.f87273a;
                cwhile.b = 1;
                if (function1.invoke(cwhile) == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i3 != 1) {
                    e.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                l.b(obj);
            }
        } catch (Throwable th) {
            logError(th);
        }
        return Unit.f87273a;
    }

    /* JADX WARN: Code duplicated, block: B:27:0x0058 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final <T> Object executeSafeAndSuspend(@NotNull Function1<? super d<? super T>, ? extends Object> function1, @NotNull Function2<? super Throwable, ? super d<? super T>, ? extends Object> function2, @NotNull d<? super T> dVar) {
        key keyVar;
        if (dVar instanceof key) {
            keyVar = (key) dVar;
            int i2 = keyVar.b;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                keyVar.b = i2 - Integer.MIN_VALUE;
            } else {
                keyVar = new key(dVar);
            }
        } else {
            keyVar = new key(dVar);
        }
        Object objInvoke = keyVar.f15738a;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = keyVar.b;
        try {
            if (i3 == 0) {
                l.b(objInvoke);
                keyVar.L$0 = function2;
                keyVar.b = 1;
                Object objInvoke2 = function1.invoke(keyVar);
                if (objInvoke2 == coroutineSingletons) {
                    return coroutineSingletons;
                }
                return objInvoke2;
            }
            if (i3 == 1) {
                l.b(objInvoke);
                return objInvoke;
            }
            if (i3 == 2) {
                l.b(objInvoke);
                return objInvoke;
            }
            e.f("call to 'resume' before 'invoke' with coroutine");
            return null;
        } catch (Throwable th) {
            logError(th);
            keyVar.L$0 = null;
            keyVar.b = 2;
            objInvoke = function2.invoke(th, keyVar);
            if (objInvoke == coroutineSingletons) {
                return coroutineSingletons;
            }
        }
    }
}
