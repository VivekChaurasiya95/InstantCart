package in.swiggy.android.commonsui.bindingadapters;

import android.util.SparseIntArray;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public final class e extends in.swiggy.android.commonsui.view.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public LinearLayoutManager f32162a;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public HashMap f32166f;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ int f32169i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ h f32170j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ RecyclerView f32171k;
    public int b = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f32163c = -1;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f32164d = -1;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f32165e = false;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final SparseIntArray f32167g = new SparseIntArray();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public AnalyticsBindingAdapters$ScrollDirection f32168h = null;

    public e(int i2, RecyclerView recyclerView, h hVar) {
        this.f32169i = i2;
        this.f32170j = hVar;
        this.f32171k = recyclerView;
    }

    @Override // androidx.recyclerview.widget.i1
    public final void c(RecyclerView recyclerView, int i2) {
        this.b = i2;
        if (i2 == 0) {
            k();
            l();
            this.f32165e = false;
        }
        if (this.b == 1 && this.f32165e) {
            k();
            l();
            this.f32165e = false;
        }
        int i3 = this.b;
        if ((i3 == 1 || i3 == 2) && !this.f32165e) {
            j().clear();
            this.f32165e = true;
            k();
        }
    }

    @Override // androidx.recyclerview.widget.i1
    public final void d(RecyclerView recyclerView, int i2, int i3) {
        k();
    }

    @Override // in.swiggy.android.commonsui.view.a
    public final void e() {
        this.f32167g.clear();
    }

    @Override // in.swiggy.android.commonsui.view.a
    public final void f(int i2) {
        this.f32167g.put(i2, i2);
        this.f32170j.b(i2);
    }

    public final int g(int i2) {
        int iN0 = g.n0(this.f32171k);
        if (iN0 != Integer.MAX_VALUE) {
            i2 = iN0;
        }
        if (i() == null || i2 <= 0) {
            return -1;
        }
        return i().Y0() % i2;
    }

    public final int h(int i2) {
        int iN0 = g.n0(this.f32171k);
        if (iN0 != Integer.MAX_VALUE) {
            i2 = iN0;
        }
        if (i() == null || i2 <= 0) {
            return -1;
        }
        return i().c1() % i2;
    }

    public final LinearLayoutManager i() {
        if (this.f32162a == null) {
            RecyclerView recyclerView = this.f32171k;
            if (recyclerView.getLayoutManager() != null && (recyclerView.getLayoutManager() instanceof LinearLayoutManager)) {
                this.f32162a = (LinearLayoutManager) recyclerView.getLayoutManager();
            }
        }
        return this.f32162a;
    }

    public final HashMap j() {
        if (this.f32166f == null) {
            this.f32166f = new HashMap();
        }
        return this.f32166f;
    }

    public final void k() {
        int i2 = this.f32169i;
        int iG = g(i2);
        int iH = h(i2);
        int i3 = this.f32164d;
        int i4 = 0;
        SparseIntArray sparseIntArray = this.f32167g;
        if (i3 >= iH || this.f32168h != AnalyticsBindingAdapters$ScrollDirection.L2R) {
            int i5 = this.f32163c;
            if (i5 > iG && this.f32168h == AnalyticsBindingAdapters$ScrollDirection.R2L) {
                while (i4 < sparseIntArray.size()) {
                    if (sparseIntArray.keyAt(i4) <= iG) {
                        sparseIntArray.removeAt(i4);
                        i4--;
                    }
                    i4++;
                }
                j().clear();
                this.f32168h = AnalyticsBindingAdapters$ScrollDirection.L2R;
            } else if (this.f32168h == null) {
                this.f32168h = i5 <= iG ? AnalyticsBindingAdapters$ScrollDirection.R2L : AnalyticsBindingAdapters$ScrollDirection.L2R;
            }
        } else {
            while (i4 < sparseIntArray.size()) {
                if (sparseIntArray.keyAt(i4) >= iH) {
                    sparseIntArray.removeAt(i4);
                    i4--;
                }
                i4++;
            }
            j().clear();
            this.f32168h = AnalyticsBindingAdapters$ScrollDirection.R2L;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (this.f32165e && iG >= 0) {
            int i6 = this.f32163c;
            if (i6 > iG) {
                i6 = iG;
            }
            int i7 = this.f32164d;
            if (i7 < iH) {
                i7 = iH;
            }
            while (i6 <= i7) {
                if (i6 >= 0) {
                    if (j().get(Integer.valueOf(i6)) == null) {
                        w wVar = new w();
                        wVar.f32217a = jCurrentTimeMillis;
                        j().put(Integer.valueOf(i6), wVar);
                    } else {
                        w wVar2 = (w) j().get(Integer.valueOf(i6));
                        if (wVar2 != null) {
                            wVar2.b = jCurrentTimeMillis;
                        }
                    }
                }
                i6++;
            }
        }
        this.f32163c = iG;
        this.f32164d = iH;
    }

    public final void l() {
        if (j() == null || j().isEmpty()) {
            return;
        }
        int i2 = this.f32169i;
        int iG = g(i2);
        int iH = h(i2);
        for (Map.Entry entry : j().entrySet()) {
            Integer num = (Integer) entry.getKey();
            w wVar = (w) entry.getValue();
            int i3 = this.b;
            SparseIntArray sparseIntArray = this.f32167g;
            if (i3 == 0 && num.intValue() >= iG && num.intValue() <= iH && sparseIntArray.indexOfKey(num.intValue()) < 0) {
                f(num.intValue());
            } else if (wVar != null && wVar.a() >= 500 && sparseIntArray.indexOfKey(num.intValue()) < 0) {
                f(num.intValue());
            }
        }
        j().clear();
    }
}
