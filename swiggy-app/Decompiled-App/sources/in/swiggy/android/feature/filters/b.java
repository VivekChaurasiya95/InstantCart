package in.swiggy.android.feature.filters;

import androidx.activity.q;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.i1;
import in.swiggy.android.feature.search.facets.f;
import in.swiggy.android.menupage.widgetviewmodel.r;

/* JADX INFO: loaded from: classes6.dex */
public final class b extends i1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f48775a;
    public final /* synthetic */ int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f48776c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f48777d;

    public /* synthetic */ b(Object obj, int i2, int i3, int i4) {
        this.f48775a = i4;
        this.b = i2;
        this.f48777d = obj;
        this.f48776c = i3;
    }

    @Override // androidx.recyclerview.widget.i1
    public final void c(RecyclerView recyclerView, int i2) {
        int i3 = this.f48775a;
        int i4 = this.b;
        int i5 = this.f48776c;
        Object obj = this.f48777d;
        switch (i3) {
            case 0:
                if (i2 == 0) {
                    recyclerView.p0(this);
                    recyclerView.setTag(i4, null);
                    recyclerView.post(new q((f) obj, recyclerView, i5, 12));
                }
                break;
            default:
                if (i2 == 0) {
                    recyclerView.post(new q((r) obj, recyclerView, i5, 18));
                    recyclerView.p0(this);
                    recyclerView.setTag(i4, null);
                }
                break;
        }
    }
}
