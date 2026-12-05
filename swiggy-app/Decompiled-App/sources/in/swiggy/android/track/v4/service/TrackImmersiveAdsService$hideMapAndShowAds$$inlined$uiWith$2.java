package in.swiggy.android.track.v4.service;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.u1;

/* JADX INFO: loaded from: classes7.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.track.v4.service.TrackImmersiveAdsService$hideMapAndShowAds$$inlined$uiWith$2", f = "TrackImmersiveAdsService.kt", l = {}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0002\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u0000*\u00020\u0001H\n"}, d2 = {"T", "Lkotlinx/coroutines/d0;", "<anonymous>"}, k = 3, mv = {2, 2, 0})
public final class TrackImmersiveAdsService$hideMapAndShowAds$$inlined$uiWith$2 extends SuspendLambda implements Function2<kotlinx.coroutines.d0, kotlin.coroutines.d<? super in.swiggy.android.track.v4.viewmodels.p>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f67049a;
    public final /* synthetic */ l b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ boolean f67050c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TrackImmersiveAdsService$hideMapAndShowAds$$inlined$uiWith$2(kotlin.coroutines.d dVar, l lVar, boolean z) {
        super(2, dVar);
        this.b = lVar;
        this.f67050c = z;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        TrackImmersiveAdsService$hideMapAndShowAds$$inlined$uiWith$2 trackImmersiveAdsService$hideMapAndShowAds$$inlined$uiWith$2 = new TrackImmersiveAdsService$hideMapAndShowAds$$inlined$uiWith$2(dVar, this.b, this.f67050c);
        trackImmersiveAdsService$hideMapAndShowAds$$inlined$uiWith$2.f67049a = obj;
        return trackImmersiveAdsService$hideMapAndShowAds$$inlined$uiWith$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((TrackImmersiveAdsService$hideMapAndShowAds$$inlined$uiWith$2) create((kotlinx.coroutines.d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        kotlinx.coroutines.d0 d0Var = (kotlinx.coroutines.d0) this.f67049a;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        kotlin.l.b(obj);
        kotlinx.coroutines.z zVarR0 = in.swiggy.android.commons.utils.f.b().R0();
        l lVar = this.b;
        kotlinx.coroutines.n.w(d0Var, zVarR0, null, new TrackImmersiveAdsService$hideMapAndShowAds$6$1(lVar, null), 2);
        in.swiggy.android.track.v4.viewmodels.p pVar = (in.swiggy.android.track.v4.viewmodels.p) lVar.f67267c.u1();
        kotlinx.coroutines.n.w(d0Var, in.swiggy.android.commons.utils.f.b().w2(), null, new TrackImmersiveAdsService$hideMapAndShowAds$6$2$1(pVar, null), 2);
        u1 u1Var = lVar.s;
        if (u1Var != null) {
            u1Var.e(null);
        }
        lVar.s = kotlinx.coroutines.n.w(d0Var, null, null, new TrackImmersiveAdsService$hideMapAndShowAds$6$2$2(pVar, lVar, pVar, this.f67050c, null), 3);
        return pVar;
    }
}
