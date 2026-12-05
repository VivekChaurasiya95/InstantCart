package in.swiggy.android.imPdp.views;

import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.d1;
import androidx.recyclerview.widget.i1;
import androidx.recyclerview.widget.p0;
import kotlinx.coroutines.n;

/* JADX INFO: loaded from: classes6.dex */
public final class m extends i1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ IMPdpFragment f53041a;
    public final /* synthetic */ LinearLayoutManager b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ p0 f53042c;

    public m(IMPdpFragment iMPdpFragment, LinearLayoutManager linearLayoutManager, p0 p0Var) {
        this.f53041a = iMPdpFragment;
        this.b = linearLayoutManager;
        this.f53042c = p0Var;
    }

    @Override // androidx.recyclerview.widget.i1
    public final void c(RecyclerView recyclerView, int i2) {
        IMPdpFragment iMPdpFragment = this.f53041a;
        d1 layoutManager = ((in.swiggy.android.imPdp.databinding.d) iMPdpFragment.t1()).F.getLayoutManager();
        LinearLayoutManager linearLayoutManager = layoutManager instanceof LinearLayoutManager ? (LinearLayoutManager) layoutManager : null;
        int iB1 = linearLayoutManager != null ? linearLayoutManager.b1() : -1;
        boolean z = iB1 >= 0 && iB1 != ((in.swiggy.android.imPdp.viewmodels.h) iMPdpFragment.u1()).f52872j;
        if (i2 == 0 && iMPdpFragment.Y1 && z) {
            ((in.swiggy.android.imPdp.viewmodels.h) iMPdpFragment.u1()).m4(iB1, false);
            LifecycleOwner viewLifecycleOwner = iMPdpFragment.getViewLifecycleOwner();
            viewLifecycleOwner.getClass();
            n.w(LifecycleOwnerKt.getLifecycleScope(viewLifecycleOwner), null, null, new IMPdpFragment$syncParentScreenPosition$1(iMPdpFragment, null), 3);
            if (iMPdpFragment.Z1) {
                int i3 = iB1 + 1;
                LinearLayoutManager linearLayoutManager2 = this.b;
                int iQ = linearLayoutManager2.Q() - 1;
                if (i3 > iQ) {
                    i3 = iQ;
                }
                int iB2 = linearLayoutManager2.b1();
                if (i3 < 1) {
                    i3 = 1;
                }
                iMPdpFragment.J1(iB2, i3, linearLayoutManager2, this.f53042c);
            }
        }
        if (i2 == 1) {
            iMPdpFragment.Z1 = true;
            iMPdpFragment.a2 = false;
        }
    }
}
