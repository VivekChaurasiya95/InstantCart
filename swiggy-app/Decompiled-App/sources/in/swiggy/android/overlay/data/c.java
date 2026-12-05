package in.swiggy.android.overlay.data;

/* JADX INFO: loaded from: classes6.dex */
public final class c extends h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final b f61261a;

    public c(b bVar) {
        this.f61261a = bVar;
    }

    public final b a() {
        return this.f61261a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof c) && this.f61261a.equals(((c) obj).f61261a);
    }

    public final int hashCode() {
        return this.f61261a.hashCode();
    }

    public final String toString() {
        return "AddOverlay(overlayInfo=" + this.f61261a + ")";
    }
}
