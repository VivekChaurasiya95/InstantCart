package io.ktor.client.plugins;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;

/* JADX INFO: loaded from: classes8.dex */
@kotlin.coroutines.jvm.internal.c(c = "io.ktor.client.plugins.HttpRedirectKt$HttpRedirect$2$1", f = "HttpRedirect.kt", l = {110, 115}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lio/ktor/client/plugins/api/f;", "Lio/ktor/client/request/c;", "request", "Lio/ktor/client/call/a;", "<anonymous>", "(Lio/ktor/client/plugins/api/f;Lio/ktor/client/request/c;)Lio/ktor/client/call/a;"}, k = 3, mv = {2, 3, 0})
final class HttpRedirectKt$HttpRedirect$2$1 extends SuspendLambda implements kotlin.jvm.functions.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f85935a;
    public /* synthetic */ io.ktor.client.plugins.api.f b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public /* synthetic */ io.ktor.client.request.c f85936c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ io.ktor.client.plugins.api.b f85937d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HttpRedirectKt$HttpRedirect$2$1(io.ktor.client.plugins.api.b bVar, kotlin.coroutines.d dVar) {
        super(3, dVar);
        this.f85937d = bVar;
    }

    @Override // kotlin.jvm.functions.c
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        HttpRedirectKt$HttpRedirect$2$1 httpRedirectKt$HttpRedirect$2$1 = new HttpRedirectKt$HttpRedirect$2$1(this.f85937d, (kotlin.coroutines.d) obj3);
        httpRedirectKt$HttpRedirect$2$1.b = (io.ktor.client.plugins.api.f) obj;
        httpRedirectKt$HttpRedirect$2$1.f85936c = (io.ktor.client.request.c) obj2;
        return httpRedirectKt$HttpRedirect$2$1.invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        io.ktor.client.plugins.api.f fVar = this.b;
        io.ktor.client.request.c cVar = this.f85936c;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f85935a;
        if (i2 == 0) {
            kotlin.l.b(obj);
            this.b = fVar;
            this.f85936c = cVar;
            this.f85935a = 1;
            obj = fVar.f85989a.a(cVar, this);
            if (obj != coroutineSingletons) {
            }
        }
        if (i2 != 1) {
            if (i2 == 2) {
                kotlin.l.b(obj);
                return obj;
            }
            defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        kotlin.l.b(obj);
        io.ktor.client.call.a aVar = (io.ktor.client.call.a) obj;
        if (!s.f86034a.contains(aVar.c().getMethod())) {
            return aVar;
        }
        io.ktor.client.a aVar2 = this.f85937d.f85979a;
        this.b = null;
        this.f85936c = null;
        this.f85935a = 2;
        Object objA = s.a(fVar, cVar, aVar, aVar2, this);
        return objA == coroutineSingletons ? coroutineSingletons : objA;
    }
}
