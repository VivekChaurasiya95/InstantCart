package in.swiggy.android.tejas.commons.reminderWidgetV2.models;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
public final class a {
    private final b bookingDetails;
    private final String businessLine;

    public a(String str, b bVar) {
        this.businessLine = str;
        this.bookingDetails = bVar;
    }

    public final b a() {
        return this.bookingDetails;
    }

    public final String b() {
        return this.businessLine;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return Intrinsics.e(this.businessLine, aVar.businessLine) && Intrinsics.e(this.bookingDetails, aVar.bookingDetails);
    }

    public final int hashCode() {
        String str = this.businessLine;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        b bVar = this.bookingDetails;
        return iHashCode + (bVar != null ? bVar.hashCode() : 0);
    }

    public final String toString() {
        return "AnalyticsDataInfo(businessLine=" + this.businessLine + ", bookingDetails=" + this.bookingDetails + ")";
    }
}
