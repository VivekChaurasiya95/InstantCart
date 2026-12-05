package kotlinx.coroutines.flow.internal;

import androidx.compose.foundation.layout.b3;
import androidx.compose.foundation.text.h2;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.Unit;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0000\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u00022\u00020\u00032\u00020\u0004¨\u0006\u0005"}, d2 = {"Lkotlinx/coroutines/flow/internal/SafeCollector;", "T", "Lkotlinx/coroutines/flow/h;", "Lkotlin/coroutines/jvm/internal/ContinuationImpl;", "Lkotlin/coroutines/jvm/internal/b;", "kotlinx-coroutines-core"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class SafeCollector<T> extends ContinuationImpl implements kotlinx.coroutines.flow.h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final kotlinx.coroutines.flow.h f88013a;
    public final CoroutineContext b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f88014c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public CoroutineContext f88015d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public kotlin.coroutines.d f88016e;

    public SafeCollector(kotlinx.coroutines.flow.h hVar, CoroutineContext coroutineContext) {
        super(q.f88036a, EmptyCoroutineContext.f87364a);
        this.f88013a = hVar;
        this.b = coroutineContext;
        this.f88014c = ((Number) coroutineContext.fold(0, new h2(11))).intValue();
    }

    @Override // kotlinx.coroutines.flow.h
    public final Object emit(Object obj, kotlin.coroutines.d dVar) {
        try {
            Object objG = g(dVar, obj);
            return objG == CoroutineSingletons.COROUTINE_SUSPENDED ? objG : Unit.f87273a;
        } catch (Throwable th) {
            this.f88015d = new m(th, dVar.getContext());
            throw th;
        }
    }

    public final Object g(kotlin.coroutines.d dVar, Object obj) {
        CoroutineContext context = dVar.getContext();
        kotlinx.coroutines.n.n(context);
        CoroutineContext coroutineContext = this.f88015d;
        if (coroutineContext != context) {
            if (coroutineContext instanceof m) {
                throw new IllegalStateException(kotlin.text.r.c("\n            Flow exception transparency is violated:\n                Previous 'emit' call has thrown exception " + ((m) coroutineContext).b + ", but then emission attempt of value '" + obj + "' has been detected.\n                Emissions from 'catch' blocks are prohibited in order to avoid unspecified behaviour, 'Flow.catch' operator can be used instead.\n                For a more detailed explanation, please refer to Flow documentation.\n            ").toString());
            }
            if (((Number) context.fold(0, new b3(this, 12))).intValue() != this.f88014c) {
                throw new IllegalStateException(("Flow invariant is violated:\n\t\tFlow was collected in " + this.b + ",\n\t\tbut emission happened in " + context + ".\n\t\tPlease refer to 'flow' documentation or use 'flowOn' instead").toString());
            }
            this.f88015d = context;
        }
        this.f88016e = dVar;
        kotlin.jvm.functions.c cVar = s.f88038a;
        kotlinx.coroutines.flow.h hVar = this.f88013a;
        hVar.getClass();
        Object objInvoke = cVar.invoke(hVar, obj, this);
        if (!Intrinsics.e(objInvoke, CoroutineSingletons.COROUTINE_SUSPENDED)) {
            this.f88016e = null;
        }
        return objInvoke;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl, kotlin.coroutines.jvm.internal.b
    public final kotlin.coroutines.jvm.internal.b getCallerFrame() {
        kotlin.coroutines.d dVar = this.f88016e;
        if (dVar instanceof kotlin.coroutines.jvm.internal.b) {
            return (kotlin.coroutines.jvm.internal.b) dVar;
        }
        return null;
    }

    @Override // kotlin.coroutines.jvm.internal.ContinuationImpl, kotlin.coroutines.d
    public final CoroutineContext getContext() {
        CoroutineContext coroutineContext = this.f88015d;
        return coroutineContext == null ? EmptyCoroutineContext.f87364a : coroutineContext;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final StackTraceElement getStackTraceElement() {
        return null;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Throwable thA = Result.a(obj);
        if (thA != null) {
            this.f88015d = new m(thA, getContext());
        }
        kotlin.coroutines.d dVar = this.f88016e;
        if (dVar != null) {
            dVar.resumeWith(obj);
        }
        return CoroutineSingletons.COROUTINE_SUSPENDED;
    }
}
