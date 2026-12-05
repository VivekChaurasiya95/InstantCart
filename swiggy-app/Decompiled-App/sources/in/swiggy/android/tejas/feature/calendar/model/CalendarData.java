package in.swiggy.android.tejas.feature.calendar.model;

import com.google.gson.annotations.SerializedName;
import com.payu.payuanalytics.analytics.utils.PayUAnalyticsConstant;
import defpackage.w;
import in.swiggy.android.tejas.commons.events.grid.model.EntityTileTextContainer;
import in.swiggy.android.tejas.commons.listing.cta.model.CTA;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001R\u001a\u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u0004\u001a\u0004\b\b\u0010\u0006R\u001c\u0010\t\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\u0004\u001a\u0004\b\n\u0010\u0006R\u001c\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0011\u001a\u00020\u00108\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u001c\u0010\u0015\u001a\u0004\u0018\u00010\u000b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0015\u0010\r\u001a\u0004\b\u0016\u0010\u000f¨\u0006\u0017"}, d2 = {"Lin/swiggy/android/tejas/feature/calendar/model/CalendarData;", "Ljava/io/Serializable;", "", EntityTileTextContainer.TITLE, "Ljava/lang/String;", "f", "()Ljava/lang/String;", "subTitle", "e", "buttonText", "a", "Lin/swiggy/android/tejas/commons/listing/cta/model/CTA;", "cta", "Lin/swiggy/android/tejas/commons/listing/cta/model/CTA;", "c", "()Lin/swiggy/android/tejas/commons/listing/cta/model/CTA;", "Lin/swiggy/android/tejas/feature/calendar/model/CalendarDetail;", "calendarDetail", "Lin/swiggy/android/tejas/feature/calendar/model/CalendarDetail;", "b", "()Lin/swiggy/android/tejas/feature/calendar/model/CalendarDetail;", "currentDayCta", PayUAnalyticsConstant.PA_CT_DATA_PARAM, "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class CalendarData implements Serializable {

    @SerializedName("buttonText")
    private final String buttonText;

    @SerializedName("calendarDetail")
    @NotNull
    private final CalendarDetail calendarDetail;

    @SerializedName("cta")
    private final CTA cta;

    @SerializedName("currentDayCta")
    private final CTA currentDayCta;

    @SerializedName("subTitle")
    private final String subTitle;

    @SerializedName(EntityTileTextContainer.TITLE)
    @NotNull
    private final String title;

    public CalendarData(String str, String str2, String str3, CTA cta, CalendarDetail calendarDetail, CTA cta2) {
        str.getClass();
        this.title = str;
        this.subTitle = str2;
        this.buttonText = str3;
        this.cta = cta;
        this.calendarDetail = calendarDetail;
        this.currentDayCta = cta2;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final String getButtonText() {
        return this.buttonText;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final CalendarDetail getCalendarDetail() {
        return this.calendarDetail;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final CTA getCta() {
        return this.cta;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final CTA getCurrentDayCta() {
        return this.currentDayCta;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final String getSubTitle() {
        return this.subTitle;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CalendarData)) {
            return false;
        }
        CalendarData calendarData = (CalendarData) obj;
        return Intrinsics.e(this.title, calendarData.title) && Intrinsics.e(this.subTitle, calendarData.subTitle) && Intrinsics.e(this.buttonText, calendarData.buttonText) && Intrinsics.e(this.cta, calendarData.cta) && Intrinsics.e(this.calendarDetail, calendarData.calendarDetail) && Intrinsics.e(this.currentDayCta, calendarData.currentDayCta);
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    public final int hashCode() {
        int iHashCode = this.title.hashCode() * 31;
        String str = this.subTitle;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.buttonText;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        CTA cta = this.cta;
        int iHashCode4 = (this.calendarDetail.hashCode() + ((iHashCode3 + (cta == null ? 0 : cta.hashCode())) * 31)) * 31;
        CTA cta2 = this.currentDayCta;
        return iHashCode4 + (cta2 != null ? cta2.hashCode() : 0);
    }

    public final String toString() {
        String str = this.title;
        String str2 = this.subTitle;
        String str3 = this.buttonText;
        CTA cta = this.cta;
        CalendarDetail calendarDetail = this.calendarDetail;
        CTA cta2 = this.currentDayCta;
        StringBuilder sbW = w.w("CalendarData(title=", str, ", subTitle=", str2, ", buttonText=");
        sbW.append(str3);
        sbW.append(", cta=");
        sbW.append(cta);
        sbW.append(", calendarDetail=");
        sbW.append(calendarDetail);
        sbW.append(", currentDayCta=");
        sbW.append(cta2);
        sbW.append(")");
        return sbW.toString();
    }
}
