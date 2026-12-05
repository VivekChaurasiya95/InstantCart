package in.swiggy.android.tejas.feature.menu.header.model;

import androidx.camera.camera2.internal.l;
import defpackage.w;
import in.swiggy.android.tejas.commons.listing.grid.model.HeaderStyling;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
public final class c {
    private final int childCount;
    private final HeaderStyling headerStyling;
    private final String scrollIdentifier;
    private final boolean showInTabLayout;
    private final String subTitle;
    private final String subTitleColor;
    private final b subTitleCreative;
    private final HeaderDescriptionSuffix suffix;
    private final String title;
    private final b titleCreative;

    public /* synthetic */ c(String str, String str2, int i2, boolean z, HeaderStyling headerStyling, String str3, int i3) {
        this((i3 & 1) != 0 ? null : str, (i3 & 2) != 0 ? null : str2, (i3 & 4) != 0 ? 0 : i2, (i3 & 8) != 0 ? false : z, null, null, (i3 & 64) != 0 ? null : headerStyling, null, null, (i3 & 512) != 0 ? null : str3);
    }

    public static c a(c cVar, String str, int i2, String str2, int i3) {
        String str3 = (i3 & 1) != 0 ? cVar.title : "Just for you";
        if ((i3 & 2) != 0) {
            str = cVar.subTitle;
        }
        String str4 = str;
        boolean z = cVar.showInTabLayout;
        HeaderDescriptionSuffix headerDescriptionSuffix = cVar.suffix;
        String str5 = cVar.subTitleColor;
        HeaderStyling headerStyling = cVar.headerStyling;
        b bVar = cVar.titleCreative;
        b bVar2 = cVar.subTitleCreative;
        String str6 = (i3 & 512) != 0 ? cVar.scrollIdentifier : str2;
        cVar.getClass();
        return new c(str3, str4, i2, z, headerDescriptionSuffix, str5, headerStyling, bVar, bVar2, str6);
    }

    public final int b() {
        return this.childCount;
    }

    public final HeaderStyling c() {
        return this.headerStyling;
    }

    public final String d() {
        return this.scrollIdentifier;
    }

    public final boolean e() {
        return this.showInTabLayout;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return Intrinsics.e(this.title, cVar.title) && Intrinsics.e(this.subTitle, cVar.subTitle) && this.childCount == cVar.childCount && this.showInTabLayout == cVar.showInTabLayout && Intrinsics.e(this.suffix, cVar.suffix) && Intrinsics.e(this.subTitleColor, cVar.subTitleColor) && Intrinsics.e(this.headerStyling, cVar.headerStyling) && Intrinsics.e(this.titleCreative, cVar.titleCreative) && Intrinsics.e(this.subTitleCreative, cVar.subTitleCreative) && Intrinsics.e(this.scrollIdentifier, cVar.scrollIdentifier);
    }

    public final String f() {
        return this.subTitle;
    }

    public final String g() {
        return this.subTitleColor;
    }

    public final b h() {
        return this.subTitleCreative;
    }

    public final int hashCode() {
        String str = this.title;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.subTitle;
        int iC = w.c(l.b(this.childCount, (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31, 31), 31, this.showInTabLayout);
        HeaderDescriptionSuffix headerDescriptionSuffix = this.suffix;
        int iHashCode2 = (iC + (headerDescriptionSuffix == null ? 0 : headerDescriptionSuffix.hashCode())) * 31;
        String str3 = this.subTitleColor;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        HeaderStyling headerStyling = this.headerStyling;
        int iHashCode4 = (iHashCode3 + (headerStyling == null ? 0 : headerStyling.hashCode())) * 31;
        b bVar = this.titleCreative;
        int iHashCode5 = (iHashCode4 + (bVar == null ? 0 : bVar.hashCode())) * 31;
        b bVar2 = this.subTitleCreative;
        int iHashCode6 = (iHashCode5 + (bVar2 == null ? 0 : bVar2.hashCode())) * 31;
        String str4 = this.scrollIdentifier;
        return iHashCode6 + (str4 != null ? str4.hashCode() : 0);
    }

    public final HeaderDescriptionSuffix i() {
        return this.suffix;
    }

    public final String j() {
        return this.title;
    }

    public final b k() {
        return this.titleCreative;
    }

    public final String toString() {
        String str = this.title;
        String str2 = this.subTitle;
        int i2 = this.childCount;
        boolean z = this.showInTabLayout;
        HeaderDescriptionSuffix headerDescriptionSuffix = this.suffix;
        String str3 = this.subTitleColor;
        HeaderStyling headerStyling = this.headerStyling;
        b bVar = this.titleCreative;
        b bVar2 = this.subTitleCreative;
        String str4 = this.scrollIdentifier;
        StringBuilder sbW = w.w("MenuCollectionHeader(title=", str, ", subTitle=", str2, ", childCount=");
        com.swiggy.gandalf.widgets.v2.h.B(sbW, i2, ", showInTabLayout=", z, ", suffix=");
        sbW.append(headerDescriptionSuffix);
        sbW.append(", subTitleColor=");
        sbW.append(str3);
        sbW.append(", headerStyling=");
        sbW.append(headerStyling);
        sbW.append(", titleCreative=");
        sbW.append(bVar);
        sbW.append(", subTitleCreative=");
        sbW.append(bVar2);
        sbW.append(", scrollIdentifier=");
        sbW.append(str4);
        sbW.append(")");
        return sbW.toString();
    }

    public c() {
        this(null, null, 0, false, null, null, 1023);
    }

    public c(String str, String str2, int i2, boolean z, HeaderDescriptionSuffix headerDescriptionSuffix, String str3, HeaderStyling headerStyling, b bVar, b bVar2, String str4) {
        this.title = str;
        this.subTitle = str2;
        this.childCount = i2;
        this.showInTabLayout = z;
        this.suffix = headerDescriptionSuffix;
        this.subTitleColor = str3;
        this.headerStyling = headerStyling;
        this.titleCreative = bVar;
        this.subTitleCreative = bVar2;
        this.scrollIdentifier = str4;
    }
}
