package io.ktor.client.plugins;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlinx.coroutines.g1;
import kotlinx.coroutines.w1;

/* JADX INFO: loaded from: classes8.dex */
@kotlin.coroutines.jvm.internal.c(c = "io.ktor.client.plugins.HttpRequestLifecycleKt$HttpRequestLifecycle$1$1", f = "HttpRequestLifecycle.kt", l = {29}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u001c\u0010\u0006\u001a\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u0002H\n¢\u0006\u0004\b\u0007\u0010\b"}, d2 = {"Lio/ktor/client/request/c;", "request", "Lkotlin/Function1;", "Lkotlin/coroutines/d;", "", "", "proceed", "<anonymous>", "(Lio/ktor/client/request/c;Lkotlin/jvm/functions/Function1;)V"}, k = 3, mv = {2, 3, 0})
final class HttpRequestLifecycleKt$HttpRequestLifecycle$1$1 extends SuspendLambda implements kotlin.jvm.functions.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public w1 f85944a;
    public int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public /* synthetic */ io.ktor.client.request.c f85945c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public /* synthetic */ Function1 f85946d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ io.ktor.client.plugins.api.b f85947e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HttpRequestLifecycleKt$HttpRequestLifecycle$1$1(io.ktor.client.plugins.api.b bVar, kotlin.coroutines.d dVar) {
        super(3, dVar);
        this.f85947e = bVar;
    }

    @Override // kotlin.jvm.functions.c
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        HttpRequestLifecycleKt$HttpRequestLifecycle$1$1 httpRequestLifecycleKt$HttpRequestLifecycle$1$1 = new HttpRequestLifecycleKt$HttpRequestLifecycle$1$1(this.f85947e, (kotlin.coroutines.d) obj3);
        httpRequestLifecycleKt$HttpRequestLifecycle$1$1.f85945c = (io.ktor.client.request.c) obj;
        httpRequestLifecycleKt$HttpRequestLifecycle$1$1.f85946d = (Function1) obj2;
        return httpRequestLifecycleKt$HttpRequestLifecycle$1$1.invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        w1 w1Var;
        io.ktor.client.request.c cVar = this.f85945c;
        Function1 function1 = this.f85946d;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.b;
        if (i2 != 0) {
            if (i2 != 1) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            w1Var = this.f85944a;
            try {
                kotlin.l.b(obj);
                w1Var.i0();
                return Unit.f87273a;
            } catch (Throwable th) {
                th = th;
                try {
                    w1Var.getClass();
                    w1Var.W(new kotlinx.coroutines.v(th, false));
                    throw th;
                } catch (Throwable th2) {
                    w1Var.i0();
                    throw th2;
                }
            }
        }
        kotlin.l.b(obj);
        w1 w1Var2 = new w1(cVar.f86051e);
        CoroutineContext.Element element = this.f85947e.f85979a.f85792c.get(kotlinx.coroutines.a0.b);
        element.getClass();
        org.slf4j.b bVar = t.f86038a;
        w1Var2.E(new in.swiggy.dls.componentkit.orderitemcard.ui.c(((g1) element).E(new in.swiggy.dls.componentkit.orderitemcard.ui.c(w1Var2, 15)), 16));
        try {
            cVar.f86051e = w1Var2;
            this.f85945c = null;
            this.f85946d = null;
            this.f85944a = w1Var2;
            this.b = 1;
            if (function1.invoke(this) == coroutineSingletons) {
                return coroutineSingletons;
            }
            w1Var = w1Var2;
            w1Var.i0();
            return Unit.f87273a;
        } catch (Throwable th3) {
            th = th3;
            w1Var = w1Var2;
            w1Var.getClass();
            w1Var.W(new kotlinx.coroutines.v(th, false));
            throw th;
        }
    }
}
