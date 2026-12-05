package in.swiggy.android.discovery.pageviewmodels;

import androidx.databinding.ObservableBoolean;
import in.swiggy.android.discovery.models.ApiSource;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class y implements in.swiggy.android.apputils.interfaces.a, androidx.swiperefreshlayout.widget.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ c0 f42282a;

    @Override // androidx.swiperefreshlayout.widget.l
    public void a() {
        c0 c0Var = this.f42282a;
        in.swiggy.android.overlay.handler.b bVarU4 = c0Var.u4();
        String str = in.swiggy.android.overlay.handler.b.f61314k;
        bVarU4.a(in.swiggy.android.overlay.data.f.f61264a, false);
        ObservableBoolean observableBoolean = c0Var.F3;
        ApiSource apiSource = ApiSource.PullToRefresh;
        apiSource.getClass();
        c0Var.a5(apiSource);
        c0Var.P4();
        if (c0Var.f42199l instanceof in.swiggy.android.discovery.models.b) {
            c0Var.b3.f(true);
        } else {
            observableBoolean.f(false);
            observableBoolean.b();
        }
    }

    @Override // in.swiggy.android.apputils.interfaces.a
    public void b(int i2) {
        c0 c0Var = this.f42282a;
        if (i2 != c0Var.h3.size() - 1 || c0Var.d3 == null) {
            return;
        }
        c0Var.j3.f(i2, false);
    }
}
