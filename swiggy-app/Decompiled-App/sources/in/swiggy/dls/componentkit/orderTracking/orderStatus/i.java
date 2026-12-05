package in.swiggy.dls.componentkit.orderTracking.orderStatus;

import android.animation.Animator;
import android.widget.LinearLayout;
import androidx.constraintlayout.widget.ConstraintLayout;

/* JADX INFO: loaded from: classes8.dex */
public final class i implements Animator.AnimatorListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f81284a;
    public final /* synthetic */ OrderTrackingStatusCardView b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ boolean f81285c;

    public /* synthetic */ i(OrderTrackingStatusCardView orderTrackingStatusCardView, boolean z, int i2) {
        this.f81284a = i2;
        this.b = orderTrackingStatusCardView;
        this.f81285c = z;
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
        int i2 = this.f81284a;
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        int i2 = this.f81284a;
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationRepeat(Animator animator) {
        int i2 = this.f81284a;
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        int i2 = this.f81284a;
        boolean z = this.f81285c;
        OrderTrackingStatusCardView orderTrackingStatusCardView = this.b;
        switch (i2) {
            case 0:
                androidx.work.impl.utils.a.g(orderTrackingStatusCardView.getOrg.npci.upi.security.pinactivitycomponent.CLConstants.CRED_TYPE_BINDING java.lang.String().B, 8, z);
                break;
            case 1:
                ((ConstraintLayout) orderTrackingStatusCardView.getOrg.npci.upi.security.pinactivitycomponent.CLConstants.CRED_TYPE_BINDING java.lang.String().y.f79270j).setVisibility(0);
                ((ConstraintLayout) orderTrackingStatusCardView.getOrg.npci.upi.security.pinactivitycomponent.CLConstants.CRED_TYPE_BINDING java.lang.String().y.f79270j).setAlpha(1.0f);
                ((LinearLayout) orderTrackingStatusCardView.getOrg.npci.upi.security.pinactivitycomponent.CLConstants.CRED_TYPE_BINDING java.lang.String().y.f79269i).setAlpha(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                androidx.work.impl.utils.a.q((LinearLayout) orderTrackingStatusCardView.getOrg.npci.upi.security.pinactivitycomponent.CLConstants.CRED_TYPE_BINDING java.lang.String().y.f79271k, z);
                orderTrackingStatusCardView.u();
                if (orderTrackingStatusCardView.getOrg.npci.upi.security.pinactivitycomponent.CLConstants.CRED_TYPE_BINDING java.lang.String().f80785k.getComposition() != null) {
                    orderTrackingStatusCardView.getOrg.npci.upi.security.pinactivitycomponent.CLConstants.CRED_TYPE_BINDING java.lang.String().f80785k.setAlpha(1.0f);
                    orderTrackingStatusCardView.getOrg.npci.upi.security.pinactivitycomponent.CLConstants.CRED_TYPE_BINDING java.lang.String().f80785k.setVisibility(0);
                }
                break;
            default:
                androidx.work.impl.utils.a.q((LinearLayout) orderTrackingStatusCardView.getOrg.npci.upi.security.pinactivitycomponent.CLConstants.CRED_TYPE_BINDING java.lang.String().y.f79269i, z);
                androidx.work.impl.utils.a.q(orderTrackingStatusCardView.getOrg.npci.upi.security.pinactivitycomponent.CLConstants.CRED_TYPE_BINDING java.lang.String().w, z);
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
}
