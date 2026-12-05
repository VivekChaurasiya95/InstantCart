package coil3.size;

import androidx.camera.camera2.internal.l;

/* JADX INFO: loaded from: classes3.dex */
public final class a implements c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f13846a;

    public final boolean equals(Object obj) {
        if (obj instanceof a) {
            return this.f13846a == ((a) obj).f13846a;
        }
        return false;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f13846a);
    }

    public final String toString() {
        return l.j(this.f13846a, "Pixels(px=", ")");
    }
}
