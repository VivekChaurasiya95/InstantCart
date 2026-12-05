package in.swiggy.android.feature.landing.viewmodel;

import in.swiggy.android.discovery.models.ApiSource;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class b implements androidx.swiperefreshlayout.widget.l, in.swiggy.android.apputils.interfaces.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ u f49359a;

    public /* synthetic */ b(u uVar) {
        this.f49359a = uVar;
    }

    @Override // androidx.swiperefreshlayout.widget.l
    public void a() {
        ApiSource apiSource = ApiSource.PullToRefresh;
        apiSource.getClass();
        this.f49359a.z4(apiSource, null);
    }

    @Override // in.swiggy.android.apputils.interfaces.a
    public void b(int i2) {
        u uVar = this.f49359a;
        if (i2 != uVar.Z.size() - 1 || uVar.U == null) {
            return;
        }
        uVar.c0.f(i2, false);
    }
}
