package androidx.camera.core.processing;

/* JADX INFO: loaded from: classes3.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f1736a;
    public final int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final androidx.concurrent.futures.j f1737c;

    public a(int i2, int i3, androidx.concurrent.futures.j jVar) {
        this.f1736a = i2;
        this.b = i3;
        this.f1737c = jVar;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof a) {
            a aVar = (a) obj;
            return this.f1736a == aVar.f1736a && this.b == aVar.b && this.f1737c == aVar.f1737c;
        }
        return false;
    }

    public final int hashCode() {
        return this.f1737c.hashCode() ^ ((((this.f1736a ^ 1000003) * 1000003) ^ this.b) * 1000003);
    }

    public final String toString() {
        return "PendingSnapshot{jpegQuality=" + this.f1736a + ", rotationDegrees=" + this.b + ", completer=" + this.f1737c + "}";
    }
}
