package in.swiggy.dls.componentkit.orderTracking.orderStatus;

import android.animation.Animator;
import androidx.constraintlayout.widget.ConstraintLayout;

/* JADX INFO: loaded from: classes8.dex */
public final class h implements Animator.AnimatorListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f81283a;
    public final /* synthetic */ OrderTrackingStatusCardView b;

    public /* synthetic */ h(OrderTrackingStatusCardView orderTrackingStatusCardView, int i2) {
        this.f81283a = i2;
        this.b = orderTrackingStatusCardView;
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
        int i2 = this.f81283a;
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        switch (this.f81283a) {
            case 0:
                OrderTrackingStatusCardView orderTrackingStatusCardView = this.b;
                orderTrackingStatusCardView.getOrg.npci.upi.security.pinactivitycomponent.CLConstants.CRED_TYPE_BINDING java.lang.String().t.setVisibility(8);
                orderTrackingStatusCardView.getOrg.npci.upi.security.pinactivitycomponent.CLConstants.CRED_TYPE_BINDING java.lang.String().M.setVisibility(8);
                orderTrackingStatusCardView.getOrg.npci.upi.security.pinactivitycomponent.CLConstants.CRED_TYPE_BINDING java.lang.String().J.setVisibility(8);
                orderTrackingStatusCardView.getOrg.npci.upi.security.pinactivitycomponent.CLConstants.CRED_TYPE_BINDING java.lang.String().f80783i.setVisibility(8);
                orderTrackingStatusCardView.getOrg.npci.upi.security.pinactivitycomponent.CLConstants.CRED_TYPE_BINDING java.lang.String().H.setVisibility(8);
                orderTrackingStatusCardView.getOrg.npci.upi.security.pinactivitycomponent.CLConstants.CRED_TYPE_BINDING java.lang.String().f80777c.setVisibility(8);
                orderTrackingStatusCardView.getOrg.npci.upi.security.pinactivitycomponent.CLConstants.CRED_TYPE_BINDING java.lang.String().b.setVisibility(8);
                orderTrackingStatusCardView.getOrg.npci.upi.security.pinactivitycomponent.CLConstants.CRED_TYPE_BINDING java.lang.String().I.setVisibility(8);
                orderTrackingStatusCardView.getOrg.npci.upi.security.pinactivitycomponent.CLConstants.CRED_TYPE_BINDING java.lang.String().r.setVisibility(8);
                orderTrackingStatusCardView.getOrg.npci.upi.security.pinactivitycomponent.CLConstants.CRED_TYPE_BINDING java.lang.String().B.setVisibility(8);
                orderTrackingStatusCardView.getOrg.npci.upi.security.pinactivitycomponent.CLConstants.CRED_TYPE_BINDING java.lang.String().K.setVisibility(8);
                orderTrackingStatusCardView.getOrg.npci.upi.security.pinactivitycomponent.CLConstants.CRED_TYPE_BINDING java.lang.String().L.setVisibility(8);
                in.swiggy.android.widget.grid.rxcards.view.di.b.u0(orderTrackingStatusCardView);
                break;
        }
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationRepeat(Animator animator) {
        int i2 = this.f81283a;
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        switch (this.f81283a) {
            case 0:
                break;
            default:
                OrderTrackingStatusCardView orderTrackingStatusCardView = this.b;
                in.swiggy.android.widget.grid.rxcards.view.di.b.u0(orderTrackingStatusCardView);
                orderTrackingStatusCardView.getOrg.npci.upi.security.pinactivitycomponent.CLConstants.CRED_TYPE_BINDING java.lang.String().x.setVisibility(8);
                orderTrackingStatusCardView.getOrg.npci.upi.security.pinactivitycomponent.CLConstants.CRED_TYPE_BINDING java.lang.String().t.setVisibility(8);
                orderTrackingStatusCardView.getOrg.npci.upi.security.pinactivitycomponent.CLConstants.CRED_TYPE_BINDING java.lang.String().M.setVisibility(8);
                orderTrackingStatusCardView.getOrg.npci.upi.security.pinactivitycomponent.CLConstants.CRED_TYPE_BINDING java.lang.String().J.setVisibility(8);
                orderTrackingStatusCardView.getOrg.npci.upi.security.pinactivitycomponent.CLConstants.CRED_TYPE_BINDING java.lang.String().f80783i.setVisibility(8);
                orderTrackingStatusCardView.getOrg.npci.upi.security.pinactivitycomponent.CLConstants.CRED_TYPE_BINDING java.lang.String().H.setVisibility(8);
                orderTrackingStatusCardView.getOrg.npci.upi.security.pinactivitycomponent.CLConstants.CRED_TYPE_BINDING java.lang.String().f80777c.setVisibility(8);
                orderTrackingStatusCardView.getOrg.npci.upi.security.pinactivitycomponent.CLConstants.CRED_TYPE_BINDING java.lang.String().b.setVisibility(8);
                orderTrackingStatusCardView.getOrg.npci.upi.security.pinactivitycomponent.CLConstants.CRED_TYPE_BINDING java.lang.String().I.setVisibility(8);
                orderTrackingStatusCardView.getOrg.npci.upi.security.pinactivitycomponent.CLConstants.CRED_TYPE_BINDING java.lang.String().r.setVisibility(8);
                orderTrackingStatusCardView.getOrg.npci.upi.security.pinactivitycomponent.CLConstants.CRED_TYPE_BINDING java.lang.String().B.setVisibility(8);
                orderTrackingStatusCardView.getOrg.npci.upi.security.pinactivitycomponent.CLConstants.CRED_TYPE_BINDING java.lang.String().K.setVisibility(8);
                orderTrackingStatusCardView.getOrg.npci.upi.security.pinactivitycomponent.CLConstants.CRED_TYPE_BINDING java.lang.String().L.setVisibility(8);
                orderTrackingStatusCardView.getOrg.npci.upi.security.pinactivitycomponent.CLConstants.CRED_TYPE_BINDING java.lang.String().f80785k.setVisibility(8);
                orderTrackingStatusCardView.setSetDataModelFromMinimized$dls_component_kit(true);
                b model = orderTrackingStatusCardView.getModel();
                if (model != null) {
                    orderTrackingStatusCardView.setDataModel(model);
                }
                androidx.work.impl.utils.a.g((ConstraintLayout) orderTrackingStatusCardView.getOrg.npci.upi.security.pinactivitycomponent.CLConstants.CRED_TYPE_BINDING java.lang.String().y.f79270j, 8, false);
                androidx.work.impl.utils.a.g(orderTrackingStatusCardView.getOrg.npci.upi.security.pinactivitycomponent.CLConstants.CRED_TYPE_BINDING java.lang.String().w, 8, false);
                androidx.work.impl.utils.a.g(orderTrackingStatusCardView.getOrg.npci.upi.security.pinactivitycomponent.CLConstants.CRED_TYPE_BINDING java.lang.String().f80785k, 8, false);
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
}
