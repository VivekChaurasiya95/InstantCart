package in.swiggy.dls.componentkit.basecrouton.models;

import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.textview.TextStyleV2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class p0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final TextColor f80117a;
    public final TextStyleV2 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f80118c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Integer f80119d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f80120e;

    public p0(TextColor textColor, TextStyleV2 textStyleV2, boolean z, String str, int i2) {
        textColor = (i2 & 1) != 0 ? null : textColor;
        textStyleV2 = (i2 & 2) != 0 ? null : textStyleV2;
        z = (i2 & 4) != 0 ? false : z;
        Integer num = (i2 & 8) != 0 ? null : 2;
        str = (i2 & 16) != 0 ? null : str;
        this.f80117a = textColor;
        this.b = textStyleV2;
        this.f80118c = z;
        this.f80119d = num;
        this.f80120e = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof p0)) {
            return false;
        }
        p0 p0Var = (p0) obj;
        return this.f80117a == p0Var.f80117a && this.b == p0Var.b && this.f80118c == p0Var.f80118c && Intrinsics.e(this.f80119d, p0Var.f80119d) && Intrinsics.e(this.f80120e, p0Var.f80120e);
    }

    public final int hashCode() {
        TextColor textColor = this.f80117a;
        int iHashCode = (textColor == null ? 0 : textColor.hashCode()) * 31;
        TextStyleV2 textStyleV2 = this.b;
        int iC = defpackage.w.c((iHashCode + (textStyleV2 == null ? 0 : textStyleV2.hashCode())) * 31, 31, this.f80118c);
        Integer num = this.f80119d;
        int iHashCode2 = (iC + (num == null ? 0 : num.hashCode())) * 31;
        String str = this.f80120e;
        return iHashCode2 + (str != null ? str.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("TextStyleConfig(textColor=");
        sb.append(this.f80117a);
        sb.append(", textStyle=");
        sb.append(this.b);
        sb.append(", underline=");
        sb.append(this.f80118c);
        sb.append(", maxLines=");
        sb.append(this.f80119d);
        sb.append(", textColorHex=");
        return androidx.camera.camera2.internal.l.v(sb, this.f80120e, ")");
    }
}
