package androidx.concurrent.futures;

/* JADX INFO: loaded from: classes.dex */
public final class l extends i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ m f8883a;

    public l(m mVar) {
        this.f8883a = mVar;
    }

    @Override // androidx.concurrent.futures.i
    public final String pendingToString() {
        j jVar = (j) this.f8883a.f8884a.get();
        return jVar == null ? "Completer object has been garbage collected, future will fail soon" : androidx.activity.a.o(new StringBuilder("tag=["), jVar.f8880a, "]");
    }
}
