package in.swiggy.android.widget.compose.kit;

import androidx.compose.runtime.y2;
import java.util.List;
import kotlin.collections.EmptyList;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class k0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f69917a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final List f69918c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final a1 f69919d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final y2 f69920e;

    public k0(a1 a1Var, y2 y2Var, int i2) {
        this(false, null, EmptyList.f87280a, (i2 & 8) != 0 ? new a1(null, 7) : a1Var, (i2 & 16) != 0 ? a.f69843a : y2Var);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof k0)) {
            return false;
        }
        k0 k0Var = (k0) obj;
        return this.f69917a == k0Var.f69917a && Intrinsics.e(this.b, k0Var.b) && Intrinsics.e(this.f69918c, k0Var.f69918c) && Intrinsics.e(this.f69919d, k0Var.f69919d) && Intrinsics.e(this.f69920e, k0Var.f69920e);
    }

    public final int hashCode() {
        int iHashCode = Boolean.hashCode(this.f69917a) * 31;
        String str = this.b;
        return this.f69920e.hashCode() + ((this.f69919d.hashCode() + androidx.camera.camera2.internal.l.d((iHashCode + (str == null ? 0 : str.hashCode())) * 31, 31, this.f69918c)) * 31);
    }

    public final String toString() {
        StringBuilder sbH = com.google.android.gms.internal.mlkit_genai_prompt.a.h("ItemUiState(loading=", ", error=", this.b, this.f69917a, ", nestedItems=");
        sbH.append(this.f69918c);
        sbH.append(", stickyState=");
        sbH.append(this.f69919d);
        sbH.append(", canRunAnimations=");
        sbH.append(this.f69920e);
        sbH.append(")");
        return sbH.toString();
    }

    public k0(boolean z, String str, List list, a1 a1Var, y2 y2Var) {
        list.getClass();
        a1Var.getClass();
        y2Var.getClass();
        this.f69917a = z;
        this.b = str;
        this.f69918c = list;
        this.f69919d = a1Var;
        this.f69920e = y2Var;
    }
}
