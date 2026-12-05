package in.swiggy.android.tejas.feature.listing.presearchquery.model;

import androidx.camera.camera2.internal.l;
import com.google.mlkit.vision.barcode.common.Barcode;
import defpackage.w;
import in.swiggy.android.tejas.commons.feature.listing.presearchquery.model.PreSearchQueryItem;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.listing.grid.model.LayoutAlignment;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class a {

    @NotNull
    private final LayoutAlignment alignment;
    private final AnalyticsData analyticsData;
    private final String backgroundImage;

    @NotNull
    private final String id;
    private final boolean isPreSearchRemovalFlow;

    @NotNull
    private final List<PreSearchQueryItem> items;
    private final String leadingIcon;
    private final int maxItemToDisplay;
    private final int minItemToDisplay;
    private final int rowCount;
    private final String subtitle;

    @NotNull
    private final String title;

    @NotNull
    private final PreSearchQueryWidgetType widgetType;

    public a(String str, String str2, PreSearchQueryWidgetType preSearchQueryWidgetType, int i2, int i3, List list, String str3, String str4, boolean z, AnalyticsData analyticsData, String str5, LayoutAlignment layoutAlignment, int i4, int i5) {
        str3 = (i5 & 64) != 0 ? null : str3;
        String str6 = (i5 & 128) != 0 ? null : str4;
        boolean z2 = (i5 & 256) != 0 ? false : z;
        AnalyticsData analyticsData2 = (i5 & 512) != 0 ? null : analyticsData;
        String str7 = (i5 & 1024) == 0 ? str5 : null;
        LayoutAlignment layoutAlignment2 = (i5 & Barcode.FORMAT_PDF417) != 0 ? LayoutAlignment.LAYOUT_ALIGNMENT_CENTER : layoutAlignment;
        int i6 = (i5 & 4096) == 0 ? i4 : 0;
        str.getClass();
        str2.getClass();
        preSearchQueryWidgetType.getClass();
        list.getClass();
        layoutAlignment2.getClass();
        this.id = str;
        this.title = str2;
        this.widgetType = preSearchQueryWidgetType;
        this.maxItemToDisplay = i2;
        this.minItemToDisplay = i3;
        this.items = list;
        this.leadingIcon = str3;
        this.subtitle = str6;
        this.isPreSearchRemovalFlow = z2;
        this.analyticsData = analyticsData2;
        this.backgroundImage = str7;
        this.alignment = layoutAlignment2;
        this.rowCount = i6;
    }

    public final LayoutAlignment a() {
        return this.alignment;
    }

    public final AnalyticsData b() {
        return this.analyticsData;
    }

    public final String c() {
        return this.backgroundImage;
    }

    public final String d() {
        return this.id;
    }

    public final List e() {
        return this.items;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return Intrinsics.e(this.id, aVar.id) && Intrinsics.e(this.title, aVar.title) && this.widgetType == aVar.widgetType && this.maxItemToDisplay == aVar.maxItemToDisplay && this.minItemToDisplay == aVar.minItemToDisplay && Intrinsics.e(this.items, aVar.items) && Intrinsics.e(this.leadingIcon, aVar.leadingIcon) && Intrinsics.e(this.subtitle, aVar.subtitle) && this.isPreSearchRemovalFlow == aVar.isPreSearchRemovalFlow && Intrinsics.e(this.analyticsData, aVar.analyticsData) && Intrinsics.e(this.backgroundImage, aVar.backgroundImage) && this.alignment == aVar.alignment && this.rowCount == aVar.rowCount;
    }

    public final String f() {
        return this.leadingIcon;
    }

    public final int g() {
        return this.maxItemToDisplay;
    }

    public final int h() {
        return this.minItemToDisplay;
    }

    public final int hashCode() {
        int iD = l.d(l.b(this.minItemToDisplay, l.b(this.maxItemToDisplay, (this.widgetType.hashCode() + w.b(this.id.hashCode() * 31, 31, this.title)) * 31, 31), 31), 31, this.items);
        String str = this.leadingIcon;
        int iHashCode = (iD + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.subtitle;
        int iC = w.c((iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31, 31, this.isPreSearchRemovalFlow);
        AnalyticsData analyticsData = this.analyticsData;
        int iHashCode2 = (iC + (analyticsData == null ? 0 : analyticsData.hashCode())) * 31;
        String str3 = this.backgroundImage;
        int iHashCode3 = str3 != null ? str3.hashCode() : 0;
        return Integer.hashCode(this.rowCount) + ((this.alignment.hashCode() + ((iHashCode2 + iHashCode3) * 31)) * 31);
    }

    public final int i() {
        return this.rowCount;
    }

    public final String j() {
        return this.subtitle;
    }

    public final String k() {
        return this.title;
    }

    public final PreSearchQueryWidgetType l() {
        return this.widgetType;
    }

    public final boolean m() {
        return this.isPreSearchRemovalFlow;
    }

    public final String toString() {
        String str = this.id;
        String str2 = this.title;
        PreSearchQueryWidgetType preSearchQueryWidgetType = this.widgetType;
        int i2 = this.maxItemToDisplay;
        int i3 = this.minItemToDisplay;
        List<PreSearchQueryItem> list = this.items;
        String str3 = this.leadingIcon;
        String str4 = this.subtitle;
        boolean z = this.isPreSearchRemovalFlow;
        AnalyticsData analyticsData = this.analyticsData;
        String str5 = this.backgroundImage;
        LayoutAlignment layoutAlignment = this.alignment;
        int i4 = this.rowCount;
        StringBuilder sbW = w.w("PreSearchQueryList(id=", str, ", title=", str2, ", widgetType=");
        sbW.append(preSearchQueryWidgetType);
        sbW.append(", maxItemToDisplay=");
        sbW.append(i2);
        sbW.append(", minItemToDisplay=");
        sbW.append(i3);
        sbW.append(", items=");
        sbW.append(list);
        sbW.append(", leadingIcon=");
        androidx.compose.ui.unit.a.z(sbW, str3, ", subtitle=", str4, ", isPreSearchRemovalFlow=");
        sbW.append(z);
        sbW.append(", analyticsData=");
        sbW.append(analyticsData);
        sbW.append(", backgroundImage=");
        sbW.append(str5);
        sbW.append(", alignment=");
        sbW.append(layoutAlignment);
        sbW.append(", rowCount=");
        return l.r(sbW, i4, ")");
    }
}
