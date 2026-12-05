package in.swiggy.android.widget.compose.kit;

import java.util.Set;
import kotlin.collections.EmptySet;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class b0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f69848a;
    public final Set b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f69849c;

    public b0(String str, int i2, Set set) {
        this((i2 & 1) != 0 ? null : str, (String) null, (i2 & 2) != 0 ? EmptySet.f87282a : set);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b0)) {
            return false;
        }
        b0 b0Var = (b0) obj;
        return Intrinsics.e(this.f69848a, b0Var.f69848a) && Intrinsics.e(this.b, b0Var.b) && Intrinsics.e(this.f69849c, b0Var.f69849c);
    }

    public final int hashCode() {
        String str = this.f69848a;
        int iC = androidx.compose.ui.unit.a.c(this.b, (str == null ? 0 : str.hashCode()) * 31, 31);
        String str2 = this.f69849c;
        return iC + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ItemFocusTarget(targetKey=");
        sb.append(this.f69848a);
        sb.append(", scopeKeys=");
        sb.append(this.b);
        sb.append(", nestedTargetKey=");
        return androidx.camera.camera2.internal.l.v(sb, this.f69849c, ")");
    }

    public b0(String str, String str2, Set set) {
        set.getClass();
        this.f69848a = str;
        this.b = set;
        this.f69849c = str2;
    }
}
