package androidx.camera.core;

/* JADX INFO: loaded from: classes3.dex */
public final class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final androidx.camera.core.processing.n f1336a;

    public i(androidx.camera.core.processing.n nVar) {
        this.f1336a = nVar;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        return (obj instanceof i) && this.f1336a == ((i) obj).f1336a;
    }

    public final int hashCode() {
        return this.f1336a.hashCode() ^ (-721379959);
    }

    public final String toString() {
        return "Event{eventCode=0, surfaceOutput=" + this.f1336a + "}";
    }
}
