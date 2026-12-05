package in.swiggy.android.track.v4.service;

import android.animation.ValueAnimator;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.u1;
import org.bouncycastle.crypto.agreement.jpake.JPAKEParticipant;

/* JADX INFO: loaded from: classes7.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.track.v4.service.TrackImmersiveAdsService$handleImmersiveAdsVisibility$1$invokeSuspend$$inlined$uiWith$1", f = "TrackImmersiveAdsService.kt", l = {JPAKEParticipant.STATE_ROUND_3_VALIDATED}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0002\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u0000*\u00020\u0001H\n"}, d2 = {"T", "Lkotlinx/coroutines/d0;", "<anonymous>"}, k = 3, mv = {2, 2, 0})
public final class TrackImmersiveAdsService$handleImmersiveAdsVisibility$1$invokeSuspend$$inlined$uiWith$1 extends SuspendLambda implements Function2<kotlinx.coroutines.d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f67021a;
    public /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ l f67022c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TrackImmersiveAdsService$handleImmersiveAdsVisibility$1$invokeSuspend$$inlined$uiWith$1(l lVar, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.f67022c = lVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        TrackImmersiveAdsService$handleImmersiveAdsVisibility$1$invokeSuspend$$inlined$uiWith$1 trackImmersiveAdsService$handleImmersiveAdsVisibility$1$invokeSuspend$$inlined$uiWith$1 = new TrackImmersiveAdsService$handleImmersiveAdsVisibility$1$invokeSuspend$$inlined$uiWith$1(this.f67022c, dVar);
        trackImmersiveAdsService$handleImmersiveAdsVisibility$1$invokeSuspend$$inlined$uiWith$1.b = obj;
        return trackImmersiveAdsService$handleImmersiveAdsVisibility$1$invokeSuspend$$inlined$uiWith$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((TrackImmersiveAdsService$handleImmersiveAdsVisibility$1$invokeSuspend$$inlined$uiWith$1) create((kotlinx.coroutines.d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f67021a;
        if (i2 == 0) {
            kotlin.l.b(obj);
            l lVar = this.f67022c;
            if (!lVar.p()) {
                return Unit.f87273a;
            }
            u1 u1Var = lVar.q;
            if (u1Var != null) {
                in.swiggy.android.commons.utils.p.c(u1Var);
            }
            ValueAnimator valueAnimator = lVar.f67275k;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            u1 u1Var2 = lVar.s;
            if (u1Var2 != null) {
                u1Var2.e(null);
            }
            in.swiggy.android.splash_revamped.databinding.c cVar = new in.swiggy.android.splash_revamped.databinding.c(lVar, 10);
            this.b = null;
            this.f67021a = 1;
            if (lVar.m(cVar, this) == coroutineSingletons) {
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
