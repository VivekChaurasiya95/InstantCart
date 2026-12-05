package in.swiggy.android.overlays.trackCrouton.logs;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.l;
import kotlinx.coroutines.d0;
import kotlinx.coroutines.n;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.overlays.trackCrouton.logs.BaseTrackCroutonLogManager$processCroutonLogs$3", f = "BaseTrackCroutonLogManager.kt", l = {102}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class BaseTrackCroutonLogManager$processCroutonLogs$3 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f61491a;
    public final /* synthetic */ a b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ d f61492c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ in.swiggy.android.analytics.newrelic.b f61493d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BaseTrackCroutonLogManager$processCroutonLogs$3(a aVar, d dVar, in.swiggy.android.analytics.newrelic.b bVar, kotlin.coroutines.d dVar2) {
        super(2, dVar2);
        this.b = aVar;
        this.f61492c = dVar;
        this.f61493d = bVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new BaseTrackCroutonLogManager$processCroutonLogs$3(this.b, this.f61492c, this.f61493d, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((BaseTrackCroutonLogManager$processCroutonLogs$3) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f61491a;
        if (i2 == 0) {
            l.b(obj);
            this.f61491a = 1;
            if (n.l(800L, this) == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i2 != 1) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            l.b(obj);
        }
        boolean z = this.b.f61497e;
        a aVar = this.b;
        if (z) {
            aVar.f61498f = null;
            return Unit.f87273a;
        }
        d dVar = this.f61492c;
        ((e) aVar).getClass();
        dVar.getClass();
        d dVarA = d.a(dVar, "NOT_VISIBILITY_DELAYED_CASE", 28671);
        a aVar2 = this.b;
        in.swiggy.android.analytics.newrelic.b bVar = this.f61493d;
        aVar2.getClass();
        a.b(dVarA, bVar);
        this.b.f61498f = null;
        return Unit.f87273a;
    }
}
