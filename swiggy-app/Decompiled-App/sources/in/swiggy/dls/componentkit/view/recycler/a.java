package in.swiggy.dls.componentkit.view.recycler;

import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.d1;
import androidx.recyclerview.widget.i1;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes8.dex */
public final class a extends i1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ AutoScrollRecyclerView f82310a;
    public final /* synthetic */ int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Function2 f82311c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Function1 f82312d;

    public a(AutoScrollRecyclerView autoScrollRecyclerView, int i2, Function2 function2, Function1 function1) {
        this.f82310a = autoScrollRecyclerView;
        this.b = i2;
        this.f82311c = function2;
        this.f82312d = function1;
    }

    @Override // androidx.recyclerview.widget.i1
    public final void c(RecyclerView recyclerView, int i2) {
        if (i2 == 0) {
            AutoScrollRecyclerView autoScrollRecyclerView = this.f82310a;
            d1 layoutManager = autoScrollRecyclerView.getLayoutManager();
            LinearLayoutManager linearLayoutManager = layoutManager instanceof LinearLayoutManager ? (LinearLayoutManager) layoutManager : null;
            int iB1 = linearLayoutManager != null ? linearLayoutManager.b1() : 0;
            int i3 = (iB1 % this.b) + 1;
            int i4 = autoScrollRecyclerView.u2;
            if (iB1 != i4) {
                Function2 function2 = this.f82311c;
                if (iB1 > i4) {
                    function2.invoke(AutoScrollRecyclerView.SwipeDirection.SWIPE_RIGHT, Integer.valueOf(i3));
                } else {
                    function2.invoke(AutoScrollRecyclerView.SwipeDirection.SWIPE_LEFT, Integer.valueOf(i3));
                }
                this.f82312d.invoke(Integer.valueOf(i3));
                autoScrollRecyclerView.u2 = iB1;
            }
        }
    }
}
