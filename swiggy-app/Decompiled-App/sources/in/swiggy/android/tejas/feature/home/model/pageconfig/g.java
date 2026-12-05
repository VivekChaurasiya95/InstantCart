package in.swiggy.android.tejas.feature.home.model.pageconfig;

import defpackage.w;
import in.swiggy.android.tejas.commons.feature.home.model.FrequencyCapping;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.listing.cta.model.CTA;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class g {
    private final AnalyticsData analytics;
    private final CTA cta;

    @NotNull
    private final String entityType;
    private final FrequencyCapping frequencyCapping;

    @NotNull
    private String id;
    private final int maxCount;
    private final Map<String, String> meta_info;

    @NotNull
    private final String videoId;

    public g(String str, String str2, String str3, int i2, CTA cta, Map map, FrequencyCapping frequencyCapping, AnalyticsData analyticsData) {
        str.getClass();
        str3.getClass();
        this.id = str;
        this.videoId = str2;
        this.entityType = str3;
        this.maxCount = i2;
        this.cta = cta;
        this.meta_info = map;
        this.frequencyCapping = frequencyCapping;
        this.analytics = analyticsData;
    }

    public final AnalyticsData a() {
        return this.analytics;
    }

    public final CTA b() {
        return this.cta;
    }

    public final String c() {
        return this.entityType;
    }

    public final FrequencyCapping d() {
        return this.frequencyCapping;
    }

    public final String e() {
        return this.id;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof g)) {
            return false;
        }
        g gVar = (g) obj;
        return Intrinsics.e(this.id, gVar.id) && Intrinsics.e(this.videoId, gVar.videoId) && Intrinsics.e(this.entityType, gVar.entityType) && this.maxCount == gVar.maxCount && Intrinsics.e(this.cta, gVar.cta) && Intrinsics.e(this.meta_info, gVar.meta_info) && Intrinsics.e(this.frequencyCapping, gVar.frequencyCapping) && Intrinsics.e(this.analytics, gVar.analytics);
    }

    public final int f() {
        return this.maxCount;
    }

    public final Map g() {
        return this.meta_info;
    }

    public final String h() {
        return this.videoId;
    }

    public final int hashCode() {
        int iB = androidx.camera.camera2.internal.l.b(this.maxCount, w.b(w.b(this.id.hashCode() * 31, 31, this.videoId), 31, this.entityType), 31);
        CTA cta = this.cta;
        int iHashCode = (iB + (cta == null ? 0 : cta.hashCode())) * 31;
        Map<String, String> map = this.meta_info;
        int iHashCode2 = (iHashCode + (map == null ? 0 : map.hashCode())) * 31;
        FrequencyCapping frequencyCapping = this.frequencyCapping;
        int iHashCode3 = (iHashCode2 + (frequencyCapping == null ? 0 : frequencyCapping.hashCode())) * 31;
        AnalyticsData analyticsData = this.analytics;
        return iHashCode3 + (analyticsData != null ? analyticsData.hashCode() : 0);
    }

    public final void i(String str) {
        this.id = str;
    }

    public final String toString() {
        String str = this.id;
        String str2 = this.videoId;
        String str3 = this.entityType;
        int i2 = this.maxCount;
        CTA cta = this.cta;
        Map<String, String> map = this.meta_info;
        FrequencyCapping frequencyCapping = this.frequencyCapping;
        AnalyticsData analyticsData = this.analytics;
        StringBuilder sbW = w.w("Videos(id=", str, ", videoId=", str2, ", entityType=");
        androidx.compose.ui.unit.a.y(sbW, str3, ", maxCount=", i2, ", cta=");
        sbW.append(cta);
        sbW.append(", meta_info=");
        sbW.append(map);
        sbW.append(", frequencyCapping=");
        sbW.append(frequencyCapping);
        sbW.append(", analytics=");
        sbW.append(analyticsData);
        sbW.append(")");
        return sbW.toString();
    }
}
