package in.swiggy.matchhours.domain;

import defpackage.e;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.l;

/* JADX INFO: loaded from: classes8.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.matchhours.domain.MatchHourStatePollingUsecase$startPollingFlow$4", f = "MatchHourStatePollingUsecase.kt", l = {118}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\b\u001a\u00020\u0007*\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u00010\u00002\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0005H\n¢\u0006\u0004\b\b\u0010\t"}, d2 = {"Lkotlinx/coroutines/flow/h;", "", "Lin/swiggy/android/tejas/feature/matchhours/c;", "", "cause", "", "attempt", "", "<anonymous>", "(Lkotlinx/coroutines/flow/h;Ljava/lang/Throwable;J)Z"}, k = 3, mv = {2, 2, 0})
final class MatchHourStatePollingUsecase$startPollingFlow$4 extends SuspendLambda implements kotlin.jvm.functions.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f85120a;
    public /* synthetic */ Throwable b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public /* synthetic */ long f85121c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ b f85122d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MatchHourStatePollingUsecase$startPollingFlow$4(b bVar, kotlin.coroutines.d dVar) {
        super(4, dVar);
        this.f85122d = bVar;
    }

    @Override // kotlin.jvm.functions.d
    public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
        long jLongValue = ((Number) obj3).longValue();
        MatchHourStatePollingUsecase$startPollingFlow$4 matchHourStatePollingUsecase$startPollingFlow$4 = new MatchHourStatePollingUsecase$startPollingFlow$4(this.f85122d, (kotlin.coroutines.d) obj4);
        matchHourStatePollingUsecase$startPollingFlow$4.b = (Throwable) obj2;
        matchHourStatePollingUsecase$startPollingFlow$4.f85121c = jLongValue;
        return matchHourStatePollingUsecase$startPollingFlow$4.invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Throwable th = this.b;
        long j2 = this.f85121c;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f85120a;
        if (i2 != 0) {
            if (i2 == 1) {
                l.b(obj);
                return obj;
            }
            e.f("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        l.b(obj);
        this.b = null;
        this.f85121c = j2;
        this.f85120a = 1;
        Object objA = b.a(this.f85122d, th, j2, this);
        return objA == coroutineSingletons ? coroutineSingletons : objA;
    }
}
