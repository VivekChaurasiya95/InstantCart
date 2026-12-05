package in.swiggy.android.track.v4.data.orderitemscallout.model;

import com.swiggy.assure.v1.x0;
import com.swiggy.gandalf.widgets.v2.StylizedText;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final StylizedText f66562a;
    public final in.swiggy.android.tejas.feature.superbutton.model.a b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final AnalyticsData f66563c;

    public e(StylizedText stylizedText, in.swiggy.android.tejas.feature.superbutton.model.a aVar, AnalyticsData analyticsData) {
        this.f66562a = stylizedText;
        this.b = aVar;
        this.f66563c = analyticsData;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e)) {
            return false;
        }
        e eVar = (e) obj;
        return Intrinsics.e(this.f66562a, eVar.f66562a) && Intrinsics.e(this.b, eVar.b) && Intrinsics.e(this.f66563c, eVar.f66563c);
    }

    public final int hashCode() {
        StylizedText stylizedText = this.f66562a;
        int iHashCode = (stylizedText == null ? 0 : stylizedText.hashCode()) * 31;
        in.swiggy.android.tejas.feature.superbutton.model.a aVar = this.b;
        int iHashCode2 = (iHashCode + (aVar == null ? 0 : aVar.hashCode())) * 31;
        AnalyticsData analyticsData = this.f66563c;
        return iHashCode2 + (analyticsData != null ? analyticsData.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("OrderItemsFooterEntityData(message=");
        sb.append(this.f66562a);
        sb.append(", button=");
        sb.append(this.b);
        sb.append(", analyticsData=");
        return x0.m(sb, this.f66563c, ")");
    }
}
