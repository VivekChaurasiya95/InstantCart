package androidx.camera.core.internal;

/* JADX INFO: loaded from: classes3.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f1647a;
    public final androidx.camera.core.impl.d b;

    public a(String str, androidx.camera.core.impl.d dVar) {
        if (str == null) {
            com.google.gson.internal.c.s("Null cameraIdString");
            throw null;
        }
        this.f1647a = str;
        if (dVar != null) {
            this.b = dVar;
        } else {
            com.google.gson.internal.c.s("Null cameraConfigId");
            throw null;
        }
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return this.f1647a.equals(aVar.f1647a) && this.b.equals(aVar.b);
    }

    public final int hashCode() {
        return this.b.hashCode() ^ ((this.f1647a.hashCode() ^ 1000003) * 1000003);
    }

    public final String toString() {
        return "CameraId{cameraIdString=" + this.f1647a + ", cameraConfigId=" + this.b + "}";
    }
}
