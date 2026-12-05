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
import kotlin.text.StringsKt;
import kotlinx.coroutines.d0;

/* JADX INFO: loaded from: classes3.dex */
@c(c = "in.swiggy.android.cappingsdk.periodic.data.repo.PeriodicCappingRepositoryImpl$getCappingDetails$2", f = "PeriodicCappingRepositoryImpl.kt", l = {}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "Lin/swiggy/android/cappingsdk/periodic/data/models/c;", "<anonymous>", "(Lkotlinx/coroutines/d0;)Lin/swiggy/android/cappingsdk/periodic/data/models/c;"}, k = 3, mv = {2, 2, 0})
@Instrumented
final class PeriodicCappingRepositoryImpl$getCappingDetails$2 extends SuspendLambda implements Function2<d0, d<? super in.swiggy.android.cappingsdk.periodic.data.models.c>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ a f30989a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PeriodicCappingRepositoryImpl$getCappingDetails$2(a aVar, d dVar) {
        super(2, dVar);
        this.f30989a = aVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final d create(Object obj, d dVar) {
        return new PeriodicCappingRepositoryImpl$getCappingDetails$2(this.f30989a, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((PeriodicCappingRepositoryImpl$getCappingDetails$2) create((d0) obj, (d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        a aVar = this.f30989a;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        l.b(obj);
        try {
            String str = "";
            String string = aVar.f30991a.f30969a.getString("cappingDetails", "");
            if (string != null) {
                str = string;
            }
            if (StringsKt.T(str)) {
                return null;
            }
            Object f87262a = aVar.f30992c.getF87262a();
            f87262a.getClass();
            return (in.swiggy.android.cappingsdk.periodic.data.models.c) GsonInstrumentation.fromJson((Gson) f87262a, str, in.swiggy.android.cappingsdk.periodic.data.models.c.class);
        } catch (Exception e2) {
            aVar.b.a("PeriodicCappingRepositoryImpl : Error deserializing capping details: " + e2.getMessage());
            return null;
        }
    }
}
