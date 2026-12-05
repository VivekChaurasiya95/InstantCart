package in.swiggy.android.track.v4.service;

import android.animation.ValueAnimator;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.DecelerateInterpolator;
import android.widget.FrameLayout;
import com.facebook.appevents.j;
import com.google.android.gms.maps.MapView;
import in.swiggy.android.tejas.r;
import in.swiggy.android.track.v4.fragment.TrackOrderFragmentV4;
import in.swiggy.android.track.v4.service.l;
import in.swiggy.android.track.v4.viewmodels.p;
import in.swiggy.android.track.views.ClippedRelativeLayout;
import in.swiggy.dls.common_component_kit.util.DoCkViewUtilsKt;
import in.swiggy.dls.componentkit.orderTracking.orderStatus.OrderTrackingStatusCardView;
import java.lang.ref.WeakReference;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref$BooleanRef;

/* JADX INFO: loaded from: classes7.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.track.v4.service.TrackImmersiveAdsService$hideMapAndShowAds$6$2$2$invokeSuspend$$inlined$uiWith$1", f = "TrackImmersiveAdsService.kt", l = {}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0002\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u0000*\u00020\u0001H\n"}, d2 = {"T", "Lkotlinx/coroutines/d0;", "<anonymous>"}, k = 3, mv = {2, 2, 0})
public final class TrackImmersiveAdsService$hideMapAndShowAds$6$2$2$invokeSuspend$$inlined$uiWith$1 extends SuspendLambda implements Function2<kotlinx.coroutines.d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f67064a;
    public final /* synthetic */ in.swiggy.android.track.v4.viewmodels.p b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ l f67065c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TrackImmersiveAdsService$hideMapAndShowAds$6$2$2$invokeSuspend$$inlined$uiWith$1(l lVar, in.swiggy.android.track.v4.viewmodels.p pVar, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.b = pVar;
        this.f67065c = lVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        TrackImmersiveAdsService$hideMapAndShowAds$6$2$2$invokeSuspend$$inlined$uiWith$1 trackImmersiveAdsService$hideMapAndShowAds$6$2$2$invokeSuspend$$inlined$uiWith$1 = new TrackImmersiveAdsService$hideMapAndShowAds$6$2$2$invokeSuspend$$inlined$uiWith$1(this.f67065c, this.b, dVar);
        trackImmersiveAdsService$hideMapAndShowAds$6$2$2$invokeSuspend$$inlined$uiWith$1.f67064a = obj;
        return trackImmersiveAdsService$hideMapAndShowAds$6$2$2$invokeSuspend$$inlined$uiWith$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((TrackImmersiveAdsService$hideMapAndShowAds$6$2$2$invokeSuspend$$inlined$uiWith$1) create((kotlinx.coroutines.d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        int width;
        int height;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        kotlin.l.b(obj);
        if (this.b.K2.f66480g) {
            final l lVar = this.f67065c;
            boolean zP = lVar.p();
            TrackOrderFragmentV4 trackOrderFragmentV4 = lVar.f67267c;
            if (zP) {
                WeakReference weakReference = lVar.f67273i;
                final OrderTrackingStatusCardView orderTrackingStatusCardView = weakReference != null ? (OrderTrackingStatusCardView) weakReference.get() : null;
                if (orderTrackingStatusCardView == null) {
                    ((in.swiggy.android.track.databinding.h) trackOrderFragmentV4.t1()).S.setLocked(false);
                } else {
                    Object parent = orderTrackingStatusCardView.getParent();
                    View view = parent instanceof View ? (View) parent : null;
                    lVar.f67276l = view != null ? view.getHeight() : 0;
                    in.swiggy.android.track.databinding.h hVar = (in.swiggy.android.track.databinding.h) trackOrderFragmentV4.t1();
                    final float f2 = trackOrderFragmentV4.getResources().getDisplayMetrics().density;
                    final FrameLayout frameLayout = hVar.L;
                    ClippedRelativeLayout clippedRelativeLayout = hVar.K;
                    frameLayout.getClass();
                    com.google.common.util.concurrent.c.o(lVar, false, true);
                    trackOrderFragmentV4.D1().i(true);
                    int width2 = clippedRelativeLayout.getWidth();
                    Integer numValueOf = Integer.valueOf(width2);
                    if (width2 <= 0) {
                        numValueOf = null;
                    }
                    if (numValueOf != null) {
                        width = numValueOf.intValue();
                    } else {
                        Object parent2 = frameLayout.getParent();
                        parent2.getClass();
                        width = ((View) parent2).getWidth();
                    }
                    int height2 = hVar.R.f10142e.getHeight();
                    Integer numValueOf2 = Integer.valueOf(height2);
                    if (height2 <= 0) {
                        numValueOf2 = null;
                    }
                    if (numValueOf2 != null) {
                        height = numValueOf2.intValue();
                    } else {
                        Object parent3 = frameLayout.getParent();
                        parent3.getClass();
                        height = ((View) parent3).getHeight();
                    }
                    final int dimensionPixelSize = trackOrderFragmentV4.getResources().getDimensionPixelSize(in.swiggy.dls.componentkit.e.dls_ck_mini_map_width);
                    final int i2 = (int) ((orderTrackingStatusCardView.org.npci.upi.security.pinactivitycomponent.CLConstants.CRED_TYPE_BINDING java.lang.String.f80784j.getVisibility() == 0 ? 92.0f : 151.0f) * f2);
                    final int i3 = width;
                    final int i4 = height;
                    final ViewGroup.LayoutParams layoutParams = frameLayout.getLayoutParams();
                    layoutParams.width = i3;
                    layoutParams.height = i4;
                    frameLayout.setLayoutParams(layoutParams);
                    frameLayout.setTranslationX(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                    frameLayout.setTranslationY(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                    frameLayout.setOutlineProvider(new in.swiggy.android.track.v4.service.extension.a(16.0f * f2));
                    frameLayout.setClipToOutline(true);
                    frameLayout.bringToFront();
                    DoCkViewUtilsKt.visible$default(frameLayout, false, 1, null);
                    MapView mapView = hVar.E;
                    mapView.getClass();
                    com.google.common.util.concurrent.c.n(mapView, frameLayout);
                    clippedRelativeLayout.setVisibility(4);
                    Function0 function0 = new Function0() { // from class: in.swiggy.android.track.v4.service.extension.d
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            final float f3 = f2;
                            final int i5 = dimensionPixelSize;
                            final int i6 = i2;
                            final int i7 = i3;
                            final int i8 = i4;
                            final ViewGroup.LayoutParams layoutParams2 = layoutParams;
                            final FrameLayout frameLayout2 = frameLayout;
                            final l lVar2 = lVar;
                            final OrderTrackingStatusCardView orderTrackingStatusCardView2 = orderTrackingStatusCardView;
                            frameLayout2.post(new Runnable() { // from class: in.swiggy.android.track.v4.service.extension.f
                                @Override // java.lang.Runnable
                                public final void run() {
                                    l lVar3 = lVar2;
                                    TrackOrderFragmentV4 trackOrderFragmentV5 = lVar3.f67267c;
                                    if (!trackOrderFragmentV5.isAdded() || trackOrderFragmentV5.getView() == null) {
                                        return;
                                    }
                                    final p pVar = (p) trackOrderFragmentV5.u1();
                                    int[] iArr = new int[2];
                                    int[] iArr2 = new int[2];
                                    final FrameLayout frameLayout3 = frameLayout2;
                                    frameLayout3.getLocationOnScreen(iArr);
                                    OrderTrackingStatusCardView orderTrackingStatusCardView3 = orderTrackingStatusCardView2;
                                    orderTrackingStatusCardView3.getLocationOnScreen(iArr2);
                                    float f4 = f3;
                                    float f5 = 5.0f * f4;
                                    int width3 = orderTrackingStatusCardView3.getWidth() + iArr2[0];
                                    final int i9 = i5;
                                    final float f6 = ((width3 - i9) - f5) - iArr[0];
                                    int visibility = orderTrackingStatusCardView3.org.npci.upi.security.pinactivitycomponent.CLConstants.CRED_TYPE_BINDING java.lang.String.f80784j.getVisibility();
                                    final int i10 = i6;
                                    int i11 = visibility == 0 ? (int) (151.0f * f4) : i10;
                                    int i12 = iArr2[1];
                                    final float height3 = (pVar.K2.c() ? ((i12 + orderTrackingStatusCardView3.getHeight()) - i11) - f5 : i12 + f5) - iArr[1];
                                    trackOrderFragmentV5.D1().m(i9, i10, r.ERROR_CODE_BAD_REQUEST, true);
                                    ValueAnimator valueAnimator = lVar3.f67275k;
                                    if (valueAnimator != null) {
                                        valueAnimator.cancel();
                                    }
                                    ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 1.0f);
                                    lVar3.f67275k = valueAnimatorOfFloat;
                                    Ref$BooleanRef ref$BooleanRef = new Ref$BooleanRef();
                                    final ViewGroup.LayoutParams layoutParams3 = layoutParams2;
                                    final int i13 = i7;
                                    final int i14 = i8;
                                    valueAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: in.swiggy.android.track.v4.service.extension.g
                                        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                                        public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                                            valueAnimator2.getClass();
                                            boolean zC = j.C(pVar.G2);
                                            FrameLayout frameLayout4 = frameLayout3;
                                            if (zC) {
                                                valueAnimator2.cancel();
                                                frameLayout4.setClipToOutline(true);
                                                return;
                                            }
                                            float animatedFraction = valueAnimator2.getAnimatedFraction();
                                            int i15 = i9;
                                            int i16 = i13;
                                            int i17 = i16 + ((int) ((i15 - i16) * animatedFraction));
                                            ViewGroup.LayoutParams layoutParams4 = layoutParams3;
                                            layoutParams4.width = i17;
                                            int i18 = i10;
                                            int i19 = i14;
                                            layoutParams4.height = i19 + ((int) ((i18 - i19) * animatedFraction));
                                            frameLayout4.setLayoutParams(layoutParams4);
                                            frameLayout4.setTranslationX(f6 * animatedFraction);
                                            frameLayout4.setTranslationY(height3 * animatedFraction);
                                        }
                                    });
                                    pVar.S3(true, true);
                                    valueAnimatorOfFloat.addListener(new h(ref$BooleanRef, 1));
                                    valueAnimatorOfFloat.addListener(new in.swiggy.android.feature.collection.service.f(lVar3, valueAnimatorOfFloat, ref$BooleanRef, orderTrackingStatusCardView3, 3));
                                    valueAnimatorOfFloat.setDuration(400L);
                                    valueAnimatorOfFloat.setInterpolator(new DecelerateInterpolator(2.0f));
                                    valueAnimatorOfFloat.start();
                                }
                            });
                            return Unit.f87273a;
                        }
                    };
                    orderTrackingStatusCardView.getMiniMapHolder().setVisibility(0);
                    orderTrackingStatusCardView.requestLayout();
                    orderTrackingStatusCardView.post(new in.swiggy.android.splashrevamped.helper.e(4, lVar, function0));
                }
            }
        }
        return Unit.f87273a;
    }
}
