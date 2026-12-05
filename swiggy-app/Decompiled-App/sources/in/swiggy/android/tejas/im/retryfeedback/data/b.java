package in.swiggy.android.tejas.im.retryfeedback.data;

import androidx.camera.camera2.internal.l;
import defpackage.w;
import in.swiggy.android.tejas.commons.feature.listing.presearchquery.model.PreSearchQueryItem;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class b {
    private final AnalyticsData analytics;
    private final a filterTextGradient;

    @NotNull
    private final List<PreSearchQueryItem> filtersList;

    @NotNull
    private final RetryFilterType filtersType;
    private final int maxItemsInRow;
    private final int minItemsInRow;

    @NotNull
    private final String subTitle;

    @NotNull
    private final String title;

    public b(String str, String str2, RetryFilterType retryFilterType, a aVar, int i2, int i3, ArrayList arrayList, AnalyticsData analyticsData) {
        str.getClass();
        str2.getClass();
        retryFilterType.getClass();
        this.title = str;
        this.subTitle = str2;
        this.filtersType = retryFilterType;
        this.filterTextGradient = aVar;
        this.minItemsInRow = i2;
        this.maxItemsInRow = i3;
        this.filtersList = arrayList;
        this.analytics = analyticsData;
    }

    public final AnalyticsData a() {
        return this.analytics;
    }

    public final List b() {
        return this.filtersList;
    }

    public final RetryFilterType c() {
        return this.filtersType;
    }

    public final String d() {
        return this.subTitle;
    }

    public final String e() {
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
        return Intrinsics.e(this.title, bVar.title) && Intrinsics.e(this.subTitle, bVar.subTitle) && this.filtersType == bVar.filtersType && Intrinsics.e(this.filterTextGradient, bVar.filterTextGradient) && this.minItemsInRow == bVar.minItemsInRow && this.maxItemsInRow == bVar.maxItemsInRow && Intrinsics.e(this.filtersList, bVar.filtersList) && Intrinsics.e(this.analytics, bVar.analytics);
    }

    public final int hashCode() {
        int iHashCode = (this.filtersType.hashCode() + w.b(this.title.hashCode() * 31, 31, this.subTitle)) * 31;
        a aVar = this.filterTextGradient;
        int iD = l.d(l.b(this.maxItemsInRow, l.b(this.minItemsInRow, (iHashCode + (aVar == null ? 0 : aVar.hashCode())) * 31, 31), 31), 31, this.filtersList);
        AnalyticsData analyticsData = this.analytics;
        return iD + (analyticsData != null ? analyticsData.hashCode() : 0);
    }

    public final String toString() {
        String str = this.title;
        String str2 = this.subTitle;
        RetryFilterType retryFilterType = this.filtersType;
        a aVar = this.filterTextGradient;
        int i2 = this.minItemsInRow;
        int i3 = this.maxItemsInRow;
        List<PreSearchQueryItem> list = this.filtersList;
        AnalyticsData analyticsData = this.analytics;
        StringBuilder sbW = w.w("RetryFeedbackWidget(title=", str, ", subTitle=", str2, ", filtersType=");
        sbW.append(retryFilterType);
        sbW.append(", filterTextGradient=");
        sbW.append(aVar);
        sbW.append(", minItemsInRow=");
        l.B(i2, i3, ", maxItemsInRow=", ", filtersList=", sbW);
        sbW.append(list);
        sbW.append(", analytics=");
        sbW.append(analyticsData);
        sbW.append(")");
        return sbW.toString();
    }
}
