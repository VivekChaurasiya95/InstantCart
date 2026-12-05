package in.swiggy.android.track.v4.service;

import com.swiggy.gandalf.widgets.v2.Analytics;
import in.swiggy.android.tejas.commons.oldapi.models.listing.cards.CTAData;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes7.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.track.v4.service.TrackImmersiveAdsService$hideMapAndShowAds$6$2$2$invokeSuspend$$inlined$ioWith$4", f = "TrackImmersiveAdsService.kt", l = {}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0002\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u0000*\u00020\u0001H\n"}, d2 = {"T", "Lkotlinx/coroutines/d0;", "<anonymous>"}, k = 3, mv = {2, 2, 0})
public final class TrackImmersiveAdsService$hideMapAndShowAds$6$2$2$invokeSuspend$$inlined$ioWith$4 extends SuspendLambda implements Function2<kotlinx.coroutines.d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f67062a;
    public final /* synthetic */ l b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ boolean f67063c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TrackImmersiveAdsService$hideMapAndShowAds$6$2$2$invokeSuspend$$inlined$ioWith$4(kotlin.coroutines.d dVar, l lVar, boolean z) {
        super(2, dVar);
        this.b = lVar;
        this.f67063c = z;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        TrackImmersiveAdsService$hideMapAndShowAds$6$2$2$invokeSuspend$$inlined$ioWith$4 trackImmersiveAdsService$hideMapAndShowAds$6$2$2$invokeSuspend$$inlined$ioWith$4 = new TrackImmersiveAdsService$hideMapAndShowAds$6$2$2$invokeSuspend$$inlined$ioWith$4(dVar, this.b, this.f67063c);
        trackImmersiveAdsService$hideMapAndShowAds$6$2$2$invokeSuspend$$inlined$ioWith$4.f67062a = obj;
        return trackImmersiveAdsService$hideMapAndShowAds$6$2$2$invokeSuspend$$inlined$ioWith$4;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((TrackImmersiveAdsService$hideMapAndShowAds$6$2$2$invokeSuspend$$inlined$ioWith$4) create((kotlinx.coroutines.d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        String context;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        kotlin.l.b(obj);
        l lVar = this.b;
        in.swiggy.android.analytics.interfaces.a aVar = lVar.f67271g;
        in.swiggy.android.track.v4.viewmodels.p pVar = (in.swiggy.android.track.v4.viewmodels.p) lVar.f67267c.u1();
        Analytics analytics = pVar.F2;
        if (analytics == null || (context = analytics.getContext()) == null) {
            context = "{}";
        }
        String strF = in.swiggy.android.feature.egregiouscart.d.f(in.swiggy.android.feature.egregiouscart.d.f(context, CTAData.TYPE_TRANSITION, this.f67063c ? "Auto" : "manual"), "isminimise", String.valueOf(1));
        String str = lVar.f67266a;
        String str2 = lVar.b.f66964a;
        in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a aVar2 = in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.INSTANCE;
        String str3 = pVar.D2;
        String str4 = pVar.E2;
        aVar2.getClass();
        aVar.a(aVar.s(str, "impression-map-transition", str2, 9999, strF, in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.c(str3, str4)));
        return Unit.f87273a;
    }
}
