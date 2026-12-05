package in.swiggy.android.activityservices.impl.quickOverlayAnimation;

import android.transition.Transition;
import android.view.View;
import android.view.animation.DecelerateInterpolator;
import androidx.lifecycle.LifecycleOwnerKt;
import in.swiggy.android.activities.QuickOverlayActivity;
import in.swiggy.android.databinding.b2;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class k implements Transition.TransitionListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ l f29914a;
    public final /* synthetic */ QuickOverlayActivity b;

    public k(l lVar, QuickOverlayActivity quickOverlayActivity) {
        this.f29914a = lVar;
        this.b = quickOverlayActivity;
    }

    @Override // android.transition.Transition.TransitionListener
    public final void onTransitionCancel(Transition transition) {
    }

    @Override // android.transition.Transition.TransitionListener
    public final void onTransitionEnd(Transition transition) {
        l lVar = this.f29914a;
        Iterator it = ((List) lVar.f29917d.getF87262a()).iterator();
        while (it.hasNext()) {
            ((View) it.next()).animate().alpha(1.0f).translationY(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO).setDuration(200L).setInterpolator(new DecelerateInterpolator()).start();
        }
        lVar.b.w.setTransitionName(null);
    }

    @Override // android.transition.Transition.TransitionListener
    public final void onTransitionPause(Transition transition) {
    }

    @Override // android.transition.Transition.TransitionListener
    public final void onTransitionResume(Transition transition) {
    }

    @Override // android.transition.Transition.TransitionListener
    public final void onTransitionStart(Transition transition) {
        b2 b2Var = this.f29914a.b;
        b2Var.getClass();
        kotlinx.coroutines.n.w(LifecycleOwnerKt.getLifecycleScope(this.b), null, null, new QuickOverlayUtility$startSmoothEnterSpringAnimations$1(b2Var, null), 3);
    }
}
