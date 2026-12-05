package in.swiggy.android.dish.views;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import in.swiggy.dls.componentkit.ratingbar.SwiggyRatingBar;

/* JADX INFO: loaded from: classes6.dex */
public final class CustomDishRatingBar extends SwiggyRatingBar {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CustomDishRatingBar(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        context.getClass();
        attributeSet.getClass();
    }

    @Override // in.swiggy.dls.componentkit.ratingbar.d, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        return true;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CustomDishRatingBar(Context context) {
        super(context);
        context.getClass();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CustomDishRatingBar(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        context.getClass();
        attributeSet.getClass();
    }
}
