package kotlinx.datetime.format;

/* JADX INFO: loaded from: classes8.dex */
public final class c0 extends kotlinx.datetime.internal.format.v {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Padding f88305e;

    public c0(Padding padding) {
        super(i0.b, padding == Padding.ZERO ? 2 : 1, padding == Padding.SPACE ? 2 : null);
        this.f88305e = padding;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof c0) {
            return this.f88305e == ((c0) obj).f88305e;
        }
        return false;
    }

    public final int hashCode() {
        return this.f88305e.hashCode();
    }
}
