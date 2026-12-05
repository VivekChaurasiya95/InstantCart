package in.swiggy.android.imPdp.views;

import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.g1;

/* JADX INFO: loaded from: classes6.dex */
public final class k extends g1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ LinearLayoutManager f53036a;
    public final /* synthetic */ IMPdpFragment b;

    public k(LinearLayoutManager linearLayoutManager, IMPdpFragment iMPdpFragment) {
        this.f53036a = linearLayoutManager;
        this.b = iMPdpFragment;
    }

    @Override // androidx.recyclerview.widget.g1
    public final boolean a(int i2, int i3) {
        int i4;
        int iQ;
        LinearLayoutManager linearLayoutManager = this.f53036a;
        int iB1 = linearLayoutManager.b1();
        if (i2 > 0) {
            i4 = iB1 + 1;
            iQ = linearLayoutManager.Q() - 1;
            if (i4 > iQ) {
                i4 = iQ;
            }
        } else {
            i4 = iB1 - 1;
            if (i4 < 0) {
                iQ = 0;
                i4 = iQ;
            }
        }
        ((in.swiggy.android.imPdp.databinding.d) this.b.t1()).B.y0(i4);
        return true;
    }
}
