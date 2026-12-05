package in.swiggy.android.tejas.superV2.collection;

import androidx.camera.camera2.internal.l;
import com.google.gson.annotations.SerializedName;
import com.payu.payuanalytics.analytics.utils.PayUAnalyticsConstant;
import defpackage.w;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u000f\b\u0086\b\u0018\u00002\u00020\u0001R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u001c\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000bR\u001c\u0010\f\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\f\u0010\t\u001a\u0004\b\r\u0010\u000bR\"\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u000e8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\"\u0010\u0014\u001a\n\u0012\u0004\u0012\u00020\u0013\u0018\u00010\u000e8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0014\u0010\u0010\u001a\u0004\b\u0015\u0010\u0012R\u001c\u0010\u0017\u001a\u0004\u0018\u00010\u00168\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u001c\u0010\u001c\u001a\u0004\u0018\u00010\u001b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\u0019\u0010 \u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b \u0010\t\u001a\u0004\b!\u0010\u000bR\u0019\u0010\"\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b\"\u0010\t\u001a\u0004\b#\u0010\u000bR\u0019\u0010$\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b$\u0010\t\u001a\u0004\b%\u0010\u000bR\u0019\u0010&\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b&\u0010\t\u001a\u0004\b'\u0010\u000bR\u0019\u0010(\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b(\u0010\t\u001a\u0004\b)\u0010\u000bR\u0017\u0010+\u001a\u00020*8\u0006¢\u0006\f\n\u0004\b+\u0010,\u001a\u0004\b-\u0010.R\u0019\u0010/\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b/\u0010\t\u001a\u0004\b0\u0010\u000bR\u0019\u00101\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b1\u0010\t\u001a\u0004\b2\u0010\u000bR\u0019\u00103\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b3\u0010\t\u001a\u0004\b4\u0010\u000bR\u0019\u00105\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b5\u0010\t\u001a\u0004\b6\u0010\u000bR\u0019\u00107\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b7\u0010\t\u001a\u0004\b8\u0010\u000b¨\u00069"}, d2 = {"Lin/swiggy/android/tejas/superV2/collection/g;", "", "", "id", "Ljava/lang/Long;", PayUAnalyticsConstant.PA_CT_DATA_PARAM, "()Ljava/lang/Long;", "", "name", "Ljava/lang/String;", "getName", "()Ljava/lang/String;", "tag", "getTag", "", "savings", "Ljava/util/List;", "getSavings", "()Ljava/util/List;", "Lin/swiggy/android/tejas/superV2/collection/e;", "benefits", "getBenefits", "Lin/swiggy/android/tejas/superV2/collection/f;", "copy", "Lin/swiggy/android/tejas/superV2/collection/f;", "getCopy", "()Lin/swiggy/android/tejas/superV2/collection/f;", "Lin/swiggy/android/tejas/superV2/collection/h;", "upgradeComments", "Lin/swiggy/android/tejas/superV2/collection/h;", "getUpgradeComments", "()Lin/swiggy/android/tejas/superV2/collection/h;", "duration", "c", "priceComm", "j", "priceCommSubtitle", "k", "priceComPerMonth", "i", "badgeText", "a", "", "isRecommended", "Z", "l", "()Z", in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.BADGE_TYPE, "b", "planFooter", "e", "planOfferHeaderText", "g", "planOfferHeaderBgColor", "f", "planOfferHeaderTextColor", "h", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class g {
    private final String badgeText;
    private final String badgeType;

    @SerializedName("benefits")
    private final List<e> benefits;

    @SerializedName("copy")
    private final f copy;
    private final String duration;

    @SerializedName("id")
    private final Long id;
    private final boolean isRecommended;

    @SerializedName("name")
    private final String name;
    private final String planFooter;
    private final String planOfferHeaderBgColor;
    private final String planOfferHeaderText;
    private final String planOfferHeaderTextColor;
    private final String priceComPerMonth;
    private final String priceComm;
    private final String priceCommSubtitle;

    @SerializedName("savings")
    private final List<String> savings;

    @SerializedName("tag")
    private final String tag;

    @SerializedName("upgrade_comms")
    private final h upgradeComments;

    public g(Long l2, String str, String str2, ArrayList arrayList, ArrayList arrayList2, f fVar, h hVar, String str3, String str4, String str5, String str6, String str7, boolean z, String str8, String str9, String str10, String str11, String str12) {
        this.id = l2;
        this.name = str;
        this.tag = str2;
        this.savings = arrayList;
        this.benefits = arrayList2;
        this.copy = fVar;
        this.upgradeComments = hVar;
        this.duration = str3;
        this.priceComm = str4;
        this.priceCommSubtitle = str5;
        this.priceComPerMonth = str6;
        this.badgeText = str7;
        this.isRecommended = z;
        this.badgeType = str8;
        this.planFooter = str9;
        this.planOfferHeaderText = str10;
        this.planOfferHeaderBgColor = str11;
        this.planOfferHeaderTextColor = str12;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final String getBadgeText() {
        return this.badgeText;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getBadgeType() {
        return this.badgeType;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final String getDuration() {
        return this.duration;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final Long getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final String getPlanFooter() {
        return this.planFooter;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof g)) {
            return false;
        }
        g gVar = (g) obj;
        return Intrinsics.e(this.id, gVar.id) && Intrinsics.e(this.name, gVar.name) && Intrinsics.e(this.tag, gVar.tag) && Intrinsics.e(this.savings, gVar.savings) && Intrinsics.e(this.benefits, gVar.benefits) && Intrinsics.e(this.copy, gVar.copy) && Intrinsics.e(this.upgradeComments, gVar.upgradeComments) && Intrinsics.e(this.duration, gVar.duration) && Intrinsics.e(this.priceComm, gVar.priceComm) && Intrinsics.e(this.priceCommSubtitle, gVar.priceCommSubtitle) && Intrinsics.e(this.priceComPerMonth, gVar.priceComPerMonth) && Intrinsics.e(this.badgeText, gVar.badgeText) && this.isRecommended == gVar.isRecommended && Intrinsics.e(this.badgeType, gVar.badgeType) && Intrinsics.e(this.planFooter, gVar.planFooter) && Intrinsics.e(this.planOfferHeaderText, gVar.planOfferHeaderText) && Intrinsics.e(this.planOfferHeaderBgColor, gVar.planOfferHeaderBgColor) && Intrinsics.e(this.planOfferHeaderTextColor, gVar.planOfferHeaderTextColor);
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final String getPlanOfferHeaderBgColor() {
        return this.planOfferHeaderBgColor;
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public final String getPlanOfferHeaderText() {
        return this.planOfferHeaderText;
    }

    /* JADX INFO: renamed from: h, reason: from getter */
    public final String getPlanOfferHeaderTextColor() {
        return this.planOfferHeaderTextColor;
    }

    public final int hashCode() {
        Long l2 = this.id;
        int iHashCode = (l2 == null ? 0 : l2.hashCode()) * 31;
        String str = this.name;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.tag;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        List<String> list = this.savings;
        int iHashCode4 = (iHashCode3 + (list == null ? 0 : list.hashCode())) * 31;
        List<e> list2 = this.benefits;
        int iHashCode5 = (iHashCode4 + (list2 == null ? 0 : list2.hashCode())) * 31;
        f fVar = this.copy;
        int iHashCode6 = (iHashCode5 + (fVar == null ? 0 : fVar.hashCode())) * 31;
        h hVar = this.upgradeComments;
        int iHashCode7 = (iHashCode6 + (hVar == null ? 0 : hVar.hashCode())) * 31;
        String str3 = this.duration;
        int iHashCode8 = (iHashCode7 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.priceComm;
        int iHashCode9 = (iHashCode8 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.priceCommSubtitle;
        int iHashCode10 = (iHashCode9 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.priceComPerMonth;
        int iHashCode11 = (iHashCode10 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.badgeText;
        int iC = w.c((iHashCode11 + (str7 == null ? 0 : str7.hashCode())) * 31, 31, this.isRecommended);
        String str8 = this.badgeType;
        int iHashCode12 = (iC + (str8 == null ? 0 : str8.hashCode())) * 31;
        String str9 = this.planFooter;
        int iHashCode13 = (iHashCode12 + (str9 == null ? 0 : str9.hashCode())) * 31;
        String str10 = this.planOfferHeaderText;
        int iHashCode14 = (iHashCode13 + (str10 == null ? 0 : str10.hashCode())) * 31;
        String str11 = this.planOfferHeaderBgColor;
        int iHashCode15 = (iHashCode14 + (str11 == null ? 0 : str11.hashCode())) * 31;
        String str12 = this.planOfferHeaderTextColor;
        return iHashCode15 + (str12 != null ? str12.hashCode() : 0);
    }

    /* JADX INFO: renamed from: i, reason: from getter */
    public final String getPriceComPerMonth() {
        return this.priceComPerMonth;
    }

    /* JADX INFO: renamed from: j, reason: from getter */
    public final String getPriceComm() {
        return this.priceComm;
    }

    /* JADX INFO: renamed from: k, reason: from getter */
    public final String getPriceCommSubtitle() {
        return this.priceCommSubtitle;
    }

    /* JADX INFO: renamed from: l, reason: from getter */
    public final boolean getIsRecommended() {
        return this.isRecommended;
    }

    public final String toString() {
        Long l2 = this.id;
        String str = this.name;
        String str2 = this.tag;
        List<String> list = this.savings;
        List<e> list2 = this.benefits;
        f fVar = this.copy;
        h hVar = this.upgradeComments;
        String str3 = this.duration;
        String str4 = this.priceComm;
        String str5 = this.priceCommSubtitle;
        String str6 = this.priceComPerMonth;
        String str7 = this.badgeText;
        boolean z = this.isRecommended;
        String str8 = this.badgeType;
        String str9 = this.planFooter;
        String str10 = this.planOfferHeaderText;
        String str11 = this.planOfferHeaderBgColor;
        String str12 = this.planOfferHeaderTextColor;
        StringBuilder sb = new StringBuilder("SuperV2MastHeadPlan(id=");
        sb.append(l2);
        sb.append(", name=");
        sb.append(str);
        sb.append(", tag=");
        androidx.activity.a.A(sb, str2, ", savings=", list, ", benefits=");
        sb.append(list2);
        sb.append(", copy=");
        sb.append(fVar);
        sb.append(", upgradeComments=");
        sb.append(hVar);
        sb.append(", duration=");
        sb.append(str3);
        sb.append(", priceComm=");
        androidx.compose.ui.unit.a.z(sb, str4, ", priceCommSubtitle=", str5, ", priceComPerMonth=");
        androidx.compose.ui.unit.a.z(sb, str6, ", badgeText=", str7, ", isRecommended=");
        androidx.compose.ui.unit.a.B(sb, z, ", badgeType=", str8, ", planFooter=");
        androidx.compose.ui.unit.a.z(sb, str9, ", planOfferHeaderText=", str10, ", planOfferHeaderBgColor=");
        return l.w(sb, str11, ", planOfferHeaderTextColor=", str12, ")");
    }

    public g() {
        this(null, null, null, null, null, null, null, null, null, null, null, null, false, null, null, null, null, null);
    }
}
