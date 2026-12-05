package in.swiggy.android.widget.clustercard;

import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.d1;

/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class b implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f69268a;
    public final /* synthetic */ i b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ RecyclerView f69269c;

    public /* synthetic */ b(RecyclerView recyclerView, i iVar) {
        this.f69268a = 2;
        this.f69269c = recyclerView;
        this.b = iVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int iD1;
        int i2 = this.f69268a;
        RecyclerView recyclerView = this.f69269c;
        i iVar = this.b;
        switch (i2) {
            case 0:
                iVar.K0(recyclerView);
                break;
            case 1:
                iVar.K0(recyclerView);
                break;
            case 2:
                d1 layoutManager = recyclerView.getLayoutManager();
                LinearLayoutManager linearLayoutManager = layoutManager instanceof LinearLayoutManager ? (LinearLayoutManager) layoutManager : null;
                if (linearLayoutManager != null && (iD1 = linearLayoutManager.d1()) != -1) {
                    iVar.k1(iD1);
                }
                break;
            default:
                iVar.A1(recyclerView);
                break;
        }
    }

    public /* synthetic */ b(int i2, RecyclerView recyclerView, i iVar) {
        this.f69268a = i2;
        this.b = iVar;
        this.f69269c = recyclerView;
    }
}
