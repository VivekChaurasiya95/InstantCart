package in.swiggy.android.services.track;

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

/* JADX INFO: loaded from: classes7.dex */
@c(c = "in.swiggy.android.services.track.TrackM2InstrumentationReporterImpl$report$1", f = "TrackM2InstrumentationReporterImpl.kt", l = {}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class TrackM2InstrumentationReporterImpl$report$1 extends SuspendLambda implements Function2<d0, d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ a f64431a;
    public final /* synthetic */ String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Map f64432c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TrackM2InstrumentationReporterImpl$report$1(a aVar, String str, Map map, d dVar) {
        super(2, dVar);
        this.f64431a = aVar;
        this.b = str;
        this.f64432c = map;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final d create(Object obj, d dVar) {
        return new TrackM2InstrumentationReporterImpl$report$1(this.f64431a, this.b, this.f64432c, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((TrackM2InstrumentationReporterImpl$report$1) create((d0) obj, (d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        l.b(obj);
        a aVar = this.f64431a;
        in.swiggy.android.analytics.interfaces.a aVar2 = aVar.f64433a;
        String str = (String) this.f64432c.get("order_id");
        if (str == null) {
            str = "-";
        }
        Map map = this.f64432c;
        in.swiggy.android.analytics.gtm.c cVarS = aVar2.s("track_v4", this.b, str, 9999, "-", map);
        cVarS.f30019e = "track_m2_instrumentation";
        aVar.f64433a.m(cVarS);
        return Unit.f87273a;
    }
}
