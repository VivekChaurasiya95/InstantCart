package in.swiggy.android.menupage.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import androidx.databinding.ObservableBoolean;
import androidx.recyclerview.widget.RecyclerView;
import in.swiggy.android.commonsui.view.SwiggyCommonRecyclerView;
import in.swiggy.android.imshoppinglist.databinding.f;
import in.swiggy.android.menupage.i;
import in.swiggy.android.menupage.viewmodel.s;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public final class NestedRecyclerView extends SwiggyCommonRecyclerView {
    public View C2;
    public boolean D2;
    public a E2;
    public boolean F2;
    public boolean G2;
    public boolean H2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NestedRecyclerView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        context.getClass();
        attributeSet.getClass();
    }

    private final void setTarget(View view) {
        this.C2 = view;
        this.D2 = false;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        a aVar;
        motionEvent.getClass();
        if (motionEvent.getAction() == 1 && (aVar = this.E2) != null) {
            ((s) ((f) aVar).b).D2.f(false);
        }
        suppressLayout(this.H2);
        if (!this.F2) {
            return super.dispatchTouchEvent(motionEvent);
        }
        if (this.C2 == null) {
            return super.dispatchTouchEvent(motionEvent);
        }
        requestDisallowInterceptTouchEvent(true);
        boolean zDispatchTouchEvent = super.dispatchTouchEvent(motionEvent);
        requestDisallowInterceptTouchEvent(false);
        return ((!zDispatchTouchEvent || this.D2) && !this.G2) ? super.dispatchTouchEvent(motionEvent) : zDispatchTouchEvent;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onNestedPreScroll(View view, int i2, int i3, int[] iArr) {
        view.getClass();
        iArr.getClass();
        super.onNestedPreScroll(view, i2, i3, iArr);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onNestedScroll(View view, int i2, int i3, int i4, int i5) {
        a aVar;
        view.getClass();
        if ((view instanceof RecyclerView) && !this.G2) {
            if (!view.canScrollVertically(1) && i5 > 0) {
                a aVar2 = this.E2;
                if (aVar2 != null) {
                    s sVar = (s) ((f) aVar2).b;
                    sVar.x3 = true;
                    sVar.Y4().f56023c.f(false);
                    boolean z = sVar.D2.b;
                    ObservableBoolean observableBoolean = sVar.C2;
                    if (z) {
                        observableBoolean.f(true);
                    } else {
                        observableBoolean.f(false);
                    }
                }
            } else if (!view.canScrollVertically(-1) && i5 < 0 && (aVar = this.E2) != null) {
                s sVar2 = (s) ((f) aVar).b;
                sVar2.C2.f(false);
                sVar2.Y4().f56023c.f(true);
                sVar2.x3 = false;
            }
        }
        if (view != this.C2 || i5 == 0) {
            return;
        }
        this.D2 = true;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onNestedScrollAccepted(View view, View view2, int i2) {
        view.getClass();
        view2.getClass();
        if ((i2 & 2) != 0) {
            setTarget(view2);
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean onStartNestedScroll(View view, View view2, int i2) {
        view.getClass();
        view2.getClass();
        this.G2 = (view2 instanceof RecyclerView) && ((RecyclerView) view2).getId() == i.tab_rv;
        return (i2 & 2) != 0;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onStopNestedScroll(View view) {
        view.getClass();
        setTarget(null);
    }

    public final void setForceStopParentScroll(boolean z) {
        this.H2 = z;
    }

    public final void setNestedScrollEnable(boolean z) {
        this.F2 = z;
    }

    public final void setNestedScrollListener(@NotNull a aVar) {
        aVar.getClass();
        this.E2 = aVar;
    }
}
