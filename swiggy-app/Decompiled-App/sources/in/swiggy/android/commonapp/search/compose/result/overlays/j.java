package in.swiggy.android.commonapp.search.compose.result.overlays;

/* JADX INFO: loaded from: classes4.dex */
public final class j implements AutoCloseable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ k f31637a;
    public final /* synthetic */ h b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ i f31638c;

    public j(k kVar, h hVar, i iVar) {
        this.f31637a = kVar;
        this.b = hVar;
        this.f31638c = iVar;
    }

    @Override // java.lang.AutoCloseable
    public final void close() {
        k kVar = this.f31637a;
        kVar.f31639a.f41770k.removeObserver(this.b);
        kVar.f31642e.f41757d.removeObserver(this.f31638c);
        if (kVar.f31650m == this) {
            kVar.f31650m = null;
            kVar.n = new in.swiggy.android.cappingsdk.periodic.module.b(15);
        }
    }
}
