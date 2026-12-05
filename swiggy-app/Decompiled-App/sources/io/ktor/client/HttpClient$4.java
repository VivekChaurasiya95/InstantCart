package io.ktor.client;

import in.swiggy.android.nux.databinding.a0;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.l;

/* JADX INFO: loaded from: classes8.dex */
@kotlin.coroutines.jvm.internal.c(c = "io.ktor.client.HttpClient$4", f = "HttpClient.kt", l = {1406}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u0004*\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"Lio/ktor/util/pipeline/d;", "Lio/ktor/client/statement/c;", "Lio/ktor/client/call/a;", "it", "", "<anonymous>", "(Lio/ktor/util/pipeline/d;Lio/ktor/client/statement/c;)V"}, k = 3, mv = {2, 3, 0})
final class HttpClient$4 extends SuspendLambda implements kotlin.jvm.functions.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f85786a;
    public /* synthetic */ io.ktor.util.pipeline.d b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ a f85787c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HttpClient$4(a aVar, kotlin.coroutines.d dVar) {
        super(3, dVar);
        this.f85787c = aVar;
    }

    @Override // kotlin.jvm.functions.c
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        HttpClient$4 httpClient$4 = new HttpClient$4(this.f85787c, (kotlin.coroutines.d) obj3);
        httpClient$4.b = (io.ktor.util.pipeline.d) obj;
        return httpClient$4.invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        io.ktor.util.pipeline.d dVar = this.b;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f85786a;
        try {
            if (i2 == 0) {
                l.b(obj);
                this.b = dVar;
                this.f85786a = 1;
                obj = dVar.c(this);
                if (obj == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i2 != 1) {
                    defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                l.b(obj);
            }
            return Unit.f87273a;
        } catch (Throwable th) {
            a0 a0Var = this.f85787c.f85798i;
            ((io.ktor.client.call.a) dVar.f86292a).d();
            a0Var.getClass();
            androidx.activity.a.z(((io.ktor.util.collections.a) a0Var.b).a(io.ktor.client.utils.a.f86101d));
            throw th;
        }
    }
}
