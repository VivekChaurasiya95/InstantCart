package kotlinx.datetime.format;

/* JADX INFO: loaded from: classes8.dex */
public final class d0 extends kotlinx.datetime.internal.format.v {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Padding f88306e;

    public d0(Padding padding) {
        super(r0.b, padding == Padding.ZERO ? 2 : 1, padding == Padding.SPACE ? 2 : null);
        this.f88306e = padding;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof d0) {
            return this.f88306e == ((d0) obj).f88306e;
        }
        return false;
    }

    public final int hashCode() {
        return this.f88306e.hashCode();
    }
}
