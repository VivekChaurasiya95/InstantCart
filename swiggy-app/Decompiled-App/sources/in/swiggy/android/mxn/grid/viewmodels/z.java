package in.swiggy.android.mxn.grid.viewmodels;

import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.d1;
import in.swiggy.dls.common_component_kit.view.dotIndicator.DotIndicator;

/* JADX INFO: loaded from: classes6.dex */
public final class z extends in.swiggy.android.commonsui.recyclerview.scrolllisteners.a {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f59744c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f59745d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ DotIndicator f59746e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z(int i2, int i3, boolean z, DotIndicator dotIndicator) {
        super(i2, i3);
        this.f59744c = i2;
        this.f59745d = z;
        this.f59746e = dotIndicator;
    }

    @Override // androidx.recyclerview.widget.i1
    public final void c(RecyclerView recyclerView, int i2) {
        if (i2 == 0) {
            d1 layoutManager = recyclerView.getLayoutManager();
            layoutManager.getClass();
            LinearLayoutManager linearLayoutManager = (LinearLayoutManager) layoutManager;
            int iB1 = linearLayoutManager.b1();
            int iY0 = linearLayoutManager.Y0();
            if (this.f59745d) {
                iY0 = iB1 % this.f59744c;
            }
            in.swiggy.android.commons.utils.interpolator.a aVar = DotIndicator.f79850j;
            this.f59746e.f(iY0, false);
        }
    }

    @Override // in.swiggy.android.commonsui.recyclerview.scrolllisteners.a, androidx.recyclerview.widget.i1
    public final void d(RecyclerView recyclerView, int i2, int i3) {
        if (this.f59745d) {
            super.d(recyclerView, i2, i3);
        }
    }
}
