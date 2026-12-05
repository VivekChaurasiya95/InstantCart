package in.swiggy.android.services;

import in.juspay.hyperutil.constants.LogLevel;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.l;

/* JADX INFO: loaded from: classes7.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.services.FetchUserProfileWorker$doWork$2$1$1", f = "FetchUserProfileWorker.kt", l = {}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u0004*\b\u0012\u0004\u0012\u00020\u00010\u00002\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"Lkotlinx/coroutines/flow/h;", "", "", LogLevel.EXCEPTION, "", "<anonymous>", "(Lkotlinx/coroutines/flow/h;Ljava/lang/Throwable;)V"}, k = 3, mv = {2, 2, 0})
final class FetchUserProfileWorker$doWork$2$1$1 extends SuspendLambda implements kotlin.jvm.functions.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Throwable f64278a;
    public final /* synthetic */ FetchUserProfileWorker b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FetchUserProfileWorker$doWork$2$1$1(FetchUserProfileWorker fetchUserProfileWorker, kotlin.coroutines.d dVar) {
        super(3, dVar);
        this.b = fetchUserProfileWorker;
    }

    @Override // kotlin.jvm.functions.c
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        FetchUserProfileWorker$doWork$2$1$1 fetchUserProfileWorker$doWork$2$1$1 = new FetchUserProfileWorker$doWork$2$1$1(this.b, (kotlin.coroutines.d) obj3);
        fetchUserProfileWorker$doWork$2$1$1.f64278a = (Throwable) obj2;
        return fetchUserProfileWorker$doWork$2$1$1.invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        in.swiggy.android.commons.ozone.a aVar = this.b.f64274j;
        Throwable th = this.f64278a;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        l.b(obj);
        if (th == null && ((in.swiggy.android.feature.ozone.c) aVar).f49683a.e()) {
            ((in.swiggy.android.feature.ozone.c) aVar).f49683a.a();
            ((in.swiggy.android.feature.ozone.c) aVar).a("FetchUserProfileWorkerDoWork");
        }
        return Unit.f87273a;
    }
}
