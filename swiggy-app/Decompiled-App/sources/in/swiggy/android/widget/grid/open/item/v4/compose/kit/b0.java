package in.swiggy.android.widget.grid.open.item.v4.compose.kit;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class b0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f72627a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f72628c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Integer f72629d;

    public b0(String str, String str2, boolean z, Integer num) {
        str.getClass();
        this.f72627a = str;
        this.b = str2;
        this.f72628c = z;
        this.f72629d = num;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b0)) {
            return false;
        }
        b0 b0Var = (b0) obj;
        return Intrinsics.e(this.f72627a, b0Var.f72627a) && this.b.equals(b0Var.b) && this.f72628c == b0Var.f72628c && Intrinsics.e(this.f72629d, b0Var.f72629d);
    }

    public final int hashCode() {
        int iC = defpackage.w.c(defpackage.w.b(this.f72627a.hashCode() * 31, 31, this.b), 31, this.f72628c);
        Integer num = this.f72629d;
        return iC + (num == null ? 0 : num.hashCode());
    }

    public final String toString() {
        StringBuilder sbW = defpackage.w.w("OpenItemV4VariantTagUiModel(id=", this.f72627a, ", label=", this.b, ", isSelected=");
        sbW.append(this.f72628c);
        sbW.append(", swatchColorArgb=");
        sbW.append(this.f72629d);
        sbW.append(")");
        return sbW.toString();
    }
}
