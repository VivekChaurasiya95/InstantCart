package in.swiggy.android.tejas.feature.search.suggestions.model;

import defpackage.w;
import in.swiggy.android.tejas.commons.feature.menu.swiggyone.SwiggyOneLogo;
import in.swiggy.android.tejas.commons.model.LabelFont;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
public final class h {
    private final LabelFont font;
    private final SwiggyOneLogo logoCtx;
    private final String oneExclusive;
    private final String text;
    private final String textColour;

    public h(String str, String str2, String str3, SwiggyOneLogo swiggyOneLogo, LabelFont labelFont) {
        this.text = str;
        this.oneExclusive = str2;
        this.textColour = str3;
        this.logoCtx = swiggyOneLogo;
        this.font = labelFont;
    }

    public final SwiggyOneLogo a() {
        return this.logoCtx;
    }

    public final String b() {
        return this.oneExclusive;
    }

    public final String c() {
        return this.text;
    }

    public final String d() {
        return this.textColour;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof h)) {
            return false;
        }
        h hVar = (h) obj;
        return Intrinsics.e(this.text, hVar.text) && Intrinsics.e(this.oneExclusive, hVar.oneExclusive) && Intrinsics.e(this.textColour, hVar.textColour) && Intrinsics.e(this.logoCtx, hVar.logoCtx) && this.font == hVar.font;
    }

    public final int hashCode() {
        String str = this.text;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.oneExclusive;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.textColour;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        SwiggyOneLogo swiggyOneLogo = this.logoCtx;
        int iHashCode4 = (iHashCode3 + (swiggyOneLogo == null ? 0 : swiggyOneLogo.hashCode())) * 31;
        LabelFont labelFont = this.font;
        return iHashCode4 + (labelFont != null ? labelFont.hashCode() : 0);
    }

    public final String toString() {
        String str = this.text;
        String str2 = this.oneExclusive;
        String str3 = this.textColour;
        SwiggyOneLogo swiggyOneLogo = this.logoCtx;
        LabelFont labelFont = this.font;
        StringBuilder sbW = w.w("SuggestionsOffer(text=", str, ", oneExclusive=", str2, ", textColour=");
        sbW.append(str3);
        sbW.append(", logoCtx=");
        sbW.append(swiggyOneLogo);
        sbW.append(", font=");
        sbW.append(labelFont);
        sbW.append(")");
        return sbW.toString();
    }

    public h() {
        this(null, null, null, null, null);
    }
}
