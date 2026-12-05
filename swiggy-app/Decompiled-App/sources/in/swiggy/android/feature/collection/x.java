package in.swiggy.android.feature.collection;

import in.swiggy.android.discovery.models.ApiSource;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class x implements io.reactivex.functions.b, androidx.swiperefreshlayout.widget.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Object f48270a;

    @Override // androidx.swiperefreshlayout.widget.l
    public void a() {
        ((k0) this.f48270a).H7(ApiSource.PullToRefresh, null);
    }

    @Override // io.reactivex.functions.b
    public void accept(Object obj) {
        ((w) this.f48270a).invoke(obj);
    }
}
