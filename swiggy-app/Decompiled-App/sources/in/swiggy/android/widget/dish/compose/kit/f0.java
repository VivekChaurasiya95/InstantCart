package in.swiggy.android.widget.dish.compose.kit;

import androidx.appcompat.widget.a1;
import com.swiggy.assure.v1.x0;
import in.swiggy.android.dls.textview.TextColor;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class f0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f70888a;
    public final float b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f70889c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float f70890d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final float f70891e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final TextColor f70892f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String f70893g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final boolean f70894h;

    public f0(float f2, float f3, float f4, float f5, float f6, TextColor textColor, String str, boolean z) {
        textColor.getClass();
        this.f70888a = f2;
        this.b = f3;
        this.f70889c = f4;
        this.f70890d = f5;
        this.f70891e = f6;
        this.f70892f = textColor;
        this.f70893g = str;
        this.f70894h = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f0)) {
            return false;
        }
        f0 f0Var = (f0) obj;
        return Float.compare(this.f70888a, f0Var.f70888a) == 0 && Float.compare(this.b, f0Var.b) == 0 && Float.compare(this.f70889c, f0Var.f70889c) == 0 && Float.compare(this.f70890d, f0Var.f70890d) == 0 && Float.compare(this.f70891e, f0Var.f70891e) == 0 && this.f70892f == f0Var.f70892f && Intrinsics.e(this.f70893g, f0Var.f70893g) && this.f70894h == f0Var.f70894h;
    }

    public final int hashCode() {
        int iC = x0.c(this.f70892f, a1.c(this.f70891e, a1.c(this.f70890d, a1.c(this.f70889c, a1.c(this.b, Float.hashCode(this.f70888a) * 31, 31), 31), 31), 31), 31);
        String str = this.f70893g;
        return Boolean.hashCode(this.f70894h) + ((iC + (str == null ? 0 : str.hashCode())) * 31);
    }

    public final String toString() {
        StringBuilder sbT = defpackage.w.t("MenuCategoryHeaderSeparatorUiData(heightDp=", this.f70888a, ", paddingStartDp=", this.b, ", paddingTopDp=");
        com.google.android.gms.internal.ads.a.x(sbT, this.f70889c, ", paddingEndDp=", this.f70890d, ", paddingBottomDp=");
        sbT.append(this.f70891e);
        sbT.append(", color=");
        sbT.append(this.f70892f);
        sbT.append(", serverColorHex=");
        return x0.n(sbT, this.f70893g, ", isDashed=", this.f70894h, ")");
    }
}
