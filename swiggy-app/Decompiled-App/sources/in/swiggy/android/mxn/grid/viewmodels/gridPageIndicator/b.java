package in.swiggy.android.mxn.grid.viewmodels.gridPageIndicator;

import android.view.View;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.d1;
import androidx.recyclerview.widget.e1;
import androidx.recyclerview.widget.g1;
import androidx.recyclerview.widget.i1;
import in.swiggy.android.commonsui.utils.h;
import in.swiggy.dls.componentkit.view.pageIndicator.PageNumberIndicator;
import kotlin.jvm.internal.Ref$IntRef;

/* JADX INFO: loaded from: classes6.dex */
public final class b extends i1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f59593a;
    public final /* synthetic */ Ref$IntRef b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ c f59594c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ PageNumberIndicator f59595d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f59596e;

    public b(int i2, Ref$IntRef ref$IntRef, c cVar, PageNumberIndicator pageNumberIndicator, int i3) {
        this.f59593a = i2;
        this.b = ref$IntRef;
        this.f59594c = cVar;
        this.f59595d = pageNumberIndicator;
        this.f59596e = i3;
    }

    @Override // androidx.recyclerview.widget.i1
    public final void c(RecyclerView recyclerView, int i2) {
        int iS;
        if (i2 == 0) {
            d1 layoutManager = recyclerView.getLayoutManager();
            layoutManager.getClass();
            GridLayoutManager gridLayoutManager = (GridLayoutManager) layoutManager;
            g1 onFlingListener = recyclerView.getOnFlingListener();
            h hVar = onFlingListener instanceof h ? (h) onFlingListener : null;
            View viewG = hVar != null ? hVar.g(gridLayoutManager) : null;
            if (viewG == null || (iS = ((e1) viewG.getLayoutParams()).f11439a.s()) >= this.f59593a) {
                return;
            }
            Ref$IntRef ref$IntRef = this.b;
            int i3 = ref$IntRef.f87427a;
            c cVar = this.f59594c;
            if (iS > i3) {
                c.a(cVar, "click-scroll-right", iS);
            } else if (iS < i3) {
                c.a(cVar, "click-scroll-left", iS);
            }
            ref$IntRef.f87427a = iS;
            this.f59595d.a(iS, this.f59596e);
        }
    }
}
