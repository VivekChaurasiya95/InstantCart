package coil3.disk;

/* JADX INFO: loaded from: classes3.dex */
public final class c implements AutoCloseable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final b f13573a;
    public boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ e f13574c;

    public c(e eVar, b bVar) {
        this.f13574c = eVar;
        this.f13573a = bVar;
    }

    @Override // java.lang.AutoCloseable
    public final void close() {
        if (this.b) {
            return;
        }
        this.b = true;
        e eVar = this.f13574c;
        synchronized (eVar.f13581h) {
            b bVar = this.f13573a;
            int i2 = bVar.f13571h - 1;
            bVar.f13571h = i2;
            if (i2 == 0 && bVar.f13569f) {
                eVar.v(bVar);
            }
        }
    }
}
