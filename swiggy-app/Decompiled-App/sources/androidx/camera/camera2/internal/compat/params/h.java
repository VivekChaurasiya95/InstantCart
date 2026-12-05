package androidx.camera.camera2.internal.compat.params;

import android.os.Build;

/* JADX INFO: loaded from: classes3.dex */
public final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final f f985a;

    public h(f fVar) {
        this.f985a = fVar;
    }

    public static h a(Object obj) {
        if (obj == null) {
            return null;
        }
        return Build.VERSION.SDK_INT >= 31 ? new h(new g(obj)) : new h(new f(obj));
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof h)) {
            return false;
        }
        return this.f985a.equals(((h) obj).f985a);
    }

    public final int hashCode() {
        return this.f985a.f984a.hashCode();
    }

    public final String toString() {
        return this.f985a.f984a.toString();
    }
}
