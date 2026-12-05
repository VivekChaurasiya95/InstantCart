package in.swiggy.android.discovery.category;

import android.animation.ValueAnimator;
import in.swiggy.android.dls.textview.DlsTextView;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class e implements ValueAnimator.AnimatorUpdateListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f41673a;
    public final /* synthetic */ DlsTextView b;

    public /* synthetic */ e(int i2, DlsTextView dlsTextView) {
        this.f41673a = i2;
        this.b = dlsTextView;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        int i2 = this.f41673a;
        DlsTextView dlsTextView = this.b;
        switch (i2) {
            case 0:
                dlsTextView.setTranslationX(((Float) com.appsflyer.internal.k.f(valueAnimator)).floatValue());
                break;
            case 1:
                dlsTextView.setTranslationX(((Float) com.appsflyer.internal.k.f(valueAnimator)).floatValue());
                break;
            default:
                DlsTextView.q(dlsTextView, valueAnimator);
                break;
        }
    }
}
