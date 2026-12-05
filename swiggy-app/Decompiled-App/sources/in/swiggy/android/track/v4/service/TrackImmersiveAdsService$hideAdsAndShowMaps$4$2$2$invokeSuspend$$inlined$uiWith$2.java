package in.swiggy.android.track.v4.service;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes7.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.track.v4.service.TrackImmersiveAdsService$hideAdsAndShowMaps$4$2$2$invokeSuspend$$inlined$uiWith$2", f = "TrackImmersiveAdsService.kt", l = {}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0002\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u0000*\u00020\u0001H\n"}, d2 = {"T", "Lkotlinx/coroutines/d0;", "<anonymous>"}, k = 3, mv = {2, 2, 0})
public final class TrackImmersiveAdsService$hideAdsAndShowMaps$4$2$2$invokeSuspend$$inlined$uiWith$2 extends SuspendLambda implements Function2<kotlinx.coroutines.d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f67034a;
    public final /* synthetic */ in.swiggy.android.track.v4.viewmodels.p b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TrackImmersiveAdsService$hideAdsAndShowMaps$4$2$2$invokeSuspend$$inlined$uiWith$2(in.swiggy.android.track.v4.viewmodels.p pVar, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.b = pVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        TrackImmersiveAdsService$hideAdsAndShowMaps$4$2$2$invokeSuspend$$inlined$uiWith$2 trackImmersiveAdsService$hideAdsAndShowMaps$4$2$2$invokeSuspend$$inlined$uiWith$2 = new TrackImmersiveAdsService$hideAdsAndShowMaps$4$2$2$invokeSuspend$$inlined$uiWith$2(this.b, dVar);
        trackImmersiveAdsService$hideAdsAndShowMaps$4$2$2$invokeSuspend$$inlined$uiWith$2.f67034a = obj;
        return trackImmersiveAdsService$hideAdsAndShowMaps$4$2$2$invokeSuspend$$inlined$uiWith$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((TrackImmersiveAdsService$hideAdsAndShowMaps$4$2$2$invokeSuspend$$inlined$uiWith$2) create((kotlinx.coroutines.d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        kotlin.l.b(obj);
        in.swiggy.android.track.v4.viewmodels.p.O4(this.b, true, 2);
        return Unit.f87273a;
    }
}
