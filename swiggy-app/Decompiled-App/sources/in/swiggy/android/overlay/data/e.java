package in.swiggy.android.overlay.data;

import androidx.camera.camera2.internal.l;

/* JADX INFO: loaded from: classes6.dex */
public final class e extends h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f61263a;

    public e(int i2) {
        this.f61263a = i2;
    }

    public final int a() {
        return this.f61263a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof e) && this.f61263a == ((e) obj).f61263a;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f61263a);
    }

    public final String toString() {
        return l.j(this.f61263a, "FetchOverlay(screenIndex=", ")");
    }
}
