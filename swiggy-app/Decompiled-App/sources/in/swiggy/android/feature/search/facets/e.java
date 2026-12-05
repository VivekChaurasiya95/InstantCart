package in.swiggy.android.feature.search.facets;

import android.view.View;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.d1;
import androidx.recyclerview.widget.i1;

/* JADX INFO: loaded from: classes6.dex */
public final class e extends i1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f50291a;
    public final /* synthetic */ f b;

    public /* synthetic */ e(f fVar, int i2) {
        this.f50291a = i2;
        this.b = fVar;
    }

    @Override // androidx.recyclerview.widget.i1
    public final void c(RecyclerView recyclerView, int i2) {
        int i3 = this.f50291a;
        f fVar = this.b;
        switch (i3) {
            case 0:
                if (i2 == 0) {
                    int iN = fVar.h1().n(in.swiggy.android.dls.h.spacing_medium);
                    fVar.U1.f(fVar.Z1);
                    fVar.V1.f(fVar.Y1 - iN);
                }
                break;
            default:
                if (i2 == 0) {
                    int iN2 = fVar.h1().n(in.swiggy.android.dls.h.spacing_medium);
                    fVar.W1.f(fVar.a2);
                    fVar.X1.f(fVar.b2 - iN2);
                }
                break;
        }
    }

    @Override // androidx.recyclerview.widget.i1
    public final void d(RecyclerView recyclerView, int i2, int i3) {
        int left;
        int i4 = this.f50291a;
        f fVar = this.b;
        switch (i4) {
            case 0:
                if (recyclerView.getLayoutManager() != null && (recyclerView.getLayoutManager() instanceof LinearLayoutManager)) {
                    d1 layoutManager = recyclerView.getLayoutManager();
                    layoutManager.getClass();
                    LinearLayoutManager linearLayoutManager = (LinearLayoutManager) layoutManager;
                    int iB1 = linearLayoutManager.b1();
                    fVar.Q = iB1;
                    View viewC = linearLayoutManager.C(iB1);
                    left = viewC != null ? viewC.getLeft() : 0;
                    fVar.Z1 = fVar.Q;
                    fVar.Y1 = left;
                    break;
                }
                break;
            default:
                if (recyclerView.getLayoutManager() != null && (recyclerView.getLayoutManager() instanceof LinearLayoutManager)) {
                    d1 layoutManager2 = recyclerView.getLayoutManager();
                    layoutManager2.getClass();
                    LinearLayoutManager linearLayoutManager2 = (LinearLayoutManager) layoutManager2;
                    int iB2 = linearLayoutManager2.b1();
                    View viewC2 = linearLayoutManager2.C(iB2);
                    left = viewC2 != null ? viewC2.getLeft() : 0;
                    fVar.a2 = iB2;
                    fVar.b2 = left;
                    break;
                }
                break;
        }
    }
}
