package in.swiggy.android.widget.rig.compose.kit;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class n0 implements x {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f77764a;
    public final e b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f77765c;

    public n0(String str, e eVar, String str2) {
        this.f77764a = str;
        this.b = eVar;
        this.f77765c = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof n0)) {
            return false;
        }
        n0 n0Var = (n0) obj;
        return this.f77764a.equals(n0Var.f77764a) && this.b.equals(n0Var.b) && Intrinsics.e(this.f77765c, n0Var.f77765c);
    }

    @Override // in.swiggy.android.widget.rig.compose.kit.x
    public final String getId() {
        return this.f77764a;
    }

    public final int hashCode() {
        int iHashCode = (this.b.hashCode() + (this.f77764a.hashCode() * 31)) * 31;
        String str = this.f77765c;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("RigRestaurantCardImageBadgeUiModel(id=");
        sb.append(this.f77764a);
        sb.append(", image=");
        sb.append(this.b);
        sb.append(", contentDescription=");
        return androidx.camera.camera2.internal.l.v(sb, this.f77765c, ")");
    }
}
