package in.swiggy.android.dochatbot.viewmodels;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import in.swiggy.android.dls.DLSLottieAnimationView;
import in.swiggy.android.instamart.discovery.landing.compose.screen.g1;
import in.swiggy.android.tejas.feature.menuprogressbar.model.OfferNudgePresentationInfo;
import in.swiggy.dls.componentkit.databinding.m2;
import in.swiggy.dls.componentkit.orderTracking.orderStatus.OrderTrackingStatusCardView;
import java.lang.ref.WeakReference;
import kotlin.Result;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Ref$BooleanRef;

/* JADX INFO: loaded from: classes6.dex */
public final class p implements Animator.AnimatorListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f45673a;
    public final /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f45674c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f45675d;

    public /* synthetic */ p(int i2, Object obj, Object obj2, Object obj3) {
        this.f45673a = i2;
        this.b = obj;
        this.f45674c = obj2;
        this.f45675d = obj3;
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
        switch (this.f45673a) {
            case 0:
                animator.getClass();
                ((Ref$BooleanRef) this.f45675d).f87424a = true;
                break;
            case 3:
                animator.getClass();
                break;
        }
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) throws Throwable {
        Function1 function1;
        int i2 = this.f45673a;
        Object obj = this.b;
        Object obj2 = this.f45675d;
        Object obj3 = this.f45674c;
        switch (i2) {
            case 0:
                animator.getClass();
                ((AnimatorSet) obj).removeListener(this);
                kotlinx.coroutines.m mVar = (kotlinx.coroutines.m) obj3;
                if (mVar.x()) {
                    kotlin.k kVar = Result.b;
                    mVar.resumeWith(Boolean.valueOf(!((Ref$BooleanRef) obj2).f87424a));
                }
                break;
            case 1:
                DLSLottieAnimationView dLSLottieAnimationView = (DLSLottieAnimationView) obj2;
                ((AnimatorSet) obj).removeAllListeners();
                if (((OfferNudgePresentationInfo) obj3).getShowUnlockAnimation()) {
                    dLSLottieAnimationView.setVisibility(0);
                    dLSLottieAnimationView.j();
                }
                break;
            case 2:
                TextView textView = (TextView) obj;
                textView.setText((String) obj3);
                ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(textView.getHeight(), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                ((in.swiggy.android.mxn.feature.container.model.b) obj2).getClass();
                valueAnimatorOfFloat.setDuration(200L);
                valueAnimatorOfFloat.setInterpolator(new AccelerateDecelerateInterpolator());
                valueAnimatorOfFloat.addUpdateListener(new androidx.recyclerview.widget.w(textView, 13));
                valueAnimatorOfFloat.start();
                break;
            case 3:
                animator.getClass();
                in.swiggy.android.searchresults.flashanimation.b bVar = (in.swiggy.android.searchresults.flashanimation.b) obj3;
                bVar.b(false);
                bVar.b.f("");
                ((Function1) obj2).invoke(bVar.f64020h);
                break;
            case 4:
                in.swiggy.android.track.databinding.h hVar = (in.swiggy.android.track.databinding.h) obj3;
                if (((in.swiggy.android.track.v4.service.l) obj).p()) {
                    hVar.B.f10142e.setEnabled(true);
                    hVar.K.setOutlineProvider(null);
                    hVar.F.setClipToOutline(false);
                    Function0 function0 = (Function0) obj2;
                    if (function0 != null) {
                        function0.invoke();
                    }
                }
                break;
            default:
                ((g1) obj).invoke();
                ConstraintLayout constraintLayout = ((m2) obj3).f80592a;
                OrderTrackingStatusCardView orderTrackingStatusCardView = (OrderTrackingStatusCardView) obj2;
                in.swiggy.dls.componentkit.orderTracking.orderStatus.b model = orderTrackingStatusCardView.getModel();
                if (model != null && (function1 = model.q) != null) {
                    function1.invoke(new WeakReference(constraintLayout));
                }
                orderTrackingStatusCardView.setSecondaryCTAPillExpandAnimating$dls_component_kit(false);
                break;
        }
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationRepeat(Animator animator) {
        switch (this.f45673a) {
            case 0:
                animator.getClass();
                break;
            case 3:
                animator.getClass();
                break;
        }
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        switch (this.f45673a) {
            case 0:
                animator.getClass();
                break;
            case 3:
                animator.getClass();
                ((Function0) this.b).invoke();
                break;
        }
    }

    private final void a(Animator animator) {
    }

    private final void b(Animator animator) {
    }

    private final void c(Animator animator) {
    }

    private final void d(Animator animator) {
    }

    private final void e(Animator animator) {
    }

    private final void f(Animator animator) {
    }

    private final void g(Animator animator) {
    }

    private final void h(Animator animator) {
    }

    private final void i(Animator animator) {
    }

    private final void j(Animator animator) {
    }

    private final void k(Animator animator) {
    }

    private final void l(Animator animator) {
    }
}
