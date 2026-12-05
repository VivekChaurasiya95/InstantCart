package androidx.camera.view;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class b implements androidx.camera.core.impl.utils.futures.a, androidx.arch.core.util.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ c f1975a;

    @Override // androidx.camera.core.impl.utils.futures.a
    public com.google.common.util.concurrent.j apply(Object obj) {
        return ((i) this.f1975a.f1979e).g();
    }

    @Override // androidx.arch.core.util.a
    /* JADX INFO: renamed from: apply */
    public Object mo2apply(Object obj) {
        this.f1975a.i(PreviewView$StreamState.STREAMING);
        return null;
    }
}
