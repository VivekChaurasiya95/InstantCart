package in.swiggy.koordinates.compass.directions.data;

import androidx.camera.camera2.internal.l;

/* JADX INFO: loaded from: classes8.dex */
public final class b extends d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f84920a;

    public b(String str) {
        this.f84920a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof b) && this.f84920a.equals(((b) obj).f84920a);
    }

    public final int hashCode() {
        return this.f84920a.hashCode();
    }

    public final String toString() {
        return l.t(new StringBuilder("Failure(failureMessage="), this.f84920a, ')');
    }
}
