package in.swiggy.android.blpathways.view;

import android.animation.ValueAnimator;
import android.content.res.ColorStateList;
import android.view.View;
import com.google.android.material.textview.MaterialTextView;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class d implements ValueAnimator.AnimatorUpdateListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f30685a;
    public final /* synthetic */ View b;

    public /* synthetic */ d(View view, int i2) {
        this.f30685a = i2;
        this.b = view;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        int i2 = this.f30685a;
        View view = this.b;
        switch (i2) {
            case 0:
                ((MaterialTextView) view).setTextColor(ColorStateList.valueOf(((Integer) com.appsflyer.internal.k.f(valueAnimator)).intValue()));
                break;
            default:
                ((r) view).scrollTo(((Integer) com.appsflyer.internal.k.f(valueAnimator)).intValue(), 0);
                break;
        }
    }
}
