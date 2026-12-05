package kotlinx.datetime.format;

/* JADX INFO: loaded from: classes8.dex */
public final class l extends kotlinx.datetime.internal.format.v {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Padding f88317e;

    public l(Padding padding) {
        super(g.f88310a, padding == Padding.ZERO ? 2 : 1, padding == Padding.SPACE ? 2 : null);
        this.f88317e = padding;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof l) {
            return this.f88317e == ((l) obj).f88317e;
        }
        return false;
    }

    public final int hashCode() {
        return this.f88317e.hashCode();
    }
}
