package in.swiggy.dls.componentkit.nuggets.imagechicletcard;

import androidx.camera.camera2.internal.l;

/* JADX INFO: loaded from: classes8.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f81229a;
    public final String b;

    public f(String str, String str2) {
        this.f81229a = str;
        this.b = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f)) {
            return false;
        }
        f fVar = (f) obj;
        return this.f81229a.equals(fVar.f81229a) && this.b.equals(fVar.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.f81229a.hashCode() * 31);
    }

    public final String toString() {
        return l.q("InactiveStateInfo(inactiveTitle=", this.f81229a, ", inactiveSubtext=", this.b, ")");
    }
}
