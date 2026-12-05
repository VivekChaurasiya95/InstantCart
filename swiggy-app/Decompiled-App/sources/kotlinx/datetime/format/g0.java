package kotlinx.datetime.format;

/* JADX INFO: loaded from: classes8.dex */
public final class g0 extends kotlinx.datetime.internal.format.v {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Padding f88311e;

    public g0(Padding padding) {
        super(i0.f88313c, padding == Padding.ZERO ? 2 : 1, padding == Padding.SPACE ? 2 : null);
        this.f88311e = padding;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof g0) {
            return this.f88311e == ((g0) obj).f88311e;
        }
        return false;
    }

    public final int hashCode() {
        return this.f88311e.hashCode();
    }
}
