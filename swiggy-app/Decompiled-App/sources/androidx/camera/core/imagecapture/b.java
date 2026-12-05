package androidx.camera.core.imagecapture;

/* JADX INFO: loaded from: classes3.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final androidx.camera.core.processing.b f1346a;
    public final int b;

    public b(androidx.camera.core.processing.b bVar, int i2) {
        if (bVar == null) {
            com.google.gson.internal.c.s("Null packet");
            throw null;
        }
        this.f1346a = bVar;
        this.b = i2;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof b) {
            b bVar = (b) obj;
            if (this.f1346a.equals(bVar.f1346a) && this.b == bVar.b) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.b ^ ((this.f1346a.hashCode() ^ 1000003) * 1000003);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("In{packet=");
        sb.append(this.f1346a);
        sb.append(", jpegQuality=");
        return androidx.camera.camera2.internal.l.r(sb, this.b, "}");
    }
}
