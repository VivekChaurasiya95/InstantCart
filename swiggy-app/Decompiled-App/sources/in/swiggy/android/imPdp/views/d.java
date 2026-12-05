package in.swiggy.android.imPdp.views;

import android.animation.ValueAnimator;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class d implements ValueAnimator.AnimatorUpdateListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f53025a;
    public final /* synthetic */ IMPdpChildLayout b;

    public /* synthetic */ d(IMPdpChildLayout iMPdpChildLayout, int i2) {
        this.f53025a = i2;
        this.b = iMPdpChildLayout;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        int i2 = this.f53025a;
        IMPdpChildLayout iMPdpChildLayout = this.b;
        switch (i2) {
            case 0:
                int i3 = IMPdpChildLayout.x;
                iMPdpChildLayout.f52978e = ((Integer) com.appsflyer.internal.k.f(valueAnimator)).intValue();
                iMPdpChildLayout.x();
                break;
            default:
                IMPdpChildLayout.l(iMPdpChildLayout, valueAnimator);
                break;
        }
    }
}
