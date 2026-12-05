package in.swiggy.android.widget.dish.compose.kit;

import androidx.appcompat.widget.a1;
import in.swiggy.android.dls.textview.TextColor;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class y {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final TextColor f70991a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f70992c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float f70993d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final float f70994e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final float f70995f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final float f70996g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final boolean f70997h;

    public y(float f2, float f3, float f4, float f5, float f6, TextColor textColor, String str, boolean z) {
        textColor.getClass();
        this.f70991a = textColor;
        this.b = str;
        this.f70992c = f2;
        this.f70993d = f3;
        this.f70994e = f4;
        this.f70995f = f5;
        this.f70996g = f6;
        this.f70997h = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof y)) {
            return false;
        }
        y yVar = (y) obj;
        return this.f70991a == yVar.f70991a && Intrinsics.e(this.b, yVar.b) && Float.compare(this.f70992c, yVar.f70992c) == 0 && Float.compare(this.f70993d, yVar.f70993d) == 0 && Float.compare(this.f70994e, yVar.f70994e) == 0 && Float.compare(this.f70995f, yVar.f70995f) == 0 && Float.compare(this.f70996g, yVar.f70996g) == 0 && this.f70997h == yVar.f70997h;
    }

    public final int hashCode() {
        int iHashCode = this.f70991a.hashCode() * 31;
        String str = this.b;
        return Boolean.hashCode(this.f70997h) + a1.c(this.f70996g, a1.c(this.f70995f, a1.c(this.f70994e, a1.c(this.f70993d, a1.c(this.f70992c, (iHashCode + (str == null ? 0 : str.hashCode())) * 31, 31), 31), 31), 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("DishSeparatorUi(color=");
        sb.append(this.f70991a);
        sb.append(", serverColorHex=");
        sb.append(this.b);
        sb.append(", heightDp=");
        com.google.android.gms.internal.ads.a.x(sb, this.f70992c, ", paddingStartDp=", this.f70993d, ", paddingTopDp=");
        com.google.android.gms.internal.ads.a.x(sb, this.f70994e, ", paddingEndDp=", this.f70995f, ", paddingBottomDp=");
        sb.append(this.f70996g);
        sb.append(", isDashed=");
        sb.append(this.f70997h);
        sb.append(")");
        return sb.toString();
    }
}
