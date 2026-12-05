package kotlinx.datetime.format;

/* JADX INFO: loaded from: classes8.dex */
public final class n extends kotlinx.datetime.internal.format.v {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Padding f88326e;

    public n(Padding padding) {
        super(i0.f88312a, padding == Padding.ZERO ? 2 : 1, padding == Padding.SPACE ? 2 : null);
        this.f88326e = padding;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof n) {
            return this.f88326e == ((n) obj).f88326e;
        }
        return false;
    }

    public final int hashCode() {
        return this.f88326e.hashCode();
    }
}
