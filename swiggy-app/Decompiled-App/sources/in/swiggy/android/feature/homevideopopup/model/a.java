package in.swiggy.android.feature.homevideopopup.model;

import androidx.camera.camera2.internal.l;
import com.google.gson.annotations.SerializedName;
import com.payu.payuanalytics.analytics.utils.PayUAnalyticsConstant;
import defpackage.w;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001:\u0001\u0003R\u001a\u0010\u0007\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u001a\u0010\n\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u0004\u001a\u0004\b\t\u0010\u0006R\u001a\u0010\u0010\u001a\u00020\u000b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000fR\"\u0010\u0017\u001a\n\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u00118\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016¨\u0006\u0018"}, d2 = {"Lin/swiggy/android/feature/homevideopopup/model/a;", "", "", "a", "Ljava/lang/String;", "getVideoUrl", "()Ljava/lang/String;", "videoUrl", "b", "getVideoKey", "videoKey", "", "c", "I", "getMaxVideoShowCount", "()I", "maxVideoShowCount", "", "Lin/swiggy/android/feature/homevideopopup/model/a$a;", PayUAnalyticsConstant.PA_CT_DATA_PARAM, "Ljava/util/List;", "getCta", "()Ljava/util/List;", "cta", "commonapp"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    @SerializedName("videoURL")
    @NotNull
    private final String videoUrl;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @SerializedName("videoKey")
    @NotNull
    private final String videoKey;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    @SerializedName("videoMaxShownCount")
    private final int maxVideoShowCount;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    @SerializedName("cta")
    private final List<C0072a> cta;

    /* JADX INFO: renamed from: in.swiggy.android.feature.homevideopopup.model.a$a, reason: collision with other inner class name */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u000f\b\u0087\b\u0018\u00002\u00020\u0001R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u001c\u0010\r\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\fR\u001c\u0010\u0010\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000e\u0010\n\u001a\u0004\b\u000f\u0010\fR\u001a\u0010\u0013\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0011\u0010\u0004\u001a\u0004\b\u0012\u0010\u0006R\u001c\u0010\u0016\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0014\u0010\u0004\u001a\u0004\b\u0015\u0010\u0006¨\u0006\u0017"}, d2 = {"Lin/swiggy/android/feature/homevideopopup/model/a$a;", "", "", "a", "Ljava/lang/String;", "getCta", "()Ljava/lang/String;", "cta", "", "b", "Ljava/lang/Long;", "getStartTime", "()Ljava/lang/Long;", "startTime", "c", "getEndTime", "endTime", PayUAnalyticsConstant.PA_CT_DATA_PARAM, "getCtaType", "ctaType", "e", "getCtaLink", "ctaLink", "commonapp"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class C0072a {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        @SerializedName("ctaText")
        private final String cta;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        @SerializedName("startTime")
        private final Long startTime;

        /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
        @SerializedName("endTime")
        private final Long endTime;

        /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
        @SerializedName("ctaType")
        @NotNull
        private final String ctaType;

        /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
        @SerializedName("ctaLink")
        private final String ctaLink;

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof C0072a)) {
                return false;
            }
            C0072a c0072a = (C0072a) obj;
            return Intrinsics.e(this.cta, c0072a.cta) && Intrinsics.e(this.startTime, c0072a.startTime) && Intrinsics.e(this.endTime, c0072a.endTime) && Intrinsics.e(this.ctaType, c0072a.ctaType) && Intrinsics.e(this.ctaLink, c0072a.ctaLink);
        }

        public final int hashCode() {
            String str = this.cta;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            Long l2 = this.startTime;
            int iHashCode2 = (iHashCode + (l2 == null ? 0 : l2.hashCode())) * 31;
            Long l3 = this.endTime;
            int iB = w.b((iHashCode2 + (l3 == null ? 0 : l3.hashCode())) * 31, 31, this.ctaType);
            String str2 = this.ctaLink;
            return iB + (str2 != null ? str2.hashCode() : 0);
        }

        public final String toString() {
            String str = this.cta;
            Long l2 = this.startTime;
            Long l3 = this.endTime;
            String str2 = this.ctaType;
            String str3 = this.ctaLink;
            StringBuilder sb = new StringBuilder("Cta(cta=");
            sb.append(str);
            sb.append(", startTime=");
            sb.append(l2);
            sb.append(", endTime=");
            sb.append(l3);
            sb.append(", ctaType=");
            sb.append(str2);
            sb.append(", ctaLink=");
            return l.v(sb, str3, ")");
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return Intrinsics.e(this.videoUrl, aVar.videoUrl) && Intrinsics.e(this.videoKey, aVar.videoKey) && this.maxVideoShowCount == aVar.maxVideoShowCount && Intrinsics.e(this.cta, aVar.cta);
    }

    public final int hashCode() {
        int iB = l.b(this.maxVideoShowCount, w.b(this.videoUrl.hashCode() * 31, 31, this.videoKey), 31);
        List<C0072a> list = this.cta;
        return iB + (list == null ? 0 : list.hashCode());
    }

    public final String toString() {
        String str = this.videoUrl;
        String str2 = this.videoKey;
        int i2 = this.maxVideoShowCount;
        List<C0072a> list = this.cta;
        StringBuilder sbW = w.w("VideoData(videoUrl=", str, ", videoKey=", str2, ", maxVideoShowCount=");
        sbW.append(i2);
        sbW.append(", cta=");
        sbW.append(list);
        sbW.append(")");
        return sbW.toString();
    }
}
