package kotlinx.datetime.format;

/* JADX INFO: loaded from: classes8.dex */
public final class o0 extends kotlinx.datetime.internal.format.v {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Padding f88331e;

    public o0(Padding padding) {
        super(f0.f88308a, padding == Padding.ZERO ? 2 : 1, padding == Padding.SPACE ? 2 : null);
        this.f88331e = padding;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof o0) {
            return this.f88331e == ((o0) obj).f88331e;
        }
        return false;
    }

    public final int hashCode() {
        return this.f88331e.hashCode();
    }
}
