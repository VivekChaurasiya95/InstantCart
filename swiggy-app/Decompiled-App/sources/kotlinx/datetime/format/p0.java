package kotlinx.datetime.format;

/* JADX INFO: loaded from: classes8.dex */
public final class p0 extends kotlinx.datetime.internal.format.s {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Padding f88333d;

    public p0(Padding padding) {
        super(r0.f88342a, Integer.valueOf(padding != Padding.ZERO ? 1 : 4), padding != Padding.SPACE ? null : 4);
        this.f88333d = padding;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof p0) {
            return this.f88333d == ((p0) obj).f88333d;
        }
        return false;
    }

    public final int hashCode() {
        return Boolean.hashCode(false) + (this.f88333d.hashCode() * 31);
    }
}
