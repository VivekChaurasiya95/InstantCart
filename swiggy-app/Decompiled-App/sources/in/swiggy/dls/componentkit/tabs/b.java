package in.swiggy.dls.componentkit.tabs;

/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f82131a;
    public long b;

    public b(long j2) {
        this.f82131a = j2;
    }

    public final boolean a() {
        if (System.currentTimeMillis() - this.b < this.f82131a) {
            return true;
        }
        this.b = System.currentTimeMillis();
        return false;
    }
}
