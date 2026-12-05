package io.ktor.client.plugins;

import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;

/* JADX INFO: loaded from: classes8.dex */
@kotlin.coroutines.jvm.internal.c(c = "io.ktor.client.plugins.HttpCallValidatorKt$HttpCallValidator$2$3", f = "HttpCallValidator.kt", l = {150}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lio/ktor/client/request/b;", "request", "", "cause", "<anonymous>", "(Lio/ktor/client/request/b;Ljava/lang/Throwable;)Ljava/lang/Throwable;"}, k = 3, mv = {2, 3, 0})
final class HttpCallValidatorKt$HttpCallValidator$2$3 extends SuspendLambda implements kotlin.jvm.functions.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Throwable f85915a;
    public int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public /* synthetic */ io.ktor.client.request.b f85916c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public /* synthetic */ Throwable f85917d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ List f85918e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HttpCallValidatorKt$HttpCallValidator$2$3(List list, kotlin.coroutines.d dVar) {
        super(3, dVar);
        this.f85918e = list;
    }

    @Override // kotlin.jvm.functions.c
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        HttpCallValidatorKt$HttpCallValidator$2$3 httpCallValidatorKt$HttpCallValidator$2$3 = new HttpCallValidatorKt$HttpCallValidator$2$3(this.f85918e, (kotlin.coroutines.d) obj3);
        httpCallValidatorKt$HttpCallValidator$2$3.f85916c = (io.ktor.client.request.b) obj;
        httpCallValidatorKt$HttpCallValidator$2$3.f85917d = (Throwable) obj2;
        return httpCallValidatorKt$HttpCallValidator$2$3.invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        io.ktor.client.request.b bVar = this.f85916c;
        Throwable th = this.f85917d;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.b;
        if (i2 != 0) {
            if (i2 != 1) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            Throwable th2 = this.f85915a;
            kotlin.l.b(obj);
            return th2;
        }
        kotlin.l.b(obj);
        Throwable thE0 = in.swiggy.android.dish.dishviewmodels.s.e0(th);
        this.f85916c = null;
        this.f85917d = null;
        this.f85915a = thE0;
        this.b = 1;
        return l.a(this.f85918e, thE0, bVar, this) == coroutineSingletons ? coroutineSingletons : thE0;
    }
}
