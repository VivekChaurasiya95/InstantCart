package in.swiggy.android.widget.compose.kit;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class r0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final a0 f69951a;
    public final int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f69952c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f69953d;

    public r0(a0 a0Var, int i2, String str, String str2) {
        str.getClass();
        this.f69951a = a0Var;
        this.b = i2;
        this.f69952c = str;
        this.f69953d = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof r0)) {
            return false;
        }
        r0 r0Var = (r0) obj;
        return this.f69951a.equals(r0Var.f69951a) && this.b == r0Var.b && Intrinsics.e(this.f69952c, r0Var.f69952c) && Intrinsics.e(this.f69953d, r0Var.f69953d);
    }

    public final int hashCode() {
        int iB = defpackage.w.b(androidx.camera.camera2.internal.l.b(this.b, this.f69951a.hashCode() * 31, 31), 31, this.f69952c);
        String str = this.f69953d;
        return iB + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ResolvedItemFocus(request=");
        sb.append(this.f69951a);
        sb.append(", slotIndex=");
        sb.append(this.b);
        sb.append(", slotId=");
        return androidx.camera.camera2.internal.l.w(sb, this.f69952c, ", nestedTargetKey=", this.f69953d, ")");
    }
}
