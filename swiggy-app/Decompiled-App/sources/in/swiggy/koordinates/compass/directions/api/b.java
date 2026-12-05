package in.swiggy.koordinates.compass.directions.api;

import androidx.camera.camera2.internal.l;

/* JADX INFO: loaded from: classes8.dex */
public final class b extends d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f84893a;

    public b(String str) {
        this.f84893a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof b) && this.f84893a.equals(((b) obj).f84893a);
    }

    public final int hashCode() {
        return this.f84893a.hashCode();
    }

    public final String toString() {
        return l.t(new StringBuilder("Failure(error="), this.f84893a, ')');
    }
}
