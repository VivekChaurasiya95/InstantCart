package in.swiggy.matchhours.domain;

import com.swiggy.platform.shared.marketplace.v1.BusinessLine;
import defpackage.e;
import in.swiggy.android.commons.utils.w;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.l;
import kotlinx.coroutines.d0;
import kotlinx.coroutines.flow.f0;
import kotlinx.coroutines.flow.i;
import kotlinx.coroutines.flow.n;
import kotlinx.coroutines.flow.q;

/* JADX INFO: loaded from: classes8.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.matchhours.domain.MatchHourStatePollingUsecase$invoke$1", f = "MatchHourStatePollingUsecase.kt", l = {62}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class MatchHourStatePollingUsecase$invoke$1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f85098a;
    public /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ b f85099c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ in.swiggy.android.tejas.feature.matchhours.d f85100d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f85101e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ BusinessLine f85102f;

    /* JADX INFO: renamed from: in.swiggy.matchhours.domain.MatchHourStatePollingUsecase$invoke$1$1, reason: invalid class name */
    @kotlin.coroutines.jvm.internal.c(c = "in.swiggy.matchhours.domain.MatchHourStatePollingUsecase$invoke$1$1", f = "MatchHourStatePollingUsecase.kt", l = {}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0006\u001a\u00020\u0005*\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u00010\u00002\u0006\u0010\u0004\u001a\u00020\u0003H\n¢\u0006\u0004\b\u0006\u0010\u0007"}, d2 = {"Lkotlinx/coroutines/flow/h;", "", "Lin/swiggy/android/tejas/feature/matchhours/c;", "", "e", "", "<anonymous>", "(Lkotlinx/coroutines/flow/h;Ljava/lang/Throwable;)V"}, k = 3, mv = {2, 2, 0})
    final class AnonymousClass1 extends SuspendLambda implements kotlin.jvm.functions.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public /* synthetic */ Throwable f85103a;

        @Override // kotlin.jvm.functions.c
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(3, (kotlin.coroutines.d) obj3);
            anonymousClass1.f85103a = (Throwable) obj2;
            return anonymousClass1.invokeSuspend(Unit.f87273a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Throwable th = this.f85103a;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            l.b(obj);
            w.l("MatchHourStatePollingUsecase", th);
            return Unit.f87273a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MatchHourStatePollingUsecase$invoke$1(b bVar, in.swiggy.android.tejas.feature.matchhours.d dVar, boolean z, BusinessLine businessLine, kotlin.coroutines.d dVar2) {
        super(2, dVar2);
        this.f85099c = bVar;
        this.f85100d = dVar;
        this.f85101e = z;
        this.f85102f = businessLine;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        MatchHourStatePollingUsecase$invoke$1 matchHourStatePollingUsecase$invoke$1 = new MatchHourStatePollingUsecase$invoke$1(this.f85099c, this.f85100d, this.f85101e, this.f85102f, dVar);
        matchHourStatePollingUsecase$invoke$1.b = obj;
        return matchHourStatePollingUsecase$invoke$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((MatchHourStatePollingUsecase$invoke$1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        d0 d0Var = (d0) this.b;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f85098a;
        if (i2 == 0) {
            l.b(obj);
            boolean z = this.f85101e;
            b bVar = this.f85099c;
            n nVar = new n(new n(new n(new q(new q(i.i(new f0(new MatchHourStatePollingUsecase$startPollingFlow$1(z, bVar, this.f85102f, d0Var, this.f85100d, null))), new MatchHourStatePollingUsecase$startPollingFlow$2(bVar, null), 3), new MatchHourStatePollingUsecase$startPollingFlow$3(bVar, null), 2), new MatchHourStatePollingUsecase$startPollingFlow$4(bVar, null), 2), new MatchHourStatePollingUsecase$startPollingFlow$5(3, null), 1), new AnonymousClass1(3, null), 1);
            this.b = null;
            this.f85098a = 1;
            if (nVar.collect(a.f85124a, this) == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i2 != 1) {
                e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            l.b(obj);
        }
        return Unit.f87273a;
    }
}
