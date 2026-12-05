package in.swiggy.android.discovery.pager;

import androidx.camera.camera2.internal.l;

/* JADX INFO: loaded from: classes6.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f42025a;

    public a(int i2) {
        this.f42025a = i2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof a) && this.f42025a == ((a) obj).f42025a;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f42025a);
    }

    public final String toString() {
        return l.j(this.f42025a, "OnTabChanged(index=", ")");
    }
}
