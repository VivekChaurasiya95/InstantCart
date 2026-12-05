package in.swiggy.android.feature.dbbpopup.datamodel;

import androidx.camera.camera2.internal.l;

/* JADX INFO: loaded from: classes6.dex */
public final class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f48342a;
    public final float b;

    public j(float f2, float f3) {
        this.f48342a = f2;
        this.b = f3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof j)) {
            return false;
        }
        j jVar = (j) obj;
        return Float.compare(this.f48342a, jVar.f48342a) == 0 && Float.compare(this.b, jVar.b) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.b) + (Float.hashCode(this.f48342a) * 31);
    }

    public final String toString() {
        return l.n("TailSpec(width=", this.f48342a, ", height=", this.b, ")");
    }
}
