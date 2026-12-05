package in.swiggy.android.mxn.bindingadapters;

import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.d1;
import in.swiggy.android.mxn.grid.nativemxn.GridScrollBarView;

/* JADX INFO: loaded from: classes6.dex */
public final class t extends in.swiggy.android.commonsui.recyclerview.scrolllisteners.a {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f58355c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ in.swiggy.android.mxn.grid.basevm.d f58356d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ float f58357e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ GridScrollBarView f58358f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t(int i2, in.swiggy.android.mxn.grid.basevm.d dVar, float f2, GridScrollBarView gridScrollBarView, int i3) {
        super(i2, i3);
        this.f58355c = i2;
        this.f58356d = dVar;
        this.f58357e = f2;
        this.f58358f = gridScrollBarView;
    }

    @Override // in.swiggy.android.commonsui.recyclerview.scrolllisteners.a, androidx.recyclerview.widget.i1
    public final void d(RecyclerView recyclerView, int i2, int i3) {
        try {
            boolean z = this.f58356d.F2;
            GridScrollBarView gridScrollBarView = this.f58358f;
            if (z) {
                d1 layoutManager = recyclerView.getLayoutManager();
                layoutManager.getClass();
                float fB1 = (((LinearLayoutManager) layoutManager).b1() % this.f58355c) * this.f58357e;
                super.d(recyclerView, i2, i3);
                gridScrollBarView.b(fB1);
                return;
            }
            float fComputeHorizontalScrollExtent = recyclerView.computeHorizontalScrollExtent();
            float fComputeHorizontalScrollOffset = recyclerView.computeHorizontalScrollOffset();
            float fComputeHorizontalScrollRange = recyclerView.computeHorizontalScrollRange();
            float f2 = (fComputeHorizontalScrollOffset / fComputeHorizontalScrollRange) * 100.0f;
            float f3 = (fComputeHorizontalScrollExtent / fComputeHorizontalScrollRange) * 100.0f;
            if (f3 > in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                gridScrollBarView.f59425c = f3;
            }
            gridScrollBarView.a();
            gridScrollBarView.b(f2);
        } catch (Exception e2) {
            in.swiggy.android.commons.utils.w.l("NativeMxNBindingAdapter", e2);
        }
    }
}
