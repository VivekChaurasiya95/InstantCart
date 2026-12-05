package in.swiggy.android.widget.stackedDiscovery.animation;

import android.animation.LayoutTransition;
import android.view.View;
import android.view.ViewTreeObserver;
import androidx.constraintlayout.widget.ConstraintLayout;
import in.swiggy.android.commonsui.view.SwiggyCommonRecyclerView;

/* JADX INFO: loaded from: classes8.dex */
public final class c implements ViewTreeObserver.OnPreDrawListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f78566a;
    public final /* synthetic */ d b;

    public c(d dVar) {
        this.b = dVar;
    }

    @Override // android.view.ViewTreeObserver.OnPreDrawListener
    public final boolean onPreDraw() {
        d dVar = this.b;
        in.swiggy.android.widget.stackedDiscovery.databinding.b bVar = dVar.f78568c;
        ConstraintLayout constraintLayout = dVar.b;
        if (!constraintLayout.isAttachedToWindow()) {
            dVar.b();
            return true;
        }
        LayoutTransition layoutTransition = constraintLayout.getLayoutTransition();
        if ((layoutTransition == null || !layoutTransition.isRunning()) && bVar.f10142e.getVisibility() == 0) {
            SwiggyCommonRecyclerView swiggyCommonRecyclerView = bVar.w;
            swiggyCommonRecyclerView.getClass();
            if (swiggyCommonRecyclerView.getVisibility() == 0 && swiggyCommonRecyclerView.getChildCount() > 0) {
                dVar.b();
                SwiggyCommonRecyclerView swiggyCommonRecyclerView2 = bVar.w;
                int childCount = swiggyCommonRecyclerView2.getChildCount();
                for (int i2 = 0; i2 < childCount; i2++) {
                    View childAt = swiggyCommonRecyclerView2.getChildAt(i2);
                    if (childAt != null) {
                        childAt.forceLayout();
                    }
                }
                swiggyCommonRecyclerView2.requestLayout();
                bVar.f10142e.requestLayout();
                constraintLayout.requestLayout();
                return true;
            }
        }
        int i3 = this.f78566a + 1;
        this.f78566a = i3;
        if (i3 >= 90) {
            dVar.b();
        }
        return true;
    }
}
