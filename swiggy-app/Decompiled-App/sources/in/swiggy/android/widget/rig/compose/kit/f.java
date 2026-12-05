package in.swiggy.android.widget.rig.compose.kit;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f77691a;
    public final RigBaseMarkerType b;

    public f(String str, RigBaseMarkerType rigBaseMarkerType) {
        str.getClass();
        rigBaseMarkerType.getClass();
        this.f77691a = str;
        this.b = rigBaseMarkerType;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f)) {
            return false;
        }
        f fVar = (f) obj;
        return Intrinsics.e(this.f77691a, fVar.f77691a) && this.b == fVar.b;
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.f77691a.hashCode() * 31);
    }

    public final String toString() {
        return "RigBaseMarkerUiModel(text=" + this.f77691a + ", type=" + this.b + ")";
    }
}
