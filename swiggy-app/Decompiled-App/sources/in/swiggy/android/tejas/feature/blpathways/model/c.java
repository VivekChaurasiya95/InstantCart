package in.swiggy.android.tejas.feature.blpathways.model;

import androidx.camera.camera2.internal.l;
import defpackage.w;
import in.swiggy.android.tejas.commons.feature.home.model.FrequencyCapping;
import in.swiggy.android.tejas.commons.listing.grid.model.GridMediaSection;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class c {

    @NotNull
    private final String bannerId;

    @NotNull
    private final String collapsedText;
    private final boolean containsBadge;

    @NotNull
    private final String deeplink;

    @NotNull
    private final String entityType;
    private final FrequencyCapping frequencyCapping;
    private final int hIndex;
    private final GridMediaSection prefixAsset;
    private final GridMediaSection suffixAsset;

    @NotNull
    private final String tabId;

    @NotNull
    private final String tabType;

    @NotNull
    private final String title;

    @NotNull
    private final String widgetId;

    public c(String str, String str2, String str3, GridMediaSection gridMediaSection, GridMediaSection gridMediaSection2, String str4, int i2, String str5, FrequencyCapping frequencyCapping, boolean z, String str6, String str7, String str8) {
        androidx.compose.ui.unit.a.w(str, str2, str3, str5, str6);
        str7.getClass();
        str8.getClass();
        this.bannerId = str;
        this.title = str2;
        this.tabId = str3;
        this.prefixAsset = gridMediaSection;
        this.suffixAsset = gridMediaSection2;
        this.deeplink = str4;
        this.hIndex = i2;
        this.entityType = str5;
        this.frequencyCapping = frequencyCapping;
        this.containsBadge = z;
        this.collapsedText = str6;
        this.tabType = str7;
        this.widgetId = str8;
    }

    public final String a() {
        return this.bannerId;
    }

    public final String b() {
        return this.collapsedText;
    }

    public final String c() {
        return this.deeplink;
    }

    public final String d() {
        return this.entityType;
    }

    public final FrequencyCapping e() {
        return this.frequencyCapping;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return Intrinsics.e(this.bannerId, cVar.bannerId) && Intrinsics.e(this.title, cVar.title) && Intrinsics.e(this.tabId, cVar.tabId) && Intrinsics.e(this.prefixAsset, cVar.prefixAsset) && Intrinsics.e(this.suffixAsset, cVar.suffixAsset) && Intrinsics.e(this.deeplink, cVar.deeplink) && this.hIndex == cVar.hIndex && Intrinsics.e(this.entityType, cVar.entityType) && Intrinsics.e(this.frequencyCapping, cVar.frequencyCapping) && this.containsBadge == cVar.containsBadge && Intrinsics.e(this.collapsedText, cVar.collapsedText) && Intrinsics.e(this.tabType, cVar.tabType) && Intrinsics.e(this.widgetId, cVar.widgetId);
    }

    public final int f() {
        return this.hIndex;
    }

    public final GridMediaSection g() {
        return this.prefixAsset;
    }

    public final GridMediaSection h() {
        return this.suffixAsset;
    }

    public final int hashCode() {
        int iB = w.b(w.b(this.bannerId.hashCode() * 31, 31, this.title), 31, this.tabId);
        GridMediaSection gridMediaSection = this.prefixAsset;
        int iHashCode = (iB + (gridMediaSection == null ? 0 : gridMediaSection.hashCode())) * 31;
        GridMediaSection gridMediaSection2 = this.suffixAsset;
        int iB2 = w.b(l.b(this.hIndex, w.b((iHashCode + (gridMediaSection2 == null ? 0 : gridMediaSection2.hashCode())) * 31, 31, this.deeplink), 31), 31, this.entityType);
        FrequencyCapping frequencyCapping = this.frequencyCapping;
        return this.widgetId.hashCode() + w.b(w.b(w.c((iB2 + (frequencyCapping != null ? frequencyCapping.hashCode() : 0)) * 31, 31, this.containsBadge), 31, this.collapsedText), 31, this.tabType);
    }

    public final String i() {
        return this.tabId;
    }

    public final String j() {
        return this.tabType;
    }

    public final String k() {
        return this.title;
    }

    public final String l() {
        return this.widgetId;
    }

    public final String toString() {
        String str = this.bannerId;
        String str2 = this.title;
        String str3 = this.tabId;
        GridMediaSection gridMediaSection = this.prefixAsset;
        GridMediaSection gridMediaSection2 = this.suffixAsset;
        String str4 = this.deeplink;
        int i2 = this.hIndex;
        String str5 = this.entityType;
        FrequencyCapping frequencyCapping = this.frequencyCapping;
        boolean z = this.containsBadge;
        String str6 = this.collapsedText;
        String str7 = this.tabType;
        String str8 = this.widgetId;
        StringBuilder sbW = w.w("BlPathwaysItem(bannerId=", str, ", title=", str2, ", tabId=");
        sbW.append(str3);
        sbW.append(", prefixAsset=");
        sbW.append(gridMediaSection);
        sbW.append(", suffixAsset=");
        sbW.append(gridMediaSection2);
        sbW.append(", deeplink=");
        sbW.append(str4);
        sbW.append(", hIndex=");
        androidx.compose.ui.unit.a.x(sbW, i2, ", entityType=", str5, ", frequencyCapping=");
        sbW.append(frequencyCapping);
        sbW.append(", containsBadge=");
        sbW.append(z);
        sbW.append(", collapsedText=");
        androidx.compose.ui.unit.a.z(sbW, str6, ", tabType=", str7, ", widgetId=");
        return l.v(sbW, str8, ")");
    }
}
