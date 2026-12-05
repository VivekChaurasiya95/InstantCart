package in.swiggy.android.doeventdetail.usecases;

import androidx.camera.camera2.internal.f2;
import androidx.databinding.ObservableInt;
import in.swiggy.android.mvvm.services.k;
import in.swiggy.dls.componentkit.e;

/* JADX INFO: loaded from: classes6.dex */
public final class a extends in.swiggy.android.mvvm.aarch.a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f47058d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final ObservableInt f47059e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final ObservableInt f47060f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Object f47061g;

    public a(k kVar, f2 f2Var) {
        this.f47058d = 0;
        kVar.getClass();
        this.f47061g = f2Var;
        this.f47059e = new ObservableInt(-1);
        this.f47060f = new ObservableInt(kVar.n(e.dls_ck_dimen_140dp));
    }

    @Override // in.swiggy.android.mvvm.aarch.a, in.swiggy.android.mvvm.base.a
    public void init() {
        int i2 = this.f47058d;
    }

    private final void R3() {
    }

    public a(f2 f2Var) {
        this.f47058d = 1;
        this.f47061g = f2Var;
        this.f47059e = new ObservableInt(-1);
        this.f47060f = new ObservableInt(350);
    }
}
