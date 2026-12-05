package androidx.camera.core;

import android.view.Surface;

/* JADX INFO: loaded from: classes3.dex */
public final class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f1689a;
    public final Surface b;

    public j(int i2, Surface surface) {
        this.f1689a = i2;
        if (surface != null) {
            this.b = surface;
        } else {
            com.google.gson.internal.c.s("Null surface");
            throw null;
        }
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof j)) {
            return false;
        }
        j jVar = (j) obj;
        return this.f1689a == jVar.f1689a && this.b.equals(jVar.b);
    }

    public final int hashCode() {
        return this.b.hashCode() ^ ((this.f1689a ^ 1000003) * 1000003);
    }

    public final String toString() {
        return "Result{resultCode=" + this.f1689a + ", surface=" + this.b + "}";
    }
}
