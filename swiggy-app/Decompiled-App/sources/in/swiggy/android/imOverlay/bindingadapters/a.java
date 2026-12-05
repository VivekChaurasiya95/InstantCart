package in.swiggy.android.imOverlay.bindingadapters;

import android.animation.ValueAnimator;
import android.view.View;
import android.view.ViewGroup;
import com.appsflyer.internal.k;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class a implements ValueAnimator.AnimatorUpdateListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f52523a;
    public final /* synthetic */ ViewGroup.LayoutParams b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ View f52524c;

    public /* synthetic */ a(View view, int i2, ViewGroup.LayoutParams layoutParams) {
        this.f52523a = i2;
        this.b = layoutParams;
        this.f52524c = view;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        int i2 = this.f52523a;
        View view = this.f52524c;
        ViewGroup.LayoutParams layoutParams = this.b;
        Object objF = k.f(valueAnimator);
        switch (i2) {
            case 0:
                layoutParams.height = ((Integer) objF).intValue();
                view.setLayoutParams(layoutParams);
                break;
            default:
                layoutParams.height = ((Integer) objF).intValue();
                view.setLayoutParams(layoutParams);
                break;
        }
    }
}
