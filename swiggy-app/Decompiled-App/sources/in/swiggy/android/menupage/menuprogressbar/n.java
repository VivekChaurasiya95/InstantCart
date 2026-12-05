package in.swiggy.android.menupage.menuprogressbar;

import android.animation.Animator;
import in.swiggy.android.dls.textview.DlsTextView;
import in.swiggy.android.tejas.feature.menuprogressbar.model.OfferNudgePresentationInfo;

/* JADX INFO: loaded from: classes6.dex */
public final class n implements Animator.AnimatorListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f56417a;
    public final /* synthetic */ DlsTextView b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ OfferNudgePresentationInfo f56418c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ DlsTextView f56419d;

    public /* synthetic */ n(DlsTextView dlsTextView, OfferNudgePresentationInfo offerNudgePresentationInfo, DlsTextView dlsTextView2, int i2) {
        this.f56417a = i2;
        this.b = dlsTextView;
        this.f56418c = offerNudgePresentationInfo;
        this.f56419d = dlsTextView2;
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
        int i2 = this.f56417a;
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        int i2 = this.f56417a;
        OfferNudgePresentationInfo offerNudgePresentationInfo = this.f56418c;
        DlsTextView dlsTextView = this.b;
        DlsTextView dlsTextView2 = this.f56419d;
        switch (i2) {
            case 0:
                dlsTextView.setVisibility(0);
                String header = offerNudgePresentationInfo.getHeader();
                if (header == null) {
                    header = "";
                }
                u.k(dlsTextView, header, offerNudgePresentationInfo.getHeaderImage(), false);
                dlsTextView2.setVisibility(0);
                String subHeader = offerNudgePresentationInfo.getSubHeader();
                u.k(dlsTextView2, subHeader != null ? subHeader : "", offerNudgePresentationInfo.getSubheaderImage(), false);
                break;
            case 1:
                break;
            default:
                dlsTextView.setVisibility(0);
                String header2 = offerNudgePresentationInfo.getHeader();
                if (header2 == null) {
                    header2 = "";
                }
                u.k(dlsTextView, header2, offerNudgePresentationInfo.getHeaderImage(), false);
                dlsTextView2.setVisibility(0);
                String subHeader2 = offerNudgePresentationInfo.getSubHeader();
                u.k(dlsTextView2, subHeader2 != null ? subHeader2 : "", offerNudgePresentationInfo.getSubheaderImage(), false);
                break;
        }
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationRepeat(Animator animator) {
        int i2 = this.f56417a;
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        switch (this.f56417a) {
            case 1:
                DlsTextView dlsTextView = this.b;
                dlsTextView.setVisibility(0);
                OfferNudgePresentationInfo offerNudgePresentationInfo = this.f56418c;
                String header = offerNudgePresentationInfo.getHeader();
                if (header == null) {
                    header = "";
                }
                u.k(dlsTextView, header, offerNudgePresentationInfo.getHeaderImage(), false);
                DlsTextView dlsTextView2 = this.f56419d;
                dlsTextView2.setVisibility(0);
                String subHeader = offerNudgePresentationInfo.getSubHeader();
                u.k(dlsTextView2, subHeader != null ? subHeader : "", offerNudgePresentationInfo.getSubheaderImage(), true);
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
