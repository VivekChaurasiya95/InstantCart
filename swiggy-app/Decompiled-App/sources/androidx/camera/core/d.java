package androidx.camera.core;

/* JADX INFO: loaded from: classes3.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final CameraState$Type f1316a;
    public final e b;

    public d(CameraState$Type cameraState$Type, e eVar) {
        if (cameraState$Type == null) {
            com.google.gson.internal.c.s("Null type");
            throw null;
        }
        this.f1316a = cameraState$Type;
        this.b = eVar;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof d) {
            d dVar = (d) obj;
            if (this.f1316a.equals(dVar.f1316a)) {
                e eVar = dVar.b;
                e eVar2 = this.b;
                if (eVar2 != null ? eVar2.equals(eVar) : eVar == null) {
                    return true;
                }
            }
        }
        return false;
    }

    public final int hashCode() {
        int iHashCode = (this.f1316a.hashCode() ^ 1000003) * 1000003;
        e eVar = this.b;
        return (eVar == null ? 0 : eVar.hashCode()) ^ iHashCode;
    }

    public final String toString() {
        return "CameraState{type=" + this.f1316a + ", error=" + this.b + "}";
    }
}
