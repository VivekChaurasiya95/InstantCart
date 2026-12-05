package in.swiggy.android.dls.filterchip.inline;

import android.animation.ValueAnimator;
import android.content.res.ColorStateList;
import android.view.View;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class i implements ValueAnimator.AnimatorUpdateListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f45122a;
    public final /* synthetic */ View b;

    public /* synthetic */ i(View view, int i2) {
        this.f45122a = i2;
        this.b = view;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        int i2 = this.f45122a;
        View view = this.b;
        switch (i2) {
            case 0:
                int i3 = CompactInlineChip.f45082l;
                ((CompactInlineChip) view).f45083a.b.setImageTintList(ColorStateList.valueOf(((Integer) com.appsflyer.internal.k.f(valueAnimator)).intValue()));
                break;
            default:
                InlineChip inlineChip = (InlineChip) view;
                int i4 = InlineChip.I;
                inlineChip.C.setAlpha((int) (255.0f * ((Float) com.appsflyer.internal.k.f(valueAnimator)).floatValue()));
                inlineChip.invalidate();
                break;
        }
    }
}
