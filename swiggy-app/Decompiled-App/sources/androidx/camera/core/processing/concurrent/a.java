package androidx.camera.core.processing.concurrent;

/* JADX INFO: loaded from: classes3.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final androidx.camera.core.processing.util.b f1748a;
    public final androidx.camera.core.processing.util.b b;

    public a(androidx.camera.core.processing.util.b bVar, androidx.camera.core.processing.util.b bVar2) {
        this.f1748a = bVar;
        this.b = bVar2;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return this.f1748a.equals(aVar.f1748a) && this.b.equals(aVar.b);
    }

    public final int hashCode() {
        return this.b.hashCode() ^ ((this.f1748a.hashCode() ^ 1000003) * 1000003);
    }

    public final String toString() {
        return "DualOutConfig{primaryOutConfig=" + this.f1748a + ", secondaryOutConfig=" + this.b + "}";
    }
}
