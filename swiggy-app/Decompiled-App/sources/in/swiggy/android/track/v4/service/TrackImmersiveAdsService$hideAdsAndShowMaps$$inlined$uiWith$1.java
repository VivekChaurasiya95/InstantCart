package in.swiggy.android.track.v4.service;

import android.animation.ValueAnimator;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewOutlineProvider;
import android.view.animation.DecelerateInterpolator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.appcompat.widget.a1;
import com.google.android.gms.maps.MapView;
import in.swiggy.android.track.databinding.j0;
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
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$BooleanRef;
import kotlin.ranges.r;
import kotlinx.coroutines.flow.q0;

/* JADX INFO: loaded from: classes7.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.track.v4.service.TrackImmersiveAdsService$hideAdsAndShowMaps$$inlined$uiWith$1", f = "TrackImmersiveAdsService.kt", l = {}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0002\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u0000*\u00020\u0001H\n"}, d2 = {"T", "Lkotlinx/coroutines/d0;", "<anonymous>"}, k = 3, mv = {2, 2, 0})
public final class TrackImmersiveAdsService$hideAdsAndShowMaps$$inlined$uiWith$1 extends SuspendLambda implements Function2<kotlinx.coroutines.d0, kotlin.coroutines.d<? super in.swiggy.android.track.v4.viewmodels.p>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f67023a;
    public final /* synthetic */ l b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ in.swiggy.android.track.v4.viewmodels.p f67024c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TrackImmersiveAdsService$hideAdsAndShowMaps$$inlined$uiWith$1(l lVar, in.swiggy.android.track.v4.viewmodels.p pVar, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.b = lVar;
        this.f67024c = pVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        TrackImmersiveAdsService$hideAdsAndShowMaps$$inlined$uiWith$1 trackImmersiveAdsService$hideAdsAndShowMaps$$inlined$uiWith$1 = new TrackImmersiveAdsService$hideAdsAndShowMaps$$inlined$uiWith$1(this.b, this.f67024c, dVar);
        trackImmersiveAdsService$hideAdsAndShowMaps$$inlined$uiWith$1.f67023a = obj;
        return trackImmersiveAdsService$hideAdsAndShowMaps$$inlined$uiWith$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((TrackImmersiveAdsService$hideAdsAndShowMaps$$inlined$uiWith$1) create((kotlinx.coroutines.d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    /* JADX WARN: Code duplicated, block: B:38:0x0179  */
    /* JADX WARN: Type inference failed for: r15v1 */
    /* JADX WARN: Type inference failed for: r15v2, types: [kotlin.coroutines.CoroutineContext, kotlin.coroutines.d, kotlinx.coroutines.CoroutineStart] */
    /* JADX WARN: Type inference failed for: r15v3 */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        ?? r15;
        WeakReference weakReference;
        final OrderTrackingStatusCardView orderTrackingStatusCardView;
        int width;
        final int height;
        kotlinx.coroutines.d0 d0Var = (kotlinx.coroutines.d0) this.f67023a;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        kotlin.l.b(obj);
        final l lVar = this.b;
        TrackOrderFragmentV4 trackOrderFragmentV4 = lVar.f67267c;
        TrackOrderFragmentV4 trackOrderFragmentV5 = lVar.f67267c;
        boolean zE = Intrinsics.e(((in.swiggy.android.track.v4.viewmodels.p) trackOrderFragmentV4.u1()).G2, Boolean.TRUE);
        in.swiggy.android.track.v4.viewmodels.p pVar = this.f67024c;
        if (!pVar.K2.f66480g || (weakReference = lVar.f67273i) == null || (orderTrackingStatusCardView = (OrderTrackingStatusCardView) weakReference.get()) == null) {
            r15 = 0;
        } else {
            ImageView miniMapExpandIcon = orderTrackingStatusCardView.getMiniMapExpandIcon();
            if (miniMapExpandIcon.getVisibility() == 0 && miniMapExpandIcon.getAlpha() != in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                miniMapExpandIcon.animate().cancel();
                miniMapExpandIcon.animate().alpha(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO).setDuration(150L).start();
            }
            if (lVar.p()) {
                final in.swiggy.android.track.databinding.h hVar = (in.swiggy.android.track.databinding.h) trackOrderFragmentV5.t1();
                final float f2 = trackOrderFragmentV5.getResources().getDisplayMetrics().density;
                final FrameLayout frameLayout = hVar.L;
                ClippedRelativeLayout clippedRelativeLayout = hVar.K;
                j0 j0Var = hVar.U;
                frameLayout.getClass();
                final int dimensionPixelSize = trackOrderFragmentV5.getResources().getDimensionPixelSize(in.swiggy.dls.componentkit.e.dls_ck_mini_map_width);
                final int i2 = (int) ((orderTrackingStatusCardView.org.npci.upi.security.pinactivitycomponent.CLConstants.CRED_TYPE_BINDING java.lang.String.f80784j.getVisibility() == 0 ? 92.0f : 151.0f) * f2);
                orderTrackingStatusCardView.getMiniMapHolder().setClipToOutline(false);
                orderTrackingStatusCardView.getMiniMapHolder().setOutlineProvider(ViewOutlineProvider.BOUNDS);
                final in.swiggy.android.track.v4.service.extension.a aVar = new in.swiggy.android.track.v4.service.extension.a(16.0f * f2);
                frameLayout.setOutlineProvider(aVar);
                frameLayout.setClipToOutline(true);
                int[] iArr = new int[2];
                Object parent = frameLayout.getParent();
                parent.getClass();
                ((View) parent).getLocationOnScreen(iArr);
                int[] iArr2 = new int[2];
                orderTrackingStatusCardView.getMiniMapHolder().getLocationOnScreen(iArr2);
                final ViewGroup.LayoutParams layoutParams = frameLayout.getLayoutParams();
                layoutParams.width = dimensionPixelSize;
                layoutParams.height = i2;
                frameLayout.setLayoutParams(layoutParams);
                frameLayout.setTranslationX(iArr2[0] - iArr[0]);
                frameLayout.setTranslationY(iArr2[1] - iArr[1]);
                frameLayout.bringToFront();
                j0Var.f10142e.setElevation(frameLayout.getElevation() + 2.0f);
                j0Var.f10142e.setTranslationZ(6.0f);
                DoCkViewUtilsKt.visible$default(frameLayout, false, 1, null);
                MapView mapView = hVar.E;
                mapView.getClass();
                com.google.common.util.concurrent.c.n(mapView, frameLayout);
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
                int height2 = clippedRelativeLayout.getHeight();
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
                r15 = 0;
                final int i3 = width;
                frameLayout.post(new Runnable() { // from class: in.swiggy.android.track.v4.service.extension.b
                    @Override // java.lang.Runnable
                    public final void run() {
                        final l lVar2 = lVar;
                        TrackOrderFragmentV4 trackOrderFragmentV6 = lVar2.f67267c;
                        if (!trackOrderFragmentV6.isAdded() || trackOrderFragmentV6.getView() == null) {
                            return;
                        }
                        int[] iArr3 = new int[2];
                        int[] iArr4 = new int[2];
                        final FrameLayout frameLayout2 = frameLayout;
                        frameLayout2.getLocationOnScreen(iArr3);
                        OrderTrackingStatusCardView orderTrackingStatusCardView2 = orderTrackingStatusCardView;
                        orderTrackingStatusCardView2.getMiniMapHolder().getLocationOnScreen(iArr4);
                        final float translationX = (iArr4[0] - iArr3[0]) + frameLayout2.getTranslationX();
                        final float translationY = frameLayout2.getTranslationY() + (iArr4[1] - iArr3[1]);
                        frameLayout2.setTranslationX(translationX);
                        frameLayout2.setTranslationY(translationY);
                        final int[] iArr5 = new int[2];
                        Object parent4 = frameLayout2.getParent();
                        parent4.getClass();
                        ((View) parent4).getLocationOnScreen(iArr5);
                        int[] iArr6 = new int[2];
                        in.swiggy.android.track.databinding.h hVar2 = hVar;
                        hVar2.K.getLocationOnScreen(iArr6);
                        final float f3 = iArr6[0] - iArr5[0];
                        final float f4 = iArr6[1] - iArr5[1];
                        Object parent5 = orderTrackingStatusCardView2.getParent();
                        final View view = parent5 instanceof View ? (View) parent5 : null;
                        final int[] iArr7 = new int[2];
                        if (view != null) {
                            view.getLocationOnScreen(iArr7);
                        }
                        int[] iArr8 = new int[2];
                        orderTrackingStatusCardView2.getLocationOnScreen(iArr8);
                        final int iIntValue = (((Number) ((q0) lVar2.g()).getValue()).intValue() + iArr8[1]) - iArr5[1];
                        if (iIntValue < 0) {
                            iIntValue = 0;
                        }
                        final float f5 = f2 * 65.0f;
                        boolean zE2 = Intrinsics.e(((p) trackOrderFragmentV6.u1()).G2, Boolean.TRUE);
                        ValueAnimator valueAnimator = lVar2.f67275k;
                        if (valueAnimator != null) {
                            valueAnimator.cancel();
                        }
                        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 1.0f);
                        lVar2.f67275k = valueAnimatorOfFloat;
                        final Ref$BooleanRef ref$BooleanRef = new Ref$BooleanRef();
                        final Ref$BooleanRef ref$BooleanRef2 = new Ref$BooleanRef();
                        Ref$BooleanRef ref$BooleanRef3 = new Ref$BooleanRef();
                        final int i4 = i3;
                        final int i5 = height;
                        final int i6 = dimensionPixelSize;
                        final int i7 = i2;
                        final ViewGroup.LayoutParams layoutParams2 = layoutParams;
                        final a aVar2 = aVar;
                        valueAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: in.swiggy.android.track.v4.service.extension.e
                            /* JADX WARN: Code duplicated, block: B:40:0x0109  */
                            /* JADX WARN: Code duplicated, block: B:42:0x010f  */
                            /* JADX WARN: Code duplicated, block: B:44:? A[RETURN, SYNTHETIC] */
                            /* JADX WARN: Code duplicated, block: B:45:? A[RETURN, SYNTHETIC] */
                            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                            public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                                int i8;
                                float f6;
                                float f7;
                                Ref$BooleanRef ref$BooleanRef4;
                                int i9;
                                valueAnimator2.getClass();
                                l lVar3 = lVar2;
                                boolean zP = lVar3.p();
                                TrackOrderFragmentV4 trackOrderFragmentV7 = lVar3.f67267c;
                                if (!zP) {
                                    valueAnimator2.cancel();
                                    return;
                                }
                                float animatedFraction = valueAnimator2.getAnimatedFraction();
                                float fC = r.c(animatedFraction / 0.6f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 1.0f);
                                float f8 = fC * fC * f5;
                                float fC2 = r.c((animatedFraction - 0.6f) / 0.39999998f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 1.0f);
                                Ref$BooleanRef ref$BooleanRef5 = ref$BooleanRef2;
                                boolean z = ref$BooleanRef5.f87424a;
                                int i10 = i4;
                                int i11 = i5;
                                if (!z && fC2 > in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                                    ref$BooleanRef5.f87424a = true;
                                    trackOrderFragmentV7.D1().l(i10, i11, 199);
                                }
                                float fSqrt = (float) Math.sqrt(fC2);
                                float f9 = fC2 * fC2;
                                int i12 = i6;
                                float f10 = i12;
                                int i13 = (int) (((i10 - i12) * fSqrt) + f10);
                                int i14 = i7;
                                float f11 = i14;
                                int i15 = (int) (((i11 - i14) * fSqrt) + f11);
                                ViewGroup.LayoutParams layoutParams3 = layoutParams2;
                                int i16 = layoutParams3.width;
                                FrameLayout frameLayout3 = frameLayout2;
                                if (i13 != i16 || i15 != layoutParams3.height) {
                                    layoutParams3.width = i13;
                                    layoutParams3.height = i15;
                                    frameLayout3.setLayoutParams(layoutParams3);
                                }
                                float f12 = (f10 / 2.0f) + (translationX - f8);
                                float f13 = (f11 / 2.0f) + (translationY - f8);
                                float f14 = i10;
                                float f15 = f3;
                                float f16 = i11;
                                float f17 = f4;
                                float fA = a1.a((f14 / 2.0f) + f15, f12, f9, f12);
                                float fA2 = a1.a((f16 / 2.0f) + f17, f13, f9, f13);
                                float f18 = i13;
                                float f19 = (f15 + f14) - f18;
                                if (f19 < in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                                    f19 = 0.0f;
                                }
                                float f20 = i15;
                                float f21 = (f17 + f16) - f20;
                                if (f21 < in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                                    f21 = 0.0f;
                                }
                                frameLayout3.setTranslationX(r.c(fA - (f18 / 2.0f), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, f19));
                                frameLayout3.setTranslationY(r.c(fA2 - (f20 / 2.0f), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, f21));
                                if (view == null || (i9 = lVar3.f67276l) <= 0) {
                                    i8 = iIntValue;
                                } else {
                                    i8 = (iArr7[1] + i9) - iArr5[1];
                                    if (i8 < 0) {
                                        i8 = 0;
                                    }
                                }
                                float f22 = i8;
                                if (frameLayout3.getTranslationY() + f20 > f22) {
                                    float translationY2 = f22 - frameLayout3.getTranslationY();
                                    f6 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                                    if (translationY2 >= in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                                        f7 = translationY2;
                                    }
                                    aVar2.b = f7;
                                    frameLayout3.invalidateOutline();
                                    if (animatedFraction >= 0.75f) {
                                        ref$BooleanRef4 = ref$BooleanRef;
                                        if (ref$BooleanRef4.f87424a) {
                                        }
                                        ref$BooleanRef4.f87424a = true;
                                        trackOrderFragmentV7.D1().i(false);
                                    }
                                }
                                f6 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                                f7 = f6;
                                aVar2.b = f7;
                                frameLayout3.invalidateOutline();
                                if (animatedFraction >= 0.75f) {
                                    ref$BooleanRef4 = ref$BooleanRef;
                                    if (ref$BooleanRef4.f87424a) {
                                        ref$BooleanRef4.f87424a = true;
                                        trackOrderFragmentV7.D1().i(false);
                                    }
                                }
                            }
                        });
                        valueAnimatorOfFloat.addListener(new h(ref$BooleanRef3, 0));
                        valueAnimatorOfFloat.addListener(new i(lVar2, valueAnimatorOfFloat, ref$BooleanRef3, hVar2, zE2, frameLayout2, orderTrackingStatusCardView2));
                        ((p) trackOrderFragmentV6.u1()).S3(false, zE2);
                        valueAnimatorOfFloat.setDuration(zE2 ? 500L : 0L);
                        valueAnimatorOfFloat.setInterpolator(new DecelerateInterpolator(1.5f));
                        valueAnimatorOfFloat.start();
                    }
                });
            } else {
                r15 = 0;
            }
        }
        kotlinx.coroutines.n.w(d0Var, in.swiggy.android.commons.utils.f.b().R0(), r15, new TrackImmersiveAdsService$hideAdsAndShowMaps$4$1(lVar, pVar, r15, zE), 2);
        in.swiggy.android.track.v4.viewmodels.p pVar2 = (in.swiggy.android.track.v4.viewmodels.p) trackOrderFragmentV5.u1();
        kotlinx.coroutines.n.w(d0Var, in.swiggy.android.commons.utils.f.b().w2(), r15, new TrackImmersiveAdsService$hideAdsAndShowMaps$4$2$1(pVar, pVar2, r15), 2);
        kotlinx.coroutines.n.w(d0Var, r15, r15, new TrackImmersiveAdsService$hideAdsAndShowMaps$4$2$2(pVar2, r15), 3);
        return pVar2;
    }
}
