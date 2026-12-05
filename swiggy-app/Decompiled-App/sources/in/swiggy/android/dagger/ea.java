package in.swiggy.android.dagger;

/* JADX INFO: loaded from: classes4.dex */
public final class ea implements AutoCloseable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.commonapp.search.compose.result.i f39568a;

    public ea(in.swiggy.android.commonapp.search.compose.result.i iVar) {
        this.f39568a = iVar;
    }

    @Override // java.lang.AutoCloseable
    public final void close() {
        this.f39568a.close();
    }
}
