package in.swiggy.android.commonsui.bindingadapters;

import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import in.swiggy.android.imPdp.views.IMPdpChildLayout;

/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class a implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f32138a;
    public final /* synthetic */ RecyclerView b;

    public /* synthetic */ a(RecyclerView recyclerView, int i2) {
        this.f32138a = i2;
        this.b = recyclerView;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i2 = this.f32138a;
        RecyclerView recyclerView = this.b;
        switch (i2) {
            case 0:
                g.q0(recyclerView, true);
                break;
            case 1:
                in.swiggy.android.commonsui.view.a aVar = (in.swiggy.android.commonsui.view.a) recyclerView.getTag(-211);
                if (aVar != null) {
                    aVar.e();
                    LinearLayoutManager linearLayoutManager = (LinearLayoutManager) recyclerView.getLayoutManager();
                    if (linearLayoutManager != null) {
                        int iD1 = linearLayoutManager.d1();
                        for (int iB1 = linearLayoutManager.b1(); iB1 <= iD1; iB1++) {
                            aVar.f(iB1);
                        }
                    }
                }
                break;
            case 2:
                IMPdpChildLayout iMPdpChildLayoutC = in.swiggy.android.imPdp.i.c(recyclerView);
                if (iMPdpChildLayoutC != null && IMPdpChildLayout.s(recyclerView)) {
                    iMPdpChildLayoutC.v(IMPdpChildLayout.u(recyclerView));
                    break;
                }
                break;
            case 3:
                androidx.core.view.z.a(recyclerView, new androidx.camera.core.impl.utils.futures.j(29, recyclerView, recyclerView));
                break;
            case 4:
                in.swiggy.android.mxn.bindingadapters.d.d(recyclerView);
                break;
            default:
                in.swiggy.android.widget.rxcards.viewmodels.rig.h.F(recyclerView, Boolean.TRUE, 2, 16L);
                break;
        }
    }
}
