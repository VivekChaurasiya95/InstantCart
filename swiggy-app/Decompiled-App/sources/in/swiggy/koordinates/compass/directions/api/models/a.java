package in.swiggy.koordinates.compass.directions.api.models;

import androidx.camera.camera2.internal.l;

/* JADX INFO: loaded from: classes8.dex */
public final class a extends c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f84899a;

    public a(String str) {
        this.f84899a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof a) && this.f84899a.equals(((a) obj).f84899a);
    }

    public final int hashCode() {
        return this.f84899a.hashCode();
    }

    public final String toString() {
        return l.t(new StringBuilder("Failure(failure="), this.f84899a, ')');
    }
}
