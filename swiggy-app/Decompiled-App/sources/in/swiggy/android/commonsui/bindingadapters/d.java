package in.swiggy.android.commonsui.bindingadapters;

import android.util.SparseIntArray;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public final class d extends in.swiggy.android.commonsui.view.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public LinearLayoutManager f32149a;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public HashMap f32153f;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ h f32156i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ RecyclerView f32157j;
    public int b = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f32150c = -1;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f32151d = -1;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f32152e = false;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final SparseIntArray f32154g = new SparseIntArray();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public AnalyticsBindingAdapters$ScrollDirection f32155h = null;

    public d(RecyclerView recyclerView, h hVar) {
        this.f32156i = hVar;
        this.f32157j = recyclerView;
    }

    @Override // androidx.recyclerview.widget.i1
    public final void c(RecyclerView recyclerView, int i2) {
        this.b = i2;
        if (i2 == 0) {
            i();
            j();
            this.f32152e = false;
        }
        if (this.b == 1 && this.f32152e) {
            i();
            j();
            this.f32152e = false;
        }
        int i3 = this.b;
        if ((i3 == 1 || i3 == 2) && !this.f32152e) {
            h().clear();
            this.f32152e = true;
            i();
        }
    }

    @Override // androidx.recyclerview.widget.i1
    public final void d(RecyclerView recyclerView, int i2, int i3) {
        i();
    }

    @Override // in.swiggy.android.commonsui.view.a
    public final void e() {
        this.f32154g.clear();
    }

    @Override // in.swiggy.android.commonsui.view.a
    public final void f(int i2) {
        h hVar = this.f32156i;
        if (hVar != null) {
            this.f32154g.put(i2, i2);
            hVar.b(i2);
        }
    }

    public final LinearLayoutManager g() {
        if (this.f32149a == null) {
            RecyclerView recyclerView = this.f32157j;
            if (recyclerView.getLayoutManager() != null && (recyclerView.getLayoutManager() instanceof LinearLayoutManager)) {
                this.f32149a = (LinearLayoutManager) recyclerView.getLayoutManager();
            }
        }
        return this.f32149a;
    }

    public final HashMap h() {
        if (this.f32153f == null) {
            this.f32153f = new HashMap();
        }
        return this.f32153f;
    }

    public final void i() {
        int iB1 = g() != null ? g().b1() : -1;
        int iD1 = g() != null ? g().d1() : -1;
        int i2 = this.f32151d;
        int i3 = 0;
        SparseIntArray sparseIntArray = this.f32154g;
        if (i2 >= iD1 || this.f32155h != AnalyticsBindingAdapters$ScrollDirection.L2R) {
            int i4 = this.f32150c;
            if (i4 > iB1 && this.f32155h == AnalyticsBindingAdapters$ScrollDirection.R2L) {
                while (i3 < sparseIntArray.size()) {
                    if (sparseIntArray.keyAt(i3) <= iB1) {
                        sparseIntArray.removeAt(i3);
                        i3--;
                    }
                    i3++;
                }
                h().clear();
                this.f32155h = AnalyticsBindingAdapters$ScrollDirection.L2R;
            } else if (this.f32155h == null) {
                this.f32155h = i4 <= iB1 ? AnalyticsBindingAdapters$ScrollDirection.R2L : AnalyticsBindingAdapters$ScrollDirection.L2R;
            }
        } else {
            while (i3 < sparseIntArray.size()) {
                if (sparseIntArray.keyAt(i3) >= iD1) {
                    sparseIntArray.removeAt(i3);
                    i3--;
                }
                i3++;
            }
            h().clear();
            this.f32155h = AnalyticsBindingAdapters$ScrollDirection.R2L;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (this.f32152e && iB1 >= 0) {
            int i5 = this.f32150c;
            if (i5 > iB1) {
                i5 = iB1;
            }
            int i6 = this.f32151d;
            if (i6 < iD1) {
                i6 = iD1;
            }
            while (i5 <= i6) {
                if (i5 >= 0) {
                    if (h().get(Integer.valueOf(i5)) == null) {
                        c cVar = new c();
                        cVar.b = -1L;
                        cVar.f32145a = jCurrentTimeMillis;
                        h().put(Integer.valueOf(i5), cVar);
                    } else {
                        ((c) h().get(Integer.valueOf(i5))).b = jCurrentTimeMillis;
                    }
                }
                i5++;
            }
        }
        this.f32150c = iB1;
        this.f32151d = iD1;
    }

    public final void j() {
        if (h() == null || h().isEmpty()) {
            return;
        }
        int iB1 = g() != null ? g().b1() : -1;
        int iD1 = g() != null ? g().d1() : -1;
        for (Map.Entry entry : h().entrySet()) {
            Integer num = (Integer) entry.getKey();
            c cVar = (c) entry.getValue();
            int i2 = this.b;
            SparseIntArray sparseIntArray = this.f32154g;
            if (i2 == 0 && num.intValue() >= iB1 && num.intValue() <= iD1 && sparseIntArray.indexOfKey(num.intValue()) < 0) {
                f(num.intValue());
            } else if (cVar != null && cVar.a() >= 500 && sparseIntArray.indexOfKey(num.intValue()) < 0) {
                f(num.intValue());
            }
        }
        h().clear();
    }
}
