package io.ktor.client.engine;

import com.google.android.gms.ads.internal.client.r;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.l;
import kotlinx.coroutines.a0;
import kotlinx.coroutines.d0;
import kotlinx.coroutines.g1;

/* JADX INFO: loaded from: classes8.dex */
@kotlin.coroutines.jvm.internal.c(c = "io.ktor.client.engine.HttpClientEngine$executeWithinCallContext$2", f = "HttpClientEngine.kt", l = {183}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "Lio/ktor/client/request/f;", "<anonymous>", "(Lkotlinx/coroutines/d0;)Lio/ktor/client/request/f;"}, k = 3, mv = {2, 3, 0})
final class HttpClientEngine$executeWithinCallContext$2 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super io.ktor.client.request.f>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f85831a;
    public final /* synthetic */ a b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ r f85832c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HttpClientEngine$executeWithinCallContext$2(a aVar, r rVar, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.b = aVar;
        this.f85832c = rVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new HttpClientEngine$executeWithinCallContext$2(this.b, this.f85832c, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((HttpClientEngine$executeWithinCallContext$2) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f85831a;
        if (i2 != 0) {
            if (i2 == 1) {
                l.b(obj);
                return obj;
            }
            defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        l.b(obj);
        a aVar = this.b;
        g1 g1Var = (g1) aVar.getCoroutineContext().get(a0.b);
        if (!(g1Var != null ? g1Var.a() : false)) {
            throw new ClientEngineClosedException("Client already closed");
        }
        this.f85831a = 1;
        Object objA = ((io.ktor.client.engine.okhttp.c) aVar).a(this.f85832c, this);
        return objA == coroutineSingletons ? coroutineSingletons : objA;
    }
}
