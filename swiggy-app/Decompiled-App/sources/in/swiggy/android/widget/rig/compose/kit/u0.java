package in.swiggy.android.widget.rig.compose.kit;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class u0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List f77822a;
    public final boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f77823c;

    public u0(String str, List list, boolean z) {
        this.f77822a = list;
        this.b = z;
        this.f77823c = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof u0)) {
            return false;
        }
        u0 u0Var = (u0) obj;
        return this.f77822a.equals(u0Var.f77822a) && this.b == u0Var.b && Intrinsics.e(this.f77823c, u0Var.f77823c);
    }

    public final int hashCode() {
        int iC = defpackage.w.c(this.f77822a.hashCode() * 31, 31, this.b);
        String str = this.f77823c;
        return iC + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("RigRestaurantCardOffersUiModel(items=");
        sb.append(this.f77822a);
        sb.append(", expanded=");
        sb.append(this.b);
        sb.append(", expandContentDescription=");
        return androidx.camera.camera2.internal.l.v(sb, this.f77823c, ")");
    }
}
