package in.swiggy.android.imshoppinglist.viewmodels;

import androidx.lifecycle.ViewModelKt;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.d1;
import androidx.recyclerview.widget.i1;
import kotlinx.coroutines.n;

/* JADX INFO: loaded from: classes6.dex */
public final class h extends i1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ i f53387a;

    public h(i iVar) {
        this.f53387a = iVar;
    }

    @Override // androidx.recyclerview.widget.i1
    public final void d(RecyclerView recyclerView, int i2, int i3) {
        d1 layoutManager = recyclerView.getLayoutManager();
        LinearLayoutManager linearLayoutManager = layoutManager instanceof LinearLayoutManager ? (LinearLayoutManager) layoutManager : null;
        if (linearLayoutManager != null) {
            int iH = linearLayoutManager.H();
            int iQ = linearLayoutManager.Q();
            int iB1 = linearLayoutManager.b1();
            if (iH + iB1 < iQ || iB1 < 0) {
                return;
            }
            i iVar = this.f53387a;
            if (iVar.H) {
                return;
            }
            iVar.H = true;
            n.w(ViewModelKt.getViewModelScope(iVar), null, null, new ShoppingListResultsFragmentViewModel$loadMoreItems$1(iVar, null), 3);
        }
    }
}
