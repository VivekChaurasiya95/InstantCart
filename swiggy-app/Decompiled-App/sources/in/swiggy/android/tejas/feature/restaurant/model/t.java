package in.swiggy.android.tejas.feature.restaurant.model;

import defpackage.w;
import in.swiggy.android.tejas.commons.listing.cta.model.CTA;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class t {

    @NotNull
    private final String backgroundColor;
    private final CTA cta;
    private final s savingsBreakUpWidget;

    @NotNull
    private final String savingsHighlightText;

    @NotNull
    private final String savingsHighlightTextColor;

    @NotNull
    private final String subtitle;

    @NotNull
    private final String subtitleColor;

    @NotNull
    private final String title;

    @NotNull
    private final String titleColor;

    public t(String str, String str2, String str3, String str4, String str5, String str6, String str7, CTA cta, s sVar) {
        androidx.compose.ui.unit.a.w(str, str2, str3, str4, str5);
        str6.getClass();
        str7.getClass();
        this.title = str;
        this.subtitle = str2;
        this.backgroundColor = str3;
        this.titleColor = str4;
        this.subtitleColor = str5;
        this.savingsHighlightText = str6;
        this.savingsHighlightTextColor = str7;
        this.cta = cta;
        this.savingsBreakUpWidget = sVar;
    }

    public final String a() {
        return this.backgroundColor;
    }

    public final CTA b() {
        return this.cta;
    }

    public final s c() {
        return this.savingsBreakUpWidget;
    }

    public final String d() {
        return this.savingsHighlightText;
    }

    public final String e() {
        return this.savingsHighlightTextColor;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof t)) {
            return false;
        }
        t tVar = (t) obj;
        return Intrinsics.e(this.title, tVar.title) && Intrinsics.e(this.subtitle, tVar.subtitle) && Intrinsics.e(this.backgroundColor, tVar.backgroundColor) && Intrinsics.e(this.titleColor, tVar.titleColor) && Intrinsics.e(this.subtitleColor, tVar.subtitleColor) && Intrinsics.e(this.savingsHighlightText, tVar.savingsHighlightText) && Intrinsics.e(this.savingsHighlightTextColor, tVar.savingsHighlightTextColor) && Intrinsics.e(this.cta, tVar.cta) && Intrinsics.e(this.savingsBreakUpWidget, tVar.savingsBreakUpWidget);
    }

    public final String f() {
        return this.subtitle;
    }

    public final String g() {
        return this.subtitleColor;
    }

    public final String h() {
        return this.title;
    }

    public final int hashCode() {
        int iB = w.b(w.b(w.b(w.b(w.b(w.b(this.title.hashCode() * 31, 31, this.subtitle), 31, this.backgroundColor), 31, this.titleColor), 31, this.subtitleColor), 31, this.savingsHighlightText), 31, this.savingsHighlightTextColor);
        CTA cta = this.cta;
        int iHashCode = (iB + (cta == null ? 0 : cta.hashCode())) * 31;
        s sVar = this.savingsBreakUpWidget;
        return iHashCode + (sVar != null ? sVar.hashCode() : 0);
    }

    public final String i() {
        return this.titleColor;
    }

    public final String toString() {
        String str = this.title;
        String str2 = this.subtitle;
        String str3 = this.backgroundColor;
        String str4 = this.titleColor;
        String str5 = this.subtitleColor;
        String str6 = this.savingsHighlightText;
        String str7 = this.savingsHighlightTextColor;
        CTA cta = this.cta;
        s sVar = this.savingsBreakUpWidget;
        StringBuilder sbW = w.w("SuperSavingsWidget(title=", str, ", subtitle=", str2, ", backgroundColor=");
        androidx.compose.ui.unit.a.z(sbW, str3, ", titleColor=", str4, ", subtitleColor=");
        androidx.compose.ui.unit.a.z(sbW, str5, ", savingsHighlightText=", str6, ", savingsHighlightTextColor=");
        sbW.append(str7);
        sbW.append(", cta=");
        sbW.append(cta);
        sbW.append(", savingsBreakUpWidget=");
        sbW.append(sVar);
        sbW.append(")");
        return sbW.toString();
    }
}
