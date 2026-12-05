package in.swiggy.android.imPdp;

import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class f implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f52745a = 0;
    public final /* synthetic */ RecyclerView b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f52746c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ LinearLayoutManager f52747d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f52748e;

    public /* synthetic */ f(LinearLayoutManager linearLayoutManager, int i2, int i3, RecyclerView recyclerView) {
        this.f52747d = linearLayoutManager;
        this.f52746c = i2;
        this.f52748e = i3;
        this.b = recyclerView;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i2 = this.f52745a;
        int i3 = this.f52748e;
        LinearLayoutManager linearLayoutManager = this.f52747d;
        int i4 = this.f52746c;
        RecyclerView recyclerView = this.b;
        switch (i2) {
            case 0:
                linearLayoutManager.t1(i4, i3);
                recyclerView.post(new in.swiggy.android.commonsui.bindingadapters.a(recyclerView, 2));
                break;
            default:
                in.swiggy.android.feature.collection.j jVar = new in.swiggy.android.feature.collection.j(recyclerView.getContext(), i3, 2);
                jVar.f11538a = i4;
                try {
                    linearLayoutManager.O0(jVar);
                } catch (Exception unused) {
                    return;
                }
                break;
        }
    }

    public /* synthetic */ f(RecyclerView recyclerView, int i2, LinearLayoutManager linearLayoutManager, int i3) {
        this.b = recyclerView;
        this.f52746c = i2;
        this.f52747d = linearLayoutManager;
        this.f52748e = i3;
    }
}
