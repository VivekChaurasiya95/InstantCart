package in.swiggy.android.pagination.viewmodels;

import androidx.databinding.ObservableInt;

/* JADX INFO: loaded from: classes6.dex */
public final class b implements in.swiggy.android.mvvm.base.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f61620a;
    public final ObservableInt b = new ObservableInt(-1);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ObservableInt f61621c;

    public b(int i2, int i3) {
        this.f61620a = i3;
        this.f61621c = new ObservableInt(i2);
    }

    @Override // in.swiggy.android.mvvm.base.a
    public final void init() {
        int i2 = this.f61620a;
        if (i2 != -1) {
            in.swiggy.android.discovery.b.z(this.b, i2);
        }
    }
}
