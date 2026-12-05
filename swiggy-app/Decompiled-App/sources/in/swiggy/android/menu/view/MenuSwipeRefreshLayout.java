package in.swiggy.android.menu.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.ViewConfiguration;
import androidx.swiperefreshlayout.widget.m;
import in.swiggy.android.menu.b;
import in.swiggy.android.menukit.interfaces.a;
import in.swiggy.android.menupage.databinding.h0;
import in.swiggy.android.menupage.fragment.MenuFragmentV4;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public final class MenuSwipeRefreshLayout extends m {
    public final int K;
    public float L;
    public a M;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MenuSwipeRefreshLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        context.getClass();
        this.K = ViewConfiguration.get(context).getScaledTouchSlop();
        setColorSchemeColors(context.getColor(b.menu_swipe_progress_color));
    }

    @Override // androidx.swiperefreshlayout.widget.m
    public final boolean a() {
        a aVar = this.M;
        return aVar != null ? ((h0) ((MenuFragmentV4) aVar).t1()).K.canScrollVertically(-1) : super.a();
    }

    @Override // androidx.swiperefreshlayout.widget.m, android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        motionEvent.getClass();
        int action = motionEvent.getAction();
        if (action == 0) {
            this.L = motionEvent.getX();
        } else if (action == 2 && Math.abs(motionEvent.getX() - this.L) > this.K) {
            return false;
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    public final void setChildScrollUpCallback(@NotNull a aVar) {
        aVar.getClass();
        this.M = aVar;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public MenuSwipeRefreshLayout(Context context) {
        this(context, null, 2, 0 == true ? 1 : 0);
        context.getClass();
    }

    public /* synthetic */ MenuSwipeRefreshLayout(Context context, AttributeSet attributeSet, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet);
    }
}
