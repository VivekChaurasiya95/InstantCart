package in.swiggy.android.tejas.commons.reminderWidgetV2.models;

import defpackage.w;
import in.swiggy.android.tejas.commons.listing.cta.model.CTA;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
public final class c {
    private final CTA action;
    private final boolean chevronHidden;
    private final d headerStyling;
    private final String imageId;
    private final String leadingText;
    private final CTA secondaryCta;
    private final String subtitle;
    private final String title;
    private final Boolean visibility;

    public c(String str, String str2, CTA cta, String str3, d dVar, String str4, Boolean bool, CTA cta2, boolean z) {
        this.title = str;
        this.subtitle = str2;
        this.action = cta;
        this.imageId = str3;
        this.headerStyling = dVar;
        this.leadingText = str4;
        this.visibility = bool;
        this.secondaryCta = cta2;
        this.chevronHidden = z;
    }

    public final CTA a() {
        return this.action;
    }

    public final boolean b() {
        return this.chevronHidden;
    }

    public final d c() {
        return this.headerStyling;
    }

    public final String d() {
        return this.imageId;
    }

    public final String e() {
        return this.leadingText;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return Intrinsics.e(this.title, cVar.title) && Intrinsics.e(this.subtitle, cVar.subtitle) && Intrinsics.e(this.action, cVar.action) && Intrinsics.e(this.imageId, cVar.imageId) && Intrinsics.e(this.headerStyling, cVar.headerStyling) && Intrinsics.e(this.leadingText, cVar.leadingText) && Intrinsics.e(this.visibility, cVar.visibility) && Intrinsics.e(this.secondaryCta, cVar.secondaryCta) && this.chevronHidden == cVar.chevronHidden;
    }

    public final CTA f() {
        return this.secondaryCta;
    }

    public final String g() {
        return this.subtitle;
    }

    public final String h() {
        return this.title;
    }

    public final int hashCode() {
        String str = this.title;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.subtitle;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        CTA cta = this.action;
        int iHashCode3 = (iHashCode2 + (cta == null ? 0 : cta.hashCode())) * 31;
        String str3 = this.imageId;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        d dVar = this.headerStyling;
        int iHashCode5 = (iHashCode4 + (dVar == null ? 0 : dVar.hashCode())) * 31;
        String str4 = this.leadingText;
        int iHashCode6 = (iHashCode5 + (str4 == null ? 0 : str4.hashCode())) * 31;
        Boolean bool = this.visibility;
        int iHashCode7 = (iHashCode6 + (bool == null ? 0 : bool.hashCode())) * 31;
        CTA cta2 = this.secondaryCta;
        return Boolean.hashCode(this.chevronHidden) + ((iHashCode7 + (cta2 != null ? cta2.hashCode() : 0)) * 31);
    }

    public final Boolean i() {
        return this.visibility;
    }

    public final String toString() {
        String str = this.title;
        String str2 = this.subtitle;
        CTA cta = this.action;
        String str3 = this.imageId;
        d dVar = this.headerStyling;
        String str4 = this.leadingText;
        Boolean bool = this.visibility;
        CTA cta2 = this.secondaryCta;
        boolean z = this.chevronHidden;
        StringBuilder sbW = w.w("HeaderInfo(title=", str, ", subtitle=", str2, ", action=");
        sbW.append(cta);
        sbW.append(", imageId=");
        sbW.append(str3);
        sbW.append(", headerStyling=");
        sbW.append(dVar);
        sbW.append(", leadingText=");
        sbW.append(str4);
        sbW.append(", visibility=");
        sbW.append(bool);
        sbW.append(", secondaryCta=");
        sbW.append(cta2);
        sbW.append(", chevronHidden=");
        return w.q(sbW, z, ")");
    }
}
