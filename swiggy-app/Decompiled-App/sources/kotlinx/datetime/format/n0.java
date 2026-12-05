package kotlinx.datetime.format;

/* JADX INFO: loaded from: classes8.dex */
public final class n0 extends kotlinx.datetime.internal.format.v {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Padding f88327e;

    public n0(Padding padding) {
        super(f0.f88309c, padding == Padding.ZERO ? 2 : 1, padding == Padding.SPACE ? 2 : null);
        this.f88327e = padding;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof n0) {
            return this.f88327e == ((n0) obj).f88327e;
        }
        return false;
    }

    public final int hashCode() {
        return this.f88327e.hashCode();
    }
}
