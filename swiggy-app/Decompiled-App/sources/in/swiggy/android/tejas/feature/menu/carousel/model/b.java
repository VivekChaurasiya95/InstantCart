package in.swiggy.android.tejas.feature.menu.carousel.model;

import defpackage.w;
import in.swiggy.android.tejas.commons.feature.listing.dish.model.MenuItemV2Entity;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
public final class b {
    private final String bannerId;
    private final String creativeId;
    private final String creativeThumbnail;
    private final String description;
    private final MenuItemV2Entity dish;
    private final String fontColor;
    private final String subType;
    private final String title;
    private final String type;

    public b(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, MenuItemV2Entity menuItemV2Entity) {
        this.type = str;
        this.subType = str2;
        this.bannerId = str3;
        this.creativeId = str4;
        this.creativeThumbnail = str5;
        this.title = str6;
        this.description = str7;
        this.fontColor = str8;
        this.dish = menuItemV2Entity;
    }

    public final String a() {
        return this.creativeId;
    }

    public final String b() {
        return this.creativeThumbnail;
    }

    public final MenuItemV2Entity c() {
        return this.dish;
    }

    public final String d() {
        return this.title;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return Intrinsics.e(this.type, bVar.type) && Intrinsics.e(this.subType, bVar.subType) && Intrinsics.e(this.bannerId, bVar.bannerId) && Intrinsics.e(this.creativeId, bVar.creativeId) && Intrinsics.e(this.creativeThumbnail, bVar.creativeThumbnail) && Intrinsics.e(this.title, bVar.title) && Intrinsics.e(this.description, bVar.description) && Intrinsics.e(this.fontColor, bVar.fontColor) && Intrinsics.e(this.dish, bVar.dish);
    }

    public final int hashCode() {
        String str = this.type;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.subType;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.bannerId;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.creativeId;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.creativeThumbnail;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.title;
        int iHashCode6 = (iHashCode5 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.description;
        int iHashCode7 = (iHashCode6 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.fontColor;
        int iHashCode8 = (iHashCode7 + (str8 == null ? 0 : str8.hashCode())) * 31;
        MenuItemV2Entity menuItemV2Entity = this.dish;
        return iHashCode8 + (menuItemV2Entity != null ? menuItemV2Entity.hashCode() : 0);
    }

    public final String toString() {
        String str = this.type;
        String str2 = this.subType;
        String str3 = this.bannerId;
        String str4 = this.creativeId;
        String str5 = this.creativeThumbnail;
        String str6 = this.title;
        String str7 = this.description;
        String str8 = this.fontColor;
        MenuItemV2Entity menuItemV2Entity = this.dish;
        StringBuilder sbW = w.w("MenuCarouselItem(type=", str, ", subType=", str2, ", bannerId=");
        androidx.compose.ui.unit.a.z(sbW, str3, ", creativeId=", str4, ", creativeThumbnail=");
        androidx.compose.ui.unit.a.z(sbW, str5, ", title=", str6, ", description=");
        androidx.compose.ui.unit.a.z(sbW, str7, ", fontColor=", str8, ", dish=");
        sbW.append(menuItemV2Entity);
        sbW.append(")");
        return sbW.toString();
    }

    public b() {
        this(null, null, null, null, null, null, null, null, null);
    }
}
