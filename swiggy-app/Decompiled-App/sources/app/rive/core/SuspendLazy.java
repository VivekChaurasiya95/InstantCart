package app.rive.core;

import androidx.work.impl.model.p;
import com.payu.threedsbase.constants.APIConstants;
import defpackage.e;
import in.swiggy.android.tejas.oldapi.models.order.t;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.c;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.l;
import kotlinx.coroutines.sync.a;
import org.bouncycastle.crypto.agreement.jpake.JPAKEParticipant;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002B%\u0012\u001c\u0010\u0005\u001a\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00028\u0000H\u0086@¢\u0006\u0004\b\b\u0010\tR*\u0010\u0005\u001a\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\nR\u001c\u0010\f\u001a\b\u0012\u0004\u0012\u00028\u00000\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\f\u0010\rR\u0014\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"Lapp/rive/core/SuspendLazy;", "T", "", "Lkotlin/Function1;", "Lkotlin/coroutines/d;", t.TYPE_BLOCK, "<init>", "(Lkotlin/jvm/functions/Function1;)V", "await", "(Lkotlin/coroutines/d;)Ljava/lang/Object;", "Lkotlin/jvm/functions/Function1;", "Lapp/rive/core/DeferredResult;", APIConstants.PAYMENT_API_RESULT, "Lapp/rive/core/DeferredResult;", "Lkotlinx/coroutines/sync/a;", "mutex", "Lkotlinx/coroutines/sync/a;", "kotlin_release"}, k = 1, mv = {1, 9, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class SuspendLazy<T> {
    public static final int $stable = 8;

    @NotNull
    private final Function1<d<? super T>, Object> block;

    @NotNull
    private final a mutex;

    @NotNull
    private volatile DeferredResult<? extends T> result;

    /* JADX INFO: renamed from: app.rive.core.SuspendLazy$await$1, reason: invalid class name */
    @c(c = "app.rive.core.SuspendLazy", f = "SuspendLazy.kt", l = {JPAKEParticipant.STATE_ROUND_3_CREATED, 43}, m = "await")
    @Metadata(k = 3, mv = {1, 9, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;
        final /* synthetic */ SuspendLazy<T> this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(SuspendLazy<T> suspendLazy, d<? super AnonymousClass1> dVar) {
            super(dVar);
            this.this$0 = suspendLazy;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return this.this$0.await(this);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public SuspendLazy(@NotNull Function1<? super d<? super T>, ? extends Object> function1) {
        function1.getClass();
        this.block = function1;
        this.result = DeferredResult.Uninitialized.INSTANCE;
        this.mutex = kotlinx.coroutines.sync.d.a();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object await(@NotNull d<? super T> dVar) throws Throwable {
        AnonymousClass1 anonymousClass1;
        a aVar;
        SuspendLazy<T> suspendLazy;
        a aVar2;
        Throwable th;
        Object value;
        if (dVar instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) dVar;
            int i2 = anonymousClass1.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label = i2 - Integer.MIN_VALUE;
            } else {
                anonymousClass1 = new AnonymousClass1(this, dVar);
            }
        } else {
            anonymousClass1 = new AnonymousClass1(this, dVar);
        }
        Object obj = anonymousClass1.result;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = anonymousClass1.label;
        try {
            if (i3 == 0) {
                l.b(obj);
                DeferredResult<? extends T> deferredResult = this.result;
                if (deferredResult instanceof DeferredResult.Success) {
                    return ((DeferredResult.Success) deferredResult).getValue();
                }
                if (deferredResult instanceof DeferredResult.Failure) {
                    throw ((DeferredResult.Failure) deferredResult).getError();
                }
                if (!Intrinsics.e(deferredResult, DeferredResult.Uninitialized.INSTANCE)) {
                    p.j();
                    return null;
                }
                aVar = this.mutex;
                anonymousClass1.L$0 = this;
                anonymousClass1.L$1 = aVar;
                anonymousClass1.label = 1;
                if (aVar.a(anonymousClass1) != coroutineSingletons) {
                }
                return coroutineSingletons;
            }
            if (i3 != 1) {
                if (i3 != 2) {
                    e.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                aVar2 = (a) anonymousClass1.L$1;
                suspendLazy = (SuspendLazy) anonymousClass1.L$0;
                try {
                    l.b(obj);
                    suspendLazy.result = new DeferredResult.Success(obj);
                    Object obj2 = obj;
                    aVar = aVar2;
                    value = obj2;
                    aVar.e(null);
                    return value;
                } catch (Throwable th2) {
                    th = th2;
                    try {
                        suspendLazy.result = new DeferredResult.Failure(th);
                        throw th;
                    } catch (Throwable th3) {
                        aVar = aVar2;
                        th = th3;
                        aVar.e(null);
                        throw th;
                    }
                }
            }
            a aVar3 = (a) anonymousClass1.L$1;
            SuspendLazy<T> suspendLazy2 = (SuspendLazy) anonymousClass1.L$0;
            l.b(obj);
            aVar = aVar3;
            this = suspendLazy2;
            DeferredResult<? extends T> deferredResult2 = this.result;
            if (!(deferredResult2 instanceof DeferredResult.Success)) {
                if (deferredResult2 instanceof DeferredResult.Failure) {
                    throw ((DeferredResult.Failure) deferredResult2).getError();
                }
                if (!Intrinsics.e(deferredResult2, DeferredResult.Uninitialized.INSTANCE)) {
                    throw new NoWhenBranchMatchedException();
                }
                try {
                    Function1<d<? super T>, Object> function1 = this.block;
                    anonymousClass1.L$0 = this;
                    anonymousClass1.L$1 = aVar;
                    anonymousClass1.label = 2;
                    Object objInvoke = function1.invoke(anonymousClass1);
                    if (objInvoke != coroutineSingletons) {
                        suspendLazy = this;
                        aVar2 = aVar;
                        obj = objInvoke;
                        suspendLazy.result = new DeferredResult.Success(obj);
                        Object obj3 = obj;
                        aVar = aVar2;
                        value = obj3;
                    }
                    return coroutineSingletons;
                } catch (Throwable th4) {
                    suspendLazy = this;
                    aVar2 = aVar;
                    th = th4;
                    suspendLazy.result = new DeferredResult.Failure(th);
                    throw th;
                }
            }
            value = ((DeferredResult.Success) deferredResult2).getValue();
            aVar.e(null);
            return value;
        } catch (Throwable th5) {
            th = th5;
            aVar.e(null);
            throw th;
        }
    }
}
