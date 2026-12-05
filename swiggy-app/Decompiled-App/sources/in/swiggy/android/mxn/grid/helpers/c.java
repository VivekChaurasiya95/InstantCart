package in.swiggy.android.mxn.grid.helpers;

import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class c implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f59402a;
    public final /* synthetic */ f b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ RecyclerView f59403c;

    public /* synthetic */ c(f fVar, RecyclerView recyclerView, int i2) {
        this.f59402a = i2;
        this.b = fVar;
        this.f59403c = recyclerView;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i2 = this.f59402a;
        RecyclerView recyclerView = this.f59403c;
        f fVar = this.b;
        switch (i2) {
            case 0:
                if (fVar.f59413i) {
                    fVar.k(recyclerView, true);
                }
                break;
            default:
                fVar.h(recyclerView);
                break;
        }
    }
}
