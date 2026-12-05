package in.swiggy.android.instamart_base.store.data;

import com.google.gson.annotations.SerializedName;
import com.newrelic.agent.android.analytics.AnalyticsAttribute;
import com.payu.payuanalytics.analytics.utils.PayUAnalyticsConstant;
import defpackage.w;
import in.swiggy.android.tejas.commons.events.grid.model.EntityTileTextContainer;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.internal.a2;
import kotlinx.serialization.internal.x;
import kotlinx.serialization.internal.z1;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u001b\n\u0002\u0010 \n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\u0006\n\u0002\b\u0015\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\n\b\u0087\b\u0018\u0000 ^2\u00020\u0001:\u0002_`R\"\u0010\t\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0003\u0010\u0004\u0012\u0004\b\u0007\u0010\b\u001a\u0004\b\u0005\u0010\u0006R\"\u0010\r\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\n\u0010\u0004\u0012\u0004\b\f\u0010\b\u001a\u0004\b\u000b\u0010\u0006R\"\u0010\u0011\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u000e\u0010\u0004\u0012\u0004\b\u0010\u0010\b\u001a\u0004\b\u000f\u0010\u0006R\"\u0010\u0015\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0012\u0010\u0004\u0012\u0004\b\u0014\u0010\b\u001a\u0004\b\u0013\u0010\u0006R\"\u0010\u0019\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0016\u0010\u0004\u0012\u0004\b\u0018\u0010\b\u001a\u0004\b\u0017\u0010\u0006R\"\u0010\u001d\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u001a\u0010\u0004\u0012\u0004\b\u001c\u0010\b\u001a\u0004\b\u001b\u0010\u0006R(\u0010$\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u001e8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u001f\u0010 \u0012\u0004\b#\u0010\b\u001a\u0004\b!\u0010\"R\"\u0010(\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b%\u0010\u0004\u0012\u0004\b'\u0010\b\u001a\u0004\b&\u0010\u0006R\"\u0010/\u001a\u0004\u0018\u00010)8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b*\u0010+\u0012\u0004\b.\u0010\b\u001a\u0004\b,\u0010-R\"\u00106\u001a\u0004\u0018\u0001008\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b1\u00102\u0012\u0004\b5\u0010\b\u001a\u0004\b3\u00104R\"\u0010:\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b7\u0010\u0004\u0012\u0004\b9\u0010\b\u001a\u0004\b8\u0010\u0006R\"\u0010=\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b;\u0010\u0004\u0012\u0004\b<\u0010\b\u001a\u0004\b\u000e\u0010\u0006R\"\u0010A\u001a\u0004\u0018\u0001008\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b>\u00102\u0012\u0004\b@\u0010\b\u001a\u0004\b?\u00104R\"\u0010E\u001a\u0004\u0018\u0001008\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\bB\u00102\u0012\u0004\bD\u0010\b\u001a\u0004\bC\u00104R\"\u0010K\u001a\u0004\u0018\u00010F8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\bG\u0010H\u0012\u0004\bJ\u0010\b\u001a\u0004\b\n\u0010IR\"\u0010O\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\bL\u0010\u0004\u0012\u0004\bN\u0010\b\u001a\u0004\bM\u0010\u0006R\"\u0010S\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\bP\u0010\u0004\u0012\u0004\bR\u0010\b\u001a\u0004\bQ\u0010\u0006R\"\u0010V\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\bT\u0010\u0004\u0012\u0004\bU\u0010\b\u001a\u0004\b\u0003\u0010\u0006R\"\u0010]\u001a\u0004\u0018\u00010W8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\bX\u0010Y\u0012\u0004\b\\\u0010\b\u001a\u0004\bZ\u0010[¨\u0006a"}, d2 = {"Lin/swiggy/android/instamart_base/store/data/e;", "", "", "a", "Ljava/lang/String;", "getDescription", "()Ljava/lang/String;", "getDescription$annotations", "()V", AnalyticsAttribute.APP_EXIT_DESCRIPTION_ATTRIBUTE, "b", "getShortDescription", "getShortDescription$annotations", "shortDescription", "c", "getDiscountType", "getDiscountType$annotations", "discountType", PayUAnalyticsConstant.PA_CT_DATA_PARAM, "getLogoId", "getLogoId$annotations", "logoId", "e", "getTitle", "getTitle$annotations", EntityTileTextContainer.TITLE, "f", "getSubTitle", "getSubTitle$annotations", "subTitle", "", "g", "Ljava/util/List;", "getTnc", "()Ljava/util/List;", "getTnc$annotations", "tnc", "h", "getCouponCode", "getCouponCode$annotations", "couponCode", "", "i", "Ljava/lang/Boolean;", "getSuperOffer", "()Ljava/lang/Boolean;", "getSuperOffer$annotations", "superOffer", "", "j", "Ljava/lang/Double;", "getDiscountCap", "()Ljava/lang/Double;", "getDiscountCap$annotations", "discountCap", "k", "getValidTill", "getValidTill$annotations", "validTill", "l", "getOfferId$annotations", "offerId", "m", "getMinimumOrderValue", "getMinimumOrderValue$annotations", "minimumOrderValue", "n", "getDiscountValue", "getDiscountValue$annotations", "discountValue", "Lin/swiggy/android/instamart_base/store/data/n;", "o", "Lin/swiggy/android/instamart_base/store/data/n;", "()Lin/swiggy/android/instamart_base/store/data/n;", "getNudge$annotations", "nudge", "p", "getPrevMovText", "getPrevMovText$annotations", "prevMovText", "q", "getPostMovText", "getPostMovText$annotations", "postMovText", "r", "getDiscountOnType$annotations", "discountOnType", "Lin/swiggy/android/instamart_base/store/data/k;", "s", "Lin/swiggy/android/instamart_base/store/data/k;", "getInclusiveOfferTag", "()Lin/swiggy/android/instamart_base/store/data/k;", "getInclusiveOfferTag$annotations", "inclusiveOfferTag", "Companion", "in/swiggy/android/instamart_base/store/data/c", "in/swiggy/android/instamart_base/store/data/d", "instamart-base"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
@kotlinx.serialization.g
public final /* data */ class e {

    @NotNull
    public static final d Companion = new d();
    public static final Lazy[] t = {null, null, null, null, null, null, LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, (Function0) new in.swiggy.android.instamart_base.product.a(19)), null, null, null, null, null, null, null, null, null, null, null, null};

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    @SerializedName(AnalyticsAttribute.APP_EXIT_DESCRIPTION_ATTRIBUTE)
    private final String description;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @SerializedName("short_description")
    private final String shortDescription;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    @SerializedName("discount_type")
    private final String discountType;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    @SerializedName("logo_id")
    private final String logoId;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    @SerializedName(EntityTileTextContainer.TITLE)
    private final String title;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    @SerializedName("sub_title")
    private final String subTitle;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    @SerializedName("tnc")
    private final List<String> tnc;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    @SerializedName("coupon_code")
    private final String couponCode;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    @SerializedName("super_offer")
    private final Boolean superOffer;

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata */
    @SerializedName("discount_cap")
    private final Double discountCap;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    @SerializedName("valid_till")
    private final String validTill;

    /* JADX INFO: renamed from: l, reason: collision with root package name and from kotlin metadata */
    @SerializedName("offer_id")
    private final String offerId;

    /* JADX INFO: renamed from: m, reason: collision with root package name and from kotlin metadata */
    @SerializedName("minimum_order_value")
    private final Double minimumOrderValue;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    @SerializedName("discount_value")
    private final Double discountValue;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    @SerializedName("nudge")
    private final n nudge;

    /* JADX INFO: renamed from: p, reason: from kotlin metadata */
    @SerializedName("prev_mov_text")
    private final String prevMovText;

    /* JADX INFO: renamed from: q, reason: from kotlin metadata */
    @SerializedName("post_mov_text")
    private final String postMovText;

    /* JADX INFO: renamed from: r, reason: from kotlin metadata */
    @SerializedName("discount_on_type")
    private final String discountOnType;

    /* JADX INFO: renamed from: s, reason: from kotlin metadata */
    @SerializedName("inclusive_offer_tag")
    private final k inclusiveOfferTag;

    public /* synthetic */ e(int i2, String str, String str2, String str3, String str4, String str5, String str6, List list, String str7, Boolean bool, Double d2, String str8, String str9, Double d3, Double d4, n nVar, String str10, String str11, String str12, k kVar) {
        if (524287 != (i2 & 524287)) {
            a2.b(i2, 524287, c.f54211a.getDescriptor());
            throw null;
        }
        this.description = str;
        this.shortDescription = str2;
        this.discountType = str3;
        this.logoId = str4;
        this.title = str5;
        this.subTitle = str6;
        this.tnc = list;
        this.couponCode = str7;
        this.superOffer = bool;
        this.discountCap = d2;
        this.validTill = str8;
        this.offerId = str9;
        this.minimumOrderValue = d3;
        this.discountValue = d4;
        this.nudge = nVar;
        this.prevMovText = str10;
        this.postMovText = str11;
        this.discountOnType = str12;
        this.inclusiveOfferTag = kVar;
    }

    public static final /* synthetic */ void d(e eVar, kotlinx.serialization.encoding.b bVar, SerialDescriptor serialDescriptor) {
        z1 z1Var = z1.f88597a;
        bVar.i(serialDescriptor, 0, z1Var, eVar.description);
        bVar.i(serialDescriptor, 1, z1Var, eVar.shortDescription);
        bVar.i(serialDescriptor, 2, z1Var, eVar.discountType);
        bVar.i(serialDescriptor, 3, z1Var, eVar.logoId);
        bVar.i(serialDescriptor, 4, z1Var, eVar.title);
        bVar.i(serialDescriptor, 5, z1Var, eVar.subTitle);
        bVar.i(serialDescriptor, 6, (kotlinx.serialization.h) t[6].getF87262a(), eVar.tnc);
        bVar.i(serialDescriptor, 7, z1Var, eVar.couponCode);
        bVar.i(serialDescriptor, 8, kotlinx.serialization.internal.h.f88527a, eVar.superOffer);
        x xVar = x.f88583a;
        bVar.i(serialDescriptor, 9, xVar, eVar.discountCap);
        bVar.i(serialDescriptor, 10, z1Var, eVar.validTill);
        bVar.i(serialDescriptor, 11, z1Var, eVar.offerId);
        bVar.i(serialDescriptor, 12, xVar, eVar.minimumOrderValue);
        bVar.i(serialDescriptor, 13, xVar, eVar.discountValue);
        bVar.i(serialDescriptor, 14, l.f54230a, eVar.nudge);
        bVar.i(serialDescriptor, 15, z1Var, eVar.prevMovText);
        bVar.i(serialDescriptor, 16, z1Var, eVar.postMovText);
        bVar.i(serialDescriptor, 17, z1Var, eVar.discountOnType);
        bVar.i(serialDescriptor, 18, i.f54226a, eVar.inclusiveOfferTag);
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final String getDiscountOnType() {
        return this.discountOnType;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final n getNudge() {
        return this.nudge;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final String getOfferId() {
        return this.offerId;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e)) {
            return false;
        }
        e eVar = (e) obj;
        return Intrinsics.e(this.description, eVar.description) && Intrinsics.e(this.shortDescription, eVar.shortDescription) && Intrinsics.e(this.discountType, eVar.discountType) && Intrinsics.e(this.logoId, eVar.logoId) && Intrinsics.e(this.title, eVar.title) && Intrinsics.e(this.subTitle, eVar.subTitle) && Intrinsics.e(this.tnc, eVar.tnc) && Intrinsics.e(this.couponCode, eVar.couponCode) && Intrinsics.e(this.superOffer, eVar.superOffer) && Intrinsics.e(this.discountCap, eVar.discountCap) && Intrinsics.e(this.validTill, eVar.validTill) && Intrinsics.e(this.offerId, eVar.offerId) && Intrinsics.e(this.minimumOrderValue, eVar.minimumOrderValue) && Intrinsics.e(this.discountValue, eVar.discountValue) && Intrinsics.e(this.nudge, eVar.nudge) && Intrinsics.e(this.prevMovText, eVar.prevMovText) && Intrinsics.e(this.postMovText, eVar.postMovText) && Intrinsics.e(this.discountOnType, eVar.discountOnType) && Intrinsics.e(this.inclusiveOfferTag, eVar.inclusiveOfferTag);
    }

    public final int hashCode() {
        String str = this.description;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.shortDescription;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.discountType;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.logoId;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.title;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.subTitle;
        int iHashCode6 = (iHashCode5 + (str6 == null ? 0 : str6.hashCode())) * 31;
        List<String> list = this.tnc;
        int iHashCode7 = (iHashCode6 + (list == null ? 0 : list.hashCode())) * 31;
        String str7 = this.couponCode;
        int iHashCode8 = (iHashCode7 + (str7 == null ? 0 : str7.hashCode())) * 31;
        Boolean bool = this.superOffer;
        int iHashCode9 = (iHashCode8 + (bool == null ? 0 : bool.hashCode())) * 31;
        Double d2 = this.discountCap;
        int iHashCode10 = (iHashCode9 + (d2 == null ? 0 : d2.hashCode())) * 31;
        String str8 = this.validTill;
        int iHashCode11 = (iHashCode10 + (str8 == null ? 0 : str8.hashCode())) * 31;
        String str9 = this.offerId;
        int iHashCode12 = (iHashCode11 + (str9 == null ? 0 : str9.hashCode())) * 31;
        Double d3 = this.minimumOrderValue;
        int iHashCode13 = (iHashCode12 + (d3 == null ? 0 : d3.hashCode())) * 31;
        Double d4 = this.discountValue;
        int iHashCode14 = (iHashCode13 + (d4 == null ? 0 : d4.hashCode())) * 31;
        n nVar = this.nudge;
        int iHashCode15 = (iHashCode14 + (nVar == null ? 0 : nVar.hashCode())) * 31;
        String str10 = this.prevMovText;
        int iHashCode16 = (iHashCode15 + (str10 == null ? 0 : str10.hashCode())) * 31;
        String str11 = this.postMovText;
        int iHashCode17 = (iHashCode16 + (str11 == null ? 0 : str11.hashCode())) * 31;
        String str12 = this.discountOnType;
        int iHashCode18 = (iHashCode17 + (str12 == null ? 0 : str12.hashCode())) * 31;
        k kVar = this.inclusiveOfferTag;
        return iHashCode18 + (kVar != null ? kVar.hashCode() : 0);
    }

    public final String toString() {
        String str = this.description;
        String str2 = this.shortDescription;
        String str3 = this.discountType;
        String str4 = this.logoId;
        String str5 = this.title;
        String str6 = this.subTitle;
        List<String> list = this.tnc;
        String str7 = this.couponCode;
        Boolean bool = this.superOffer;
        Double d2 = this.discountCap;
        String str8 = this.validTill;
        String str9 = this.offerId;
        Double d3 = this.minimumOrderValue;
        Double d4 = this.discountValue;
        n nVar = this.nudge;
        String str10 = this.prevMovText;
        String str11 = this.postMovText;
        String str12 = this.discountOnType;
        k kVar = this.inclusiveOfferTag;
        StringBuilder sbW = w.w("Discount(description=", str, ", shortDescription=", str2, ", discountType=");
        androidx.compose.ui.unit.a.z(sbW, str3, ", logoId=", str4, ", title=");
        androidx.compose.ui.unit.a.z(sbW, str5, ", subTitle=", str6, ", tnc=");
        androidx.activity.a.B(sbW, list, ", couponCode=", str7, ", superOffer=");
        sbW.append(bool);
        sbW.append(", discountCap=");
        sbW.append(d2);
        sbW.append(", validTill=");
        androidx.compose.ui.unit.a.z(sbW, str8, ", offerId=", str9, ", minimumOrderValue=");
        sbW.append(d3);
        sbW.append(", discountValue=");
        sbW.append(d4);
        sbW.append(", nudge=");
        sbW.append(nVar);
        sbW.append(", prevMovText=");
        sbW.append(str10);
        sbW.append(", postMovText=");
        androidx.compose.ui.unit.a.z(sbW, str11, ", discountOnType=", str12, ", inclusiveOfferTag=");
        sbW.append(kVar);
        sbW.append(")");
        return sbW.toString();
    }

    public e(String str, String str2, String str3, String str4, String str5, String str6, List list, String str7, Boolean bool, Double d2, String str8, String str9, Double d3, Double d4, n nVar, String str10, String str11, String str12, k kVar) {
        this.description = str;
        this.shortDescription = str2;
        this.discountType = str3;
        this.logoId = str4;
        this.title = str5;
        this.subTitle = str6;
        this.tnc = list;
        this.couponCode = str7;
        this.superOffer = bool;
        this.discountCap = d2;
        this.validTill = str8;
        this.offerId = str9;
        this.minimumOrderValue = d3;
        this.discountValue = d4;
        this.nudge = nVar;
        this.prevMovText = str10;
        this.postMovText = str11;
        this.discountOnType = str12;
        this.inclusiveOfferTag = kVar;
    }
}
