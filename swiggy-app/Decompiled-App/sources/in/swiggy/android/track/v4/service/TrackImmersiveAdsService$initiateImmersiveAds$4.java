package in.swiggy.android.track.v4.service;

import android.view.View;
import android.view.ViewGroup;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.flow.q0;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes7.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.track.v4.service.TrackImmersiveAdsService$initiateImmersiveAds$4", f = "TrackImmersiveAdsService.kt", l = {}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "measuredStatusCardHeight", ""}, k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final class TrackImmersiveAdsService$initiateImmersiveAds$4 extends SuspendLambda implements Function2<Integer, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ int f67075a;
    public final /* synthetic */ l b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ in.swiggy.android.track.databinding.h f67076c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ in.swiggy.android.track.v4.viewmodels.immersiveads.h f67077d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ in.swiggy.android.track.v4.viewmodels.p f67078e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TrackImmersiveAdsService$initiateImmersiveAds$4(l lVar, in.swiggy.android.track.databinding.h hVar, in.swiggy.android.track.v4.viewmodels.immersiveads.h hVar2, in.swiggy.android.track.v4.viewmodels.p pVar, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.b = lVar;
        this.f67076c = hVar;
        this.f67077d = hVar2;
        this.f67078e = pVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        TrackImmersiveAdsService$initiateImmersiveAds$4 trackImmersiveAdsService$initiateImmersiveAds$4 = new TrackImmersiveAdsService$initiateImmersiveAds$4(this.b, this.f67076c, this.f67077d, this.f67078e, dVar);
        trackImmersiveAdsService$initiateImmersiveAds$4.f67075a = ((Number) obj).intValue();
        return trackImmersiveAdsService$initiateImmersiveAds$4;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((TrackImmersiveAdsService$initiateImmersiveAds$4) create(Integer.valueOf(((Number) obj).intValue()), (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        in.swiggy.android.track.databinding.h hVar = this.f67076c;
        in.swiggy.android.track.databinding.b0 b0Var = hVar.R;
        int i2 = this.f67075a;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        kotlin.l.b(obj);
        l lVar = this.b;
        if (!lVar.p()) {
            return Unit.f87273a;
        }
        View view = b0Var.f10142e;
        view.getClass();
        if (view.getVisibility() == 0) {
            in.swiggy.android.track.v4.viewmodels.immersiveads.h hVar2 = this.f67077d;
            if (hVar2 != null) {
                hVar2.j(i2);
            }
            if (lVar.z) {
                View view2 = b0Var.f10142e;
                view2.getClass();
                in.swiggy.android.instamart_widgets.di.b.X(view2, !lVar.p() ? 0 : lVar.e(((Number) ((q0) lVar.g()).getValue()).intValue()));
            }
            in.swiggy.android.track.v4.viewmodels.p pVar = this.f67078e;
            if (pVar.D4()) {
                if (pVar.K2.c()) {
                    lVar.f67267c.B1().r(pVar.p1);
                }
                if (!lVar.B.a()) {
                    View view3 = hVar.B.f10142e;
                    view3.getClass();
                    ViewGroup.LayoutParams layoutParams = view3.getLayoutParams();
                    ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : null;
                    lVar.u(marginLayoutParams != null ? marginLayoutParams.bottomMargin : 0);
                }
            } else {
                l.c(lVar, lVar.d());
            }
        }
        return Unit.f87273a;
    }
}
