package in.swiggy.android.track.v4.service.extension;

import android.animation.Animator;
import android.animation.ValueAnimator;
import android.view.ViewGroup;
import android.view.ViewOutlineProvider;
import android.view.ViewParent;
import android.widget.FrameLayout;
import com.google.android.gms.maps.MapView;
import in.swiggy.android.track.databinding.j0;
import in.swiggy.android.track.v4.fragment.TrackOrderFragmentV4;
import in.swiggy.android.track.v4.navigation.b0;
import in.swiggy.android.track.v4.service.l;
import in.swiggy.android.track.v4.viewmodels.p;
import in.swiggy.android.track.views.ClippedRelativeLayout;
import in.swiggy.android.track.views.LockableFrameLayout;
import in.swiggy.dls.componentkit.orderTracking.orderStatus.OrderTrackingStatusCardView;
import kotlin.jvm.internal.Ref$BooleanRef;

/* JADX INFO: loaded from: classes7.dex */
public final class i implements Animator.AnimatorListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ l f67220a;
    public final /* synthetic */ ValueAnimator b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Ref$BooleanRef f67221c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ in.swiggy.android.track.databinding.h f67222d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f67223e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ FrameLayout f67224f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ OrderTrackingStatusCardView f67225g;

    public i(l lVar, ValueAnimator valueAnimator, Ref$BooleanRef ref$BooleanRef, in.swiggy.android.track.databinding.h hVar, boolean z, FrameLayout frameLayout, OrderTrackingStatusCardView orderTrackingStatusCardView) {
        this.f67220a = lVar;
        this.b = valueAnimator;
        this.f67221c = ref$BooleanRef;
        this.f67222d = hVar;
        this.f67223e = z;
        this.f67224f = frameLayout;
        this.f67225g = orderTrackingStatusCardView;
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        in.swiggy.android.track.databinding.h hVar = this.f67222d;
        ClippedRelativeLayout clippedRelativeLayout = hVar.K;
        j0 j0Var = hVar.U;
        LockableFrameLayout lockableFrameLayout = hVar.S;
        l lVar = this.f67220a;
        ValueAnimator valueAnimator = lVar.f67275k;
        TrackOrderFragmentV4 trackOrderFragmentV4 = lVar.f67267c;
        if (valueAnimator == this.b) {
            if (this.f67221c.f87424a) {
                lVar.f67275k = null;
                if (lVar.p()) {
                    lockableFrameLayout.setLocked(false);
                    return;
                }
                return;
            }
            if (!lVar.p()) {
                lVar.f67275k = null;
                return;
            }
            p pVar = (p) trackOrderFragmentV4.u1();
            lVar.l(true);
            com.google.common.util.concurrent.c.o(lVar, true, this.f67223e);
            pVar.P4(true);
            pVar.b2.setValue(new in.swiggy.android.commons.utils.l(new b0(false)));
            FrameLayout frameLayout = this.f67224f;
            frameLayout.setClipToOutline(false);
            ViewOutlineProvider viewOutlineProvider = ViewOutlineProvider.BOUNDS;
            frameLayout.setOutlineProvider(viewOutlineProvider);
            j0Var.f10142e.setElevation(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
            j0Var.f10142e.setTranslationZ(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
            clippedRelativeLayout.setVisibility(0);
            MapView mapView = hVar.E;
            mapView.getClass();
            ViewParent parent = mapView.getParent();
            ViewGroup viewGroup = parent instanceof ViewGroup ? (ViewGroup) parent : null;
            if (viewGroup != null) {
                viewGroup.removeView(mapView);
            }
            clippedRelativeLayout.addView(mapView, 0, new ViewGroup.LayoutParams(-1, -1));
            mapView.setTranslationX(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
            mapView.setTranslationY(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
            mapView.setVisibility(0);
            mapView.setClipToOutline(false);
            mapView.setOutlineProvider(viewOutlineProvider);
            mapView.invalidate();
            p.O4(pVar, true, 2);
            if (pVar.K2.c()) {
                trackOrderFragmentV4.D1().j(this.f67225g);
            }
            lVar.f67275k = null;
            lockableFrameLayout.setLocked(false);
            mapView.post(new in.swiggy.android.commonsui.utils.itemanimators.c(lVar, frameLayout, false, 6));
        }
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationRepeat(Animator animator) {
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
    }
}
