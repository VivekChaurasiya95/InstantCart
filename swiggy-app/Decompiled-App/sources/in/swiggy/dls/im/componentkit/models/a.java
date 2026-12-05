package in.swiggy.dls.im.componentkit.models;

import androidx.camera.camera2.internal.l;

/* JADX INFO: loaded from: classes8.dex */
public final class a extends c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f84212a;

    public a(int i2) {
        this.f84212a = i2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof a) && this.f84212a == ((a) obj).f84212a;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f84212a);
    }

    public final String toString() {
        return l.j(this.f84212a, "CustomTextColor(color=", ")");
    }
}
