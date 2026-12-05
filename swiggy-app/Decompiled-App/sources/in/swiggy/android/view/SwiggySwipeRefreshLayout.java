package in.swiggy.android.view;

import android.content.Context;
import android.util.AttributeSet;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes.dex */
public final class SwiggySwipeRefreshLayout extends androidx.swiperefreshlayout.widget.m {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SwiggySwipeRefreshLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        context.getClass();
        setColorSchemeColors(context.getColor(in.swiggy.android.foodcommons.b.bottom_bar_selected_color));
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public SwiggySwipeRefreshLayout(Context context) {
        this(context, null, 2, 0 == true ? 1 : 0);
        context.getClass();
    }

    public /* synthetic */ SwiggySwipeRefreshLayout(Context context, AttributeSet attributeSet, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet);
    }
}
