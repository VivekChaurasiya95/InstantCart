package in.swiggy.android.tejas.feature.openboxdelivery.models;

import androidx.appcompat.widget.a1;
import defpackage.w;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.listing.grid.model.Padding;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class c {
    private final AnalyticsData analyticsContext;

    @NotNull
    private final String id;
    private final List<b> items;
    private final Padding padding;
    private final String primaryImageId;
    private final in.swiggy.android.tejas.feature.superbutton.model.a primaryValue;
    private final boolean showSummaryDivider;
    private final StylizedText subtitle;
    private final StylizedText summaryTitle;
    private final StylizedText title;

    public c(String str, ArrayList arrayList, StylizedText stylizedText, StylizedText stylizedText2, StylizedText stylizedText3, in.swiggy.android.tejas.feature.superbutton.model.a aVar, String str2, boolean z, AnalyticsData analyticsData, Padding padding) {
        str.getClass();
        this.id = str;
        this.items = arrayList;
        this.title = stylizedText;
        this.subtitle = stylizedText2;
        this.summaryTitle = stylizedText3;
        this.primaryValue = aVar;
        this.primaryImageId = str2;
        this.showSummaryDivider = z;
        this.analyticsContext = analyticsData;
        this.padding = padding;
    }

    public final String a() {
        return this.id;
    }

    public final List b() {
        return this.items;
    }

    public final Padding c() {
        return this.padding;
    }

    public final String d() {
        return this.primaryImageId;
    }

    public final in.swiggy.android.tejas.feature.superbutton.model.a e() {
        return this.primaryValue;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return Intrinsics.e(this.id, cVar.id) && Intrinsics.e(this.items, cVar.items) && Intrinsics.e(this.title, cVar.title) && Intrinsics.e(this.subtitle, cVar.subtitle) && Intrinsics.e(this.summaryTitle, cVar.summaryTitle) && Intrinsics.e(this.primaryValue, cVar.primaryValue) && Intrinsics.e(this.primaryImageId, cVar.primaryImageId) && this.showSummaryDivider == cVar.showSummaryDivider && Intrinsics.e(this.analyticsContext, cVar.analyticsContext) && Intrinsics.e(this.padding, cVar.padding);
    }

    public final boolean f() {
        return this.showSummaryDivider;
    }

    public final StylizedText g() {
        return this.subtitle;
    }

    public final StylizedText h() {
        return this.summaryTitle;
    }

    public final int hashCode() {
        int iHashCode = this.id.hashCode() * 31;
        List<b> list = this.items;
        int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
        StylizedText stylizedText = this.title;
        int iHashCode3 = (iHashCode2 + (stylizedText == null ? 0 : stylizedText.hashCode())) * 31;
        StylizedText stylizedText2 = this.subtitle;
        int iHashCode4 = (iHashCode3 + (stylizedText2 == null ? 0 : stylizedText2.hashCode())) * 31;
        StylizedText stylizedText3 = this.summaryTitle;
        int iHashCode5 = (iHashCode4 + (stylizedText3 == null ? 0 : stylizedText3.hashCode())) * 31;
        in.swiggy.android.tejas.feature.superbutton.model.a aVar = this.primaryValue;
        int iHashCode6 = (iHashCode5 + (aVar == null ? 0 : aVar.hashCode())) * 31;
        String str = this.primaryImageId;
        int iC = w.c((iHashCode6 + (str == null ? 0 : str.hashCode())) * 31, 31, this.showSummaryDivider);
        AnalyticsData analyticsData = this.analyticsContext;
        int iHashCode7 = (iC + (analyticsData == null ? 0 : analyticsData.hashCode())) * 31;
        Padding padding = this.padding;
        return iHashCode7 + (padding != null ? padding.hashCode() : 0);
    }

    public final StylizedText i() {
        return this.title;
    }

    public final String toString() {
        String str = this.id;
        List<b> list = this.items;
        StylizedText stylizedText = this.title;
        StylizedText stylizedText2 = this.subtitle;
        StylizedText stylizedText3 = this.summaryTitle;
        in.swiggy.android.tejas.feature.superbutton.model.a aVar = this.primaryValue;
        String str2 = this.primaryImageId;
        boolean z = this.showSummaryDivider;
        AnalyticsData analyticsData = this.analyticsContext;
        Padding padding = this.padding;
        StringBuilder sbQ = a1.q("TrackOBDListingData(id=", str, ", items=", list, ", title=");
        sbQ.append(stylizedText);
        sbQ.append(", subtitle=");
        sbQ.append(stylizedText2);
        sbQ.append(", summaryTitle=");
        sbQ.append(stylizedText3);
        sbQ.append(", primaryValue=");
        sbQ.append(aVar);
        sbQ.append(", primaryImageId=");
        androidx.compose.ui.unit.a.A(sbQ, str2, ", showSummaryDivider=", z, ", analyticsContext=");
        sbQ.append(analyticsData);
        sbQ.append(", padding=");
        sbQ.append(padding);
        sbQ.append(")");
        return sbQ.toString();
    }
}
