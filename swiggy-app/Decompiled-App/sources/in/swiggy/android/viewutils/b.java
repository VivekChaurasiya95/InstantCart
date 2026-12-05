package in.swiggy.android.viewutils;

import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableFloat;

/* JADX INFO: loaded from: classes7.dex */
public final class b extends k {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final ObservableBoolean f68520e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final ObservableBoolean f68521f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final ObservableFloat f68522g;

    public b(ObservableBoolean observableBoolean, ObservableBoolean observableBoolean2) {
        super(101, 101, 101, 101);
        this.f68520e = observableBoolean;
        this.f68521f = observableBoolean2;
        this.f68522g = new ObservableFloat(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
    }

    @Override // in.swiggy.android.viewutils.k
    public final void a(int i2) {
        if (this.f68521f.b) {
            ObservableBoolean observableBoolean = this.f68520e;
            if (i2 > 0) {
                observableBoolean.f(true);
            } else {
                observableBoolean.f(false);
            }
        }
    }

    @Override // in.swiggy.android.viewutils.k
    public final void b(int i2) {
    }

    @Override // in.swiggy.android.viewutils.k
    public final void c(int i2) {
    }

    @Override // in.swiggy.android.viewutils.k
    public final void d(int i2) {
    }

    @Override // in.swiggy.android.viewutils.k
    public final void e(int i2) {
    }

    @Override // in.swiggy.android.viewutils.k
    public final void f(int i2) {
        ObservableFloat observableFloat = this.f68522g;
        observableFloat.f(i2 + observableFloat.b);
    }
}
