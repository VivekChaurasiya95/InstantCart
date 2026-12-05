package in.swiggy.android.tejas.oldapi.models;

import com.google.gson.annotations.SerializedName;
import com.swiggy.assure.v1.x0;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.listing.cta.model.CTA;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001R$\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR$\u0010\n\u001a\u0004\u0018\u00010\t8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR$\u0010\u0010\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0010\u0010\u0004\u001a\u0004\b\u0011\u0010\u0006\"\u0004\b\u0012\u0010\bR$\u0010\u0013\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0013\u0010\u0004\u001a\u0004\b\u0014\u0010\u0006\"\u0004\b\u0015\u0010\bR$\u0010\u0017\u001a\u0004\u0018\u00010\u00168\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001c¨\u0006\u001d"}, d2 = {"Lin/swiggy/android/tejas/oldapi/models/b;", "", "", "bannerId", "Ljava/lang/String;", "getBannerId", "()Ljava/lang/String;", "setBannerId", "(Ljava/lang/String;)V", "Lin/swiggy/android/tejas/commons/listing/cta/model/CTA;", "bannerCta", "Lin/swiggy/android/tejas/commons/listing/cta/model/CTA;", "getBannerCta", "()Lin/swiggy/android/tejas/commons/listing/cta/model/CTA;", "setBannerCta", "(Lin/swiggy/android/tejas/commons/listing/cta/model/CTA;)V", "creativeId", "getCreativeId", "setCreativeId", "entityType", "getEntityType", "setEntityType", "Lin/swiggy/android/tejas/commons/listing/analytics/model/AnalyticsData;", "analytics", "Lin/swiggy/android/tejas/commons/listing/analytics/model/AnalyticsData;", "getAnalytics", "()Lin/swiggy/android/tejas/commons/listing/analytics/model/AnalyticsData;", "setAnalytics", "(Lin/swiggy/android/tejas/commons/listing/analytics/model/AnalyticsData;)V", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class b {

    @SerializedName("id")
    private String bannerId = null;

    @SerializedName("cta")
    private CTA bannerCta = null;

    @SerializedName("creativeId")
    private String creativeId = null;

    @SerializedName("entityType")
    private String entityType = null;

    @SerializedName("analytics")
    private AnalyticsData analytics = null;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return Intrinsics.e(this.bannerId, bVar.bannerId) && Intrinsics.e(this.bannerCta, bVar.bannerCta) && Intrinsics.e(this.creativeId, bVar.creativeId) && Intrinsics.e(this.entityType, bVar.entityType) && Intrinsics.e(this.analytics, bVar.analytics);
    }

    public final int hashCode() {
        String str = this.bannerId;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        CTA cta = this.bannerCta;
        int iHashCode2 = (iHashCode + (cta == null ? 0 : cta.hashCode())) * 31;
        String str2 = this.creativeId;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.entityType;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        AnalyticsData analyticsData = this.analytics;
        return iHashCode4 + (analyticsData != null ? analyticsData.hashCode() : 0);
    }

    public final String toString() {
        String str = this.bannerId;
        CTA cta = this.bannerCta;
        String str2 = this.creativeId;
        String str3 = this.entityType;
        AnalyticsData analyticsData = this.analytics;
        StringBuilder sb = new StringBuilder("BannerItem(bannerId=");
        sb.append(str);
        sb.append(", bannerCta=");
        sb.append(cta);
        sb.append(", creativeId=");
        androidx.compose.ui.unit.a.z(sb, str2, ", entityType=", str3, ", analytics=");
        return x0.m(sb, analyticsData, ")");
    }
}
