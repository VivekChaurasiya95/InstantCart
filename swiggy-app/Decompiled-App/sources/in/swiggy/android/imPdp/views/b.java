package in.swiggy.android.imPdp.views;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class b implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f53023a;
    public final /* synthetic */ IMPdpChildLayout b;

    public /* synthetic */ b(IMPdpChildLayout iMPdpChildLayout, int i2) {
        this.f53023a = i2;
        this.b = iMPdpChildLayout;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i2;
        int i3 = this.f53023a;
        IMPdpChildLayout iMPdpChildLayout = this.b;
        switch (i3) {
            case 0:
                if (!iMPdpChildLayout.f52982i && (i2 = iMPdpChildLayout.f52978e) != 100 && i2 != 0) {
                    if (i2 <= 50) {
                        iMPdpChildLayout.t(i2, 0, null);
                    } else {
                        iMPdpChildLayout.t(i2, 100, null);
                    }
                    break;
                }
                break;
            default:
                View view = iMPdpChildLayout.b;
                RecyclerView recyclerView = view instanceof RecyclerView ? (RecyclerView) view : null;
                if (recyclerView != null) {
                    recyclerView.suppressLayout(false);
                }
                break;
        }
    }
}
