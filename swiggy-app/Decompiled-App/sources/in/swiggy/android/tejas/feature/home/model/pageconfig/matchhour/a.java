package in.swiggy.android.tejas.feature.home.model.pageconfig.matchhour;

import com.swiggy.gandalf.widgets.v2.IplFloatyWidget;
import com.swiggy.platform.shared.marketplace.v1.BusinessLine;
import defpackage.w;
import in.swiggy.android.tejas.commons.feature.home.model.FrequencyCapping;
import in.swiggy.android.tejas.commons.feature.home.model.pageconfig.HomePopup;
import in.swiggy.android.tejas.commons.listing.cta.model.CTA;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class a extends HomePopup {
    private final String bannerId;

    @NotNull
    private final BusinessLine businessLine;
    private final CTA ctaAction;

    @NotNull
    private final String entityId;

    @NotNull
    private final String entityType;

    @NotNull
    private final IplFloatyWidget.FloatyType floatyType;
    private final FrequencyCapping frequencyCapping;
    private final boolean hideTimer;
    private final d iplPollingConfig;

    @NotNull
    private final e iplPopupConfig;

    @NotNull
    private final String offerCallout;
    private final Long offerEndTimeStamp;

    @NotNull
    private final String widgetId;

    public a(String str, CTA cta, String str2, e eVar, d dVar, Long l2, String str3, IplFloatyWidget.FloatyType floatyType, BusinessLine businessLine, boolean z, String str4, String str5, FrequencyCapping frequencyCapping) {
        str.getClass();
        str2.getClass();
        floatyType.getClass();
        businessLine.getClass();
        str4.getClass();
        str5.getClass();
        this.widgetId = str;
        this.ctaAction = cta;
        this.offerCallout = str2;
        this.iplPopupConfig = eVar;
        this.iplPollingConfig = dVar;
        this.offerEndTimeStamp = l2;
        this.bannerId = str3;
        this.floatyType = floatyType;
        this.businessLine = businessLine;
        this.hideTimer = z;
        this.entityId = str4;
        this.entityType = str5;
        this.frequencyCapping = frequencyCapping;
    }

    public final String b() {
        return this.bannerId;
    }

    public final BusinessLine c() {
        return this.businessLine;
    }

    public final CTA d() {
        return this.ctaAction;
    }

    public final String e() {
        return this.entityId;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return Intrinsics.e(this.widgetId, aVar.widgetId) && Intrinsics.e(this.ctaAction, aVar.ctaAction) && Intrinsics.e(this.offerCallout, aVar.offerCallout) && Intrinsics.e(this.iplPopupConfig, aVar.iplPopupConfig) && Intrinsics.e(this.iplPollingConfig, aVar.iplPollingConfig) && Intrinsics.e(this.offerEndTimeStamp, aVar.offerEndTimeStamp) && Intrinsics.e(this.bannerId, aVar.bannerId) && Intrinsics.e(this.floatyType, aVar.floatyType) && Intrinsics.e(this.businessLine, aVar.businessLine) && this.hideTimer == aVar.hideTimer && Intrinsics.e(this.entityId, aVar.entityId) && Intrinsics.e(this.entityType, aVar.entityType) && Intrinsics.e(this.frequencyCapping, aVar.frequencyCapping);
    }

    public final IplFloatyWidget.FloatyType f() {
        return this.floatyType;
    }

    public final boolean g() {
        return this.hideTimer;
    }

    public final String getEntityType() {
        return this.entityType;
    }

    public final FrequencyCapping getFrequencyCapping() {
        return this.frequencyCapping;
    }

    public final String getWidgetId() {
        return this.widgetId;
    }

    public final d h() {
        return this.iplPollingConfig;
    }

    public final int hashCode() {
        int iHashCode = this.widgetId.hashCode() * 31;
        CTA cta = this.ctaAction;
        int iHashCode2 = (this.iplPopupConfig.hashCode() + w.b((iHashCode + (cta == null ? 0 : cta.hashCode())) * 31, 31, this.offerCallout)) * 31;
        d dVar = this.iplPollingConfig;
        int iHashCode3 = (iHashCode2 + (dVar == null ? 0 : dVar.hashCode())) * 31;
        Long l2 = this.offerEndTimeStamp;
        int iHashCode4 = (iHashCode3 + (l2 == null ? 0 : l2.hashCode())) * 31;
        String str = this.bannerId;
        int iB = w.b(w.b(w.c((this.businessLine.hashCode() + ((this.floatyType.hashCode() + ((iHashCode4 + (str == null ? 0 : str.hashCode())) * 31)) * 31)) * 31, 31, this.hideTimer), 31, this.entityId), 31, this.entityType);
        FrequencyCapping frequencyCapping = this.frequencyCapping;
        return iB + (frequencyCapping != null ? frequencyCapping.hashCode() : 0);
    }

    public final e i() {
        return this.iplPopupConfig;
    }

    public final String j() {
        return this.offerCallout;
    }

    public final Long k() {
        return this.offerEndTimeStamp;
    }

    public final String toString() {
        String str = this.widgetId;
        CTA cta = this.ctaAction;
        String str2 = this.offerCallout;
        e eVar = this.iplPopupConfig;
        d dVar = this.iplPollingConfig;
        Long l2 = this.offerEndTimeStamp;
        String str3 = this.bannerId;
        IplFloatyWidget.FloatyType floatyType = this.floatyType;
        BusinessLine businessLine = this.businessLine;
        boolean z = this.hideTimer;
        String str4 = this.entityId;
        String str5 = this.entityType;
        FrequencyCapping frequencyCapping = this.frequencyCapping;
        StringBuilder sb = new StringBuilder("IPLFloatyWidget(widgetId=");
        sb.append(str);
        sb.append(", ctaAction=");
        sb.append(cta);
        sb.append(", offerCallout=");
        sb.append(str2);
        sb.append(", iplPopupConfig=");
        sb.append(eVar);
        sb.append(", iplPollingConfig=");
        sb.append(dVar);
        sb.append(", offerEndTimeStamp=");
        sb.append(l2);
        sb.append(", bannerId=");
        sb.append(str3);
        sb.append(", floatyType=");
        sb.append(floatyType);
        sb.append(", businessLine=");
        sb.append(businessLine);
        sb.append(", hideTimer=");
        sb.append(z);
        sb.append(", entityId=");
        androidx.compose.ui.unit.a.z(sb, str4, ", entityType=", str5, ", frequencyCapping=");
        sb.append(frequencyCapping);
        sb.append(")");
        return sb.toString();
    }
}
