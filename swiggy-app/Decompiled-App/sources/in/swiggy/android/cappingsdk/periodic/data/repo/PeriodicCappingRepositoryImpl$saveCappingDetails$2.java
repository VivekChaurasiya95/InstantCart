package in.swiggy.android.cappingsdk.periodic.data.repo;

import com.google.gson.Gson;
import com.newrelic.agent.android.instrumentation.GsonInstrumentation;
import com.newrelic.agent.android.instrumentation.Instrumented;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.coroutines.jvm.internal.c;
import kotlin.jvm.functions.Function2;
import kotlin.l;
import kotlinx.coroutines.d0;

/* JADX INFO: loaded from: classes3.dex */
@c(c = "in.swiggy.android.cappingsdk.periodic.data.repo.PeriodicCappingRepositoryImpl$saveCappingDetails$2", f = "PeriodicCappingRepositoryImpl.kt", l = {}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
@Instrumented
final class PeriodicCappingRepositoryImpl$saveCappingDetails$2 extends SuspendLambda implements Function2<d0, d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ a f30990a;
    public final /* synthetic */ in.swiggy.android.cappingsdk.periodic.data.models.c b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PeriodicCappingRepositoryImpl$saveCappingDetails$2(a aVar, in.swiggy.android.cappingsdk.periodic.data.models.c cVar, d dVar) {
        super(2, dVar);
        this.f30990a = aVar;
        this.b = cVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final d create(Object obj, d dVar) {
        return new PeriodicCappingRepositoryImpl$saveCappingDetails$2(this.f30990a, this.b, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((PeriodicCappingRepositoryImpl$saveCappingDetails$2) create((d0) obj, (d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        l.b(obj);
        a aVar = this.f30990a;
        Object f87262a = aVar.f30992c.getF87262a();
        f87262a.getClass();
        String json = GsonInstrumentation.toJson((Gson) f87262a, this.b);
        in.swiggy.android.cappingsdk.periodic.data.a aVar2 = aVar.f30991a;
        json.getClass();
        aVar2.getClass();
        aVar2.f30969a.edit().putString("cappingDetails", json).commit();
        aVar.b.a("PeriodicCappingRepositoryImpl : saved capping details");
        return Unit.f87273a;
    }
}
