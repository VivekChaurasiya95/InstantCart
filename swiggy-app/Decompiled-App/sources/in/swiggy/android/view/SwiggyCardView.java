package in.swiggy.android.view;

import android.content.Context;
import android.util.AttributeSet;
import androidx.cardview.widget.CardView;

/* JADX INFO: loaded from: classes7.dex */
public final class SwiggyCardView extends CardView {
    public SwiggyCardView(Context context) {
        super(context);
        isInEditMode();
    }

    public SwiggyCardView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        isInEditMode();
    }

    public SwiggyCardView(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        isInEditMode();
    }
}
