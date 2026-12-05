package in.swiggy.android.widget.grid.open.item.v4.compose.kit;

import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.textview.TextStyleV2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class u {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f72698a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final TextStyleV2 f72699c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final TextColor f72700d;

    public u(TextColor textColor, TextStyleV2 textStyleV2, String str, String str2) {
        str.getClass();
        textStyleV2.getClass();
        textColor.getClass();
        this.f72698a = str;
        this.b = str2;
        this.f72699c = textStyleV2;
        this.f72700d = textColor;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof u)) {
            return false;
        }
        u uVar = (u) obj;
        return Intrinsics.e(this.f72698a, uVar.f72698a) && Intrinsics.e(this.b, uVar.b) && this.f72699c == uVar.f72699c && this.f72700d == uVar.f72700d;
    }

    public final int hashCode() {
        int iHashCode = this.f72698a.hashCode() * 31;
        String str = this.b;
        return this.f72700d.hashCode() + com.swiggy.gandalf.widgets.v2.h.b(this.f72699c, (iHashCode + (str == null ? 0 : str.hashCode())) * 31, 31);
    }

    public final String toString() {
        StringBuilder sbW = defpackage.w.w("OpenItemV4OfferUiModel(title=", this.f72698a, ", subtitle=", this.b, ", textStyle=");
        sbW.append(this.f72699c);
        sbW.append(", textColor=");
        sbW.append(this.f72700d);
        sbW.append(")");
        return sbW.toString();
    }
}
