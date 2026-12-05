package in.swiggy.android.cappingsdk.periodic.data.repo;

import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.coroutines.jvm.internal.c;
import kotlin.jvm.functions.Function2;
import kotlin.l;
import kotlinx.coroutines.d0;
import kotlinx.coroutines.n;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.scheduling.e;

/* JADX INFO: loaded from: classes3.dex */
@c(c = "in.swiggy.android.cappingsdk.periodic.data.repo.PeriodicCappingRepositoryImpl$getCappingDetail$2", f = "PeriodicCappingRepositoryImpl.kt", l = {53}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "Lin/swiggy/android/cappingsdk/periodic/data/models/a;", "<anonymous>", "(Lkotlinx/coroutines/d0;)Lin/swiggy/android/cappingsdk/periodic/data/models/a;"}, k = 3, mv = {2, 2, 0})
final class PeriodicCappingRepositoryImpl$getCappingDetail$2 extends SuspendLambda implements Function2<d0, d<? super in.swiggy.android.cappingsdk.periodic.data.models.a>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f30986a;
    public final /* synthetic */ in.swiggy.android.cappingsdk.periodic.data.models.c b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ a f30987c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f30988d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PeriodicCappingRepositoryImpl$getCappingDetail$2(in.swiggy.android.cappingsdk.periodic.data.models.c cVar, a aVar, String str, d dVar) {
        super(2, dVar);
        this.b = cVar;
        this.f30987c = aVar;
        this.f30988d = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final d create(Object obj, d dVar) {
        return new PeriodicCappingRepositoryImpl$getCappingDetail$2(this.b, this.f30987c, this.f30988d, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((PeriodicCappingRepositoryImpl$getCappingDetail$2) create((d0) obj, (d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        in.swiggy.android.cappingsdk.periodic.data.models.c cVar;
        Map periodicCappingDetailsStore;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f30986a;
        if (i2 == 0) {
            l.b(obj);
            cVar = this.b;
            if (cVar == null) {
                this.f30986a = 1;
                e eVar = o0.f88175a;
                obj = n.D(kotlinx.coroutines.scheduling.d.f88225a, new PeriodicCappingRepositoryImpl$getCappingDetails$2(this.f30987c, null), this);
                if (obj == coroutineSingletons) {
                    return coroutineSingletons;
                }
            }
            if (cVar != null || (periodicCappingDetailsStore = cVar.getPeriodicCappingDetailsStore()) == null) {
                return null;
            }
            return (in.swiggy.android.cappingsdk.periodic.data.models.a) periodicCappingDetailsStore.get(this.f30988d);
        }
        if (i2 != 1) {
            defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        l.b(obj);
        cVar = (in.swiggy.android.cappingsdk.periodic.data.models.c) obj;
        if (cVar != null) {
        }
        return null;
    }
}
