package in.swiggy.android.orderdetails.viewmodel;

import androidx.databinding.ObservableInt;

/* JADX INFO: loaded from: classes6.dex */
public final class f implements in.swiggy.android.mvvm.base.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ObservableInt f61218a = new ObservableInt(0);
    public final ObservableInt b = new ObservableInt(-2);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f61219c = in.swiggy.android.commonsui.ui.f.transparent;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final in.swiggy.android.mvvm.services.k f61220d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f61221e;

    public f(int i2, in.swiggy.android.mvvm.services.k kVar) {
        this.f61220d = kVar;
        this.f61221e = i2;
    }

    @Override // in.swiggy.android.mvvm.base.a
    public final void init() {
        int i2 = this.f61221e;
        in.swiggy.android.mvvm.services.k kVar = this.f61220d;
        this.b.f(kVar.n(i2));
        this.f61218a.f(kVar.a(this.f61219c));
    }
}
