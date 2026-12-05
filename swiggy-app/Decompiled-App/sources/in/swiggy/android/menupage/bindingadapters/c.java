package in.swiggy.android.menupage.bindingadapters;

import android.animation.ValueAnimator;
import android.view.View;
import androidx.cardview.widget.CardView;
import com.appsflyer.internal.k;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class c implements ValueAnimator.AnimatorUpdateListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f56193a = 1;
    public final /* synthetic */ int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f56194c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ View f56195d;

    public /* synthetic */ c(View view, int i2, int i3) {
        this.b = i2;
        this.f56194c = i3;
        this.f56195d = view;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        int i2 = this.f56193a;
        View view = this.f56195d;
        int i3 = this.f56194c;
        int i4 = this.b;
        switch (i2) {
            case 0:
                CardView cardView = (CardView) view;
                valueAnimator.getClass();
                cardView.getLayoutParams().width = (int) (((i4 - i3) * valueAnimator.getAnimatedFraction()) + i3);
                cardView.requestLayout();
                break;
            default:
                int iIntValue = ((Integer) k.f(valueAnimator)).intValue();
                int i5 = (int) ((iIntValue * i4) / (i4 + i3));
                view.setPadding(view.getPaddingLeft(), i5, view.getPaddingRight(), iIntValue - i5);
                break;
        }
    }

    public /* synthetic */ c(CardView cardView, int i2, int i3) {
        this.f56195d = cardView;
        this.b = i2;
        this.f56194c = i3;
    }
}
