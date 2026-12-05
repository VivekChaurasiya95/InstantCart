package androidx.camera.lifecycle;

import androidx.lifecycle.LifecycleOwner;

/* JADX INFO: loaded from: classes3.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final LifecycleOwner f1958a;
    public final androidx.camera.core.internal.a b;

    public a(LifecycleOwner lifecycleOwner, androidx.camera.core.internal.a aVar) {
        if (lifecycleOwner == null) {
            com.google.gson.internal.c.s("Null lifecycleOwner");
            throw null;
        }
        this.f1958a = lifecycleOwner;
        if (aVar != null) {
            this.b = aVar;
        } else {
            com.google.gson.internal.c.s("Null cameraId");
            throw null;
        }
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof a) {
            a aVar = (a) obj;
            if (this.f1958a.equals(aVar.f1958a) && this.b.equals(aVar.b)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.b.hashCode() ^ ((this.f1958a.hashCode() ^ 1000003) * 1000003);
    }

    public final String toString() {
        return "Key{lifecycleOwner=" + this.f1958a + ", cameraId=" + this.b + "}";
    }
}
