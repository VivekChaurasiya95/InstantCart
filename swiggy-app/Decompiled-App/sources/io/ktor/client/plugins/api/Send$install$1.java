package io.ktor.client.plugins.api;

import io.ktor.client.plugins.i0;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.l;

/* JADX INFO: loaded from: classes8.dex */
@kotlin.coroutines.jvm.internal.c(c = "io.ktor.client.plugins.api.Send$install$1", f = "CommonHooks.kt", l = {52}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lio/ktor/client/plugins/i0;", "Lio/ktor/client/request/c;", "request", "Lio/ktor/client/call/a;", "<anonymous>", "(Lio/ktor/client/plugins/i0;Lio/ktor/client/request/c;)Lio/ktor/client/call/a;"}, k = 3, mv = {2, 3, 0})
final class Send$install$1 extends SuspendLambda implements kotlin.jvm.functions.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f85970a;
    public /* synthetic */ i0 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public /* synthetic */ io.ktor.client.request.c f85971c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.functions.c f85972d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ io.ktor.client.a f85973e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Send$install$1(kotlin.jvm.functions.c cVar, io.ktor.client.a aVar, kotlin.coroutines.d dVar) {
        super(3, dVar);
        this.f85972d = cVar;
        this.f85973e = aVar;
    }

    @Override // kotlin.jvm.functions.c
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        Send$install$1 send$install$1 = new Send$install$1(this.f85972d, this.f85973e, (kotlin.coroutines.d) obj3);
        send$install$1.b = (i0) obj;
        send$install$1.f85971c = (io.ktor.client.request.c) obj2;
        return send$install$1.invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        i0 i0Var = this.b;
        io.ktor.client.request.c cVar = this.f85971c;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f85970a;
        if (i2 != 0) {
            if (i2 == 1) {
                l.b(obj);
                return obj;
            }
            defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        l.b(obj);
        f fVar = new f(i0Var, this.f85973e.f85792c);
        this.b = null;
        this.f85971c = null;
        this.f85970a = 1;
        Object objInvoke = this.f85972d.invoke(fVar, cVar, this);
        return objInvoke == coroutineSingletons ? coroutineSingletons : objInvoke;
    }
}
