package in.swiggy.dls.componentkit.basecrouton.models;

import androidx.appcompat.widget.a1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class c0 extends g0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f79999a;
    public final Integer b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final LeadingImageSize f80000c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final LeadingImageCornerSize f80001d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Integer f80002e;

    public c0(int i2, Integer num, LeadingImageSize leadingImageSize, LeadingImageCornerSize leadingImageCornerSize, Integer num2, int i3) {
        num = (i3 & 2) != 0 ? null : num;
        leadingImageCornerSize = (i3 & 8) != 0 ? null : leadingImageCornerSize;
        num2 = (i3 & 16) != 0 ? null : num2;
        leadingImageSize.getClass();
        this.f79999a = i2;
        this.b = num;
        this.f80000c = leadingImageSize;
        this.f80001d = leadingImageCornerSize;
        this.f80002e = num2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c0)) {
            return false;
        }
        c0 c0Var = (c0) obj;
        return this.f79999a == c0Var.f79999a && Intrinsics.e(this.b, c0Var.b) && this.f80000c == c0Var.f80000c && this.f80001d == c0Var.f80001d && Intrinsics.e(this.f80002e, c0Var.f80002e);
    }

    public final int hashCode() {
        int iHashCode = Integer.hashCode(this.f79999a) * 31;
        Integer num = this.b;
        int iHashCode2 = (this.f80000c.hashCode() + ((iHashCode + (num == null ? 0 : num.hashCode())) * 31)) * 31;
        LeadingImageCornerSize leadingImageCornerSize = this.f80001d;
        int iHashCode3 = (iHashCode2 + (leadingImageCornerSize == null ? 0 : leadingImageCornerSize.hashCode())) * 31;
        Integer num2 = this.f80002e;
        return iHashCode3 + (num2 != null ? num2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("DrawableRes(resId=");
        sb.append(this.f79999a);
        sb.append(", tint=");
        sb.append(this.b);
        sb.append(", size=");
        sb.append(this.f80000c);
        sb.append(", cornerRadius=");
        sb.append(this.f80001d);
        sb.append(", placeholderImageRes=");
        return a1.l(sb, this.f80002e, ")");
    }
}
