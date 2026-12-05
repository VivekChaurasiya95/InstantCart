package kotlinx.datetime.format;

/* JADX INFO: loaded from: classes8.dex */
public final class m0 extends kotlinx.datetime.internal.format.v {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Padding f88325e;

    public m0(Padding padding) {
        super(f0.b, padding == Padding.ZERO ? 2 : 1, padding == Padding.SPACE ? 2 : null);
        this.f88325e = padding;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof m0) {
            return this.f88325e == ((m0) obj).f88325e;
        }
        return false;
    }

    public final int hashCode() {
        return this.f88325e.hashCode();
    }
}
