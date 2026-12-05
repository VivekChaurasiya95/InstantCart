package io.ktor.client.plugins;

import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;

/* JADX INFO: loaded from: classes8.dex */
@kotlin.coroutines.jvm.internal.c(c = "io.ktor.client.plugins.HttpCallValidatorKt$HttpCallValidator$2$2", f = "HttpCallValidator.kt", l = {143, 144}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lio/ktor/client/plugins/api/f;", "Lio/ktor/client/request/c;", "request", "Lio/ktor/client/call/a;", "<anonymous>", "(Lio/ktor/client/plugins/api/f;Lio/ktor/client/request/c;)Lio/ktor/client/call/a;"}, k = 3, mv = {2, 3, 0})
final class HttpCallValidatorKt$HttpCallValidator$2$2 extends SuspendLambda implements kotlin.jvm.functions.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public io.ktor.client.call.a f85911a;
    public int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public /* synthetic */ io.ktor.client.plugins.api.f f85912c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public /* synthetic */ io.ktor.client.request.c f85913d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ List f85914e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HttpCallValidatorKt$HttpCallValidator$2$2(List list, kotlin.coroutines.d dVar) {
        super(3, dVar);
        this.f85914e = list;
    }

    @Override // kotlin.jvm.functions.c
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        HttpCallValidatorKt$HttpCallValidator$2$2 httpCallValidatorKt$HttpCallValidator$2$2 = new HttpCallValidatorKt$HttpCallValidator$2$2(this.f85914e, (kotlin.coroutines.d) obj3);
        httpCallValidatorKt$HttpCallValidator$2$2.f85912c = (io.ktor.client.plugins.api.f) obj;
        httpCallValidatorKt$HttpCallValidator$2$2.f85913d = (io.ktor.client.request.c) obj2;
        return httpCallValidatorKt$HttpCallValidator$2$2.invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        io.ktor.client.plugins.api.f fVar = this.f85912c;
        io.ktor.client.request.c cVar = this.f85913d;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.b;
        if (i2 == 0) {
            kotlin.l.b(obj);
            this.f85912c = null;
            this.f85913d = null;
            this.b = 1;
            obj = fVar.f85989a.a(cVar, this);
            if (obj != coroutineSingletons) {
            }
        }
        if (i2 != 1) {
            if (i2 != 2) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            io.ktor.client.call.a aVar = this.f85911a;
            kotlin.l.b(obj);
            return aVar;
        }
        kotlin.l.b(obj);
        io.ktor.client.call.a aVar2 = (io.ktor.client.call.a) obj;
        io.ktor.client.call.e eVarD = aVar2.d();
        this.f85912c = null;
        this.f85913d = null;
        this.f85911a = aVar2;
        this.b = 2;
        return l.b(this.f85914e, eVarD, this) == coroutineSingletons ? coroutineSingletons : aVar2;
    }
}
