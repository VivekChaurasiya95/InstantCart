package in.swiggy.dls.im.componentkit.items;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.widget.LinearLayout;
import kotlin.jvm.internal.Ref$BooleanRef;

/* JADX INFO: loaded from: classes8.dex */
public final class m0 extends AnimatorListenerAdapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Ref$BooleanRef f83897a;
    public final /* synthetic */ OfferFlippingView b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ long f83898c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ LinearLayout f83899d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f83900e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ LinearLayout f83901f;

    public m0(Ref$BooleanRef ref$BooleanRef, OfferFlippingView offerFlippingView, long j2, LinearLayout linearLayout, int i2, LinearLayout linearLayout2) {
        this.f83897a = ref$BooleanRef;
        this.b = offerFlippingView;
        this.f83898c = j2;
        this.f83899d = linearLayout;
        this.f83900e = i2;
        this.f83901f = linearLayout2;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
        animator.getClass();
        this.f83897a.f87424a = true;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        animator.getClass();
        OfferFlippingView offerFlippingView = this.b;
        if (offerFlippingView.f83733e == animator) {
            offerFlippingView.f83733e = null;
        }
        if (this.f83897a.f87424a) {
            return;
        }
        long j2 = this.f83898c;
        if (offerFlippingView.e(j2)) {
            this.f83899d.setTranslationY(this.f83900e);
            this.f83901f.setTranslationY(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
            offerFlippingView.f83739k = !offerFlippingView.f83739k;
            offerFlippingView.g(offerFlippingView.f83731c, j2);
        }
    }
}
