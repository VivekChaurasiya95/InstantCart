package in.swiggy.android.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.ViewConfiguration;
import androidx.recyclerview.widget.RecyclerView;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes7.dex */
public final class SearchRecyclerView extends RecyclerView {
    public int p2;
    public final int q2;
    public final long r2;
    public float s2;
    public float t2;
    public long u2;
    public Function0 v2;
    public boolean w2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SearchRecyclerView(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        context.getClass();
        this.q2 = ViewConfiguration.get(context).getScaledTouchSlop();
        this.r2 = ViewConfiguration.getTapTimeout();
        setOnTouchListener(new in.swiggy.android.commonsui.view.otp.a(this, 11));
    }

    public final boolean getHideOnTouch() {
        return this.w2;
    }

    public final Function0<Unit> getOnTouch() {
        return this.v2;
    }

    public final int getPos() {
        return this.p2;
    }

    public final void setHideOnTouch(boolean z) {
        this.w2 = z;
    }

    public final void setOnTouch(Function0<Unit> function0) {
        this.v2 = function0;
    }

    public final void setPos(int i2) {
        this.p2 = i2;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SearchRecyclerView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        context.getClass();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SearchRecyclerView(Context context) {
        this(context, null, 0, 6, null);
        context.getClass();
    }

    public /* synthetic */ SearchRecyclerView(Context context, AttributeSet attributeSet, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i3 & 2) != 0 ? null : attributeSet, (i3 & 4) != 0 ? 0 : i2);
    }
}
