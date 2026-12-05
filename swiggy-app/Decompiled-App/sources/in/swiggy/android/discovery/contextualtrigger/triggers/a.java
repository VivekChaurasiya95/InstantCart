package in.swiggy.android.discovery.contextualtrigger.triggers;

/* JADX INFO: loaded from: classes6.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.discovery.timetracker.a f41703a;
    public final in.swiggy.android.discovery.trackers.b b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final in.swiggy.android.discovery.trackers.a f41704c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final c f41705d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final f f41706e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final l f41707f;

    public a(in.swiggy.android.discovery.timetracker.a aVar, in.swiggy.android.discovery.trackers.b bVar, in.swiggy.android.discovery.trackers.a aVar2, c cVar, f fVar, l lVar) {
        aVar.getClass();
        bVar.getClass();
        aVar2.getClass();
        cVar.getClass();
        fVar.getClass();
        lVar.getClass();
        this.f41703a = aVar;
        this.b = bVar;
        this.f41704c = aVar2;
        this.f41705d = cVar;
        this.f41706e = fVar;
        this.f41707f = lVar;
    }

    public final void a() {
        in.swiggy.android.discovery.timetracker.a aVar = this.f41703a;
        aVar.b.clear();
        aVar.f42622a.clear();
        this.b.f42624a = 0;
        this.f41704c.f42623a = 0;
        c cVar = this.f41705d;
        cVar.f41714f = 0L;
        cVar.f41715g = 0L;
        f fVar = this.f41706e;
        fVar.f41738a.clear();
        fVar.b.clear();
        this.f41707f.f41755a.postValue(Boolean.FALSE);
    }
}
