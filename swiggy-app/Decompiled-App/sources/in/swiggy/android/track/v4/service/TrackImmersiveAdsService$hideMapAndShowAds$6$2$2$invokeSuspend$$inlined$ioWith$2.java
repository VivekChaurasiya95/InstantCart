package in.swiggy.android.track.v4.service;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes7.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.track.v4.service.TrackImmersiveAdsService$hideMapAndShowAds$6$2$2$invokeSuspend$$inlined$ioWith$2", f = "TrackImmersiveAdsService.kt", l = {66}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0002\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u0000*\u00020\u0001H\n"}, d2 = {"T", "Lkotlinx/coroutines/d0;", "<anonymous>"}, k = 3, mv = {2, 2, 0})
public final class TrackImmersiveAdsService$hideMapAndShowAds$6$2$2$invokeSuspend$$inlined$ioWith$2 extends SuspendLambda implements Function2<kotlinx.coroutines.d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f67059a;
    public /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ in.swiggy.android.track.v4.viewmodels.p f67060c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TrackImmersiveAdsService$hideMapAndShowAds$6$2$2$invokeSuspend$$inlined$ioWith$2(in.swiggy.android.track.v4.viewmodels.p pVar, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.f67060c = pVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        TrackImmersiveAdsService$hideMapAndShowAds$6$2$2$invokeSuspend$$inlined$ioWith$2 trackImmersiveAdsService$hideMapAndShowAds$6$2$2$invokeSuspend$$inlined$ioWith$2 = new TrackImmersiveAdsService$hideMapAndShowAds$6$2$2$invokeSuspend$$inlined$ioWith$2(this.f67060c, dVar);
        trackImmersiveAdsService$hideMapAndShowAds$6$2$2$invokeSuspend$$inlined$ioWith$2.b = obj;
        return trackImmersiveAdsService$hideMapAndShowAds$6$2$2$invokeSuspend$$inlined$ioWith$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((TrackImmersiveAdsService$hideMapAndShowAds$6$2$2$invokeSuspend$$inlined$ioWith$2) create((kotlinx.coroutines.d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f67059a;
        if (i2 == 0) {
            kotlin.l.b(obj);
            if (this.f67060c.K2.f66480g) {
                return Unit.f87273a;
            }
            this.b = null;
            this.f67059a = 1;
            if (kotlinx.coroutines.n.l(600L, this) == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i2 != 1) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            kotlin.l.b(obj);
        }
        return Unit.f87273a;
    }
}
