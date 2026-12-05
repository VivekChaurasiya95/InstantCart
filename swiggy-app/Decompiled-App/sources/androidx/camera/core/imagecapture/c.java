package androidx.camera.core.imagecapture;

/* JADX INFO: loaded from: classes3.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final androidx.camera.core.processing.e f1347a;
    public final androidx.camera.core.processing.e b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f1348c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f1349d;

    public c(androidx.camera.core.processing.e eVar, androidx.camera.core.processing.e eVar2, int i2, int i3) {
        this.f1347a = eVar;
        this.b = eVar2;
        this.f1348c = i2;
        this.f1349d = i3;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof c) {
            c cVar = (c) obj;
            if (this.f1347a == cVar.f1347a && this.b == cVar.b && this.f1348c == cVar.f1348c && this.f1349d == cVar.f1349d) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.f1349d ^ ((((((this.f1347a.hashCode() ^ 1000003) * 1000003) ^ this.b.hashCode()) * 1000003) ^ this.f1348c) * 1000003);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("In{edge=");
        sb.append(this.f1347a);
        sb.append(", postviewEdge=");
        sb.append(this.b);
        sb.append(", inputFormat=");
        sb.append(this.f1348c);
        sb.append(", outputFormat=");
        return androidx.camera.camera2.internal.l.r(sb, this.f1349d, "}");
    }
}
