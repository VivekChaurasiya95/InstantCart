package in.swiggy.android.fragments.dynamicWidget;

import android.animation.Animator;
import android.widget.FrameLayout;
import androidx.databinding.z;
import androidx.lifecycle.LifecycleCoroutineScope;
import androidx.lifecycle.LifecycleOwnerKt;
import com.airbnb.lottie.LottieAnimationView;
import in.swiggy.android.commonapp.databinding.t4;
import in.swiggy.android.dls.DLSLottieAnimationView;
import in.swiggy.android.fragments.p004dynamicwidget.DynamicWidgetDismissType;
import in.swiggy.android.tejas.commons.feature.listing.cta.model.CtaMetaInfo;
import in.swiggy.android.tejas.commons.listing.cta.model.CTA;
import kotlinx.coroutines.internal.m;
import kotlinx.coroutines.n;
import kotlinx.coroutines.o0;

/* JADX INFO: loaded from: classes6.dex */
public final class e implements Animator.AnimatorListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ DynamicWidgetFragment f51399a;
    public final /* synthetic */ LottieAnimationView b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ z f51400c;

    public e(DynamicWidgetFragment dynamicWidgetFragment, DLSLottieAnimationView dLSLottieAnimationView, z zVar) {
        this.f51399a = dynamicWidgetFragment;
        this.b = dLSLottieAnimationView;
        this.f51400c = zVar;
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
        animator.getClass();
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        CtaMetaInfo meta;
        Integer numY1;
        Integer numY2;
        animator.getClass();
        DynamicWidgetFragment dynamicWidgetFragment = this.f51399a;
        dynamicWidgetFragment.O1().G.f(false);
        if (dynamicWidgetFragment.z1() && (dynamicWidgetFragment.y1() == null || (((numY1 = dynamicWidgetFragment.y1()) != null && numY1.intValue() < 0) || ((numY2 = dynamicWidgetFragment.y1()) != null && numY2.intValue() == 0)))) {
            this.b.k();
            dynamicWidgetFragment.x1(DynamicWidgetDismissType.AUTO_DISMISS);
        }
        FrameLayout frameLayout = ((t4) this.f51400c).z;
        frameLayout.getClass();
        CTA ctaF1 = dynamicWidgetFragment.F1();
        String ctaImage = (ctaF1 == null || (meta = ctaF1.getMeta()) == null) ? null : meta.getCtaImage();
        if (ctaImage == null || ctaImage.length() == 0) {
            frameLayout.setVisibility(8);
            return;
        }
        frameLayout.setVisibility(0);
        frameLayout.setAlpha(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
        frameLayout.animate().alpha(1.0f).setDuration(200L).getClass();
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationRepeat(Animator animator) {
        animator.getClass();
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        animator.getClass();
        in.swiggy.android.commonapp.navigator.d dVar = DynamicWidgetFragment.L2;
        DynamicWidgetFragment dynamicWidgetFragment = this.f51399a;
        Integer numY1 = dynamicWidgetFragment.y1();
        if (numY1 != null) {
            int iIntValue = numY1.intValue();
            if (iIntValue > 0 && dynamicWidgetFragment.z1()) {
                LifecycleCoroutineScope lifecycleScope = LifecycleOwnerKt.getLifecycleScope(dynamicWidgetFragment);
                kotlinx.coroutines.scheduling.e eVar = o0.f88175a;
                n.w(lifecycleScope, m.f88127a, null, new DynamicWidgetFragment$initLottieBanner$3$onAnimationStart$1$1(dynamicWidgetFragment, iIntValue, null), 2);
            }
            if (iIntValue > 0 || !dynamicWidgetFragment.z1()) {
                return;
            }
            LottieAnimationView lottieAnimationView = this.b;
            lottieAnimationView.setRepeatCount(0);
            lottieAnimationView.setRepeatMode(0);
        }
    }
}
