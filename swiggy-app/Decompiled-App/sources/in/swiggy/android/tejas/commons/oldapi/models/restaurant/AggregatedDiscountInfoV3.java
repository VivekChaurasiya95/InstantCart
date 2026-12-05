package in.swiggy.android.tejas.commons.oldapi.models.restaurant;

import com.google.gson.annotations.SerializedName;
import com.payu.payuanalytics.analytics.utils.PayUAnalyticsConstant;
import in.swiggy.android.tejas.commons.feature.freedel.DiscountCalloutInfo;
import in.swiggy.android.tejas.commons.oldapi.models.enums.HeaderTypeV2;
import in.swiggy.android.tejas.commons.oldapi.models.enums.SecondaryHeaderType;
import java.io.Serializable;
import kotlin.Metadata;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R$\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR$\u0010\u000b\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u000b\u0010\u0006\u001a\u0004\b\f\u0010\b\"\u0004\b\r\u0010\nR$\u0010\u000e\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u000e\u0010\u0006\u001a\u0004\b\u000f\u0010\b\"\u0004\b\u0010\u0010\nR$\u0010\u0012\u001a\u0004\u0018\u00010\u00118\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R$\u0010\u0018\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0018\u0010\u0006\u001a\u0004\b\u0019\u0010\b\"\u0004\b\u001a\u0010\nR$\u0010\u001c\u001a\u0004\u0018\u00010\u001b8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!R$\u0010\"\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\"\u0010\u0006\u001a\u0004\b#\u0010\b\"\u0004\b$\u0010\nR$\u0010&\u001a\u0004\u0018\u00010%8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b&\u0010'\u001a\u0004\b(\u0010)\"\u0004\b*\u0010+R$\u0010,\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b,\u0010\u0006\u001a\u0004\b-\u0010\b\"\u0004\b.\u0010\n¨\u0006/"}, d2 = {"Lin/swiggy/android/tejas/commons/oldapi/models/restaurant/AggregatedDiscountInfoV3;", "Ljava/io/Serializable;", "<init>", "()V", "", "header", "Ljava/lang/String;", PayUAnalyticsConstant.PA_CT_DATA_PARAM, "()Ljava/lang/String;", "m", "(Ljava/lang/String;)V", "subHeader", "i", "r", "discountTag", "b", "k", "Lin/swiggy/android/tejas/commons/oldapi/models/enums/HeaderTypeV2;", "headerType", "Lin/swiggy/android/tejas/commons/oldapi/models/enums/HeaderTypeV2;", "e", "()Lin/swiggy/android/tejas/commons/oldapi/models/enums/HeaderTypeV2;", "n", "(Lin/swiggy/android/tejas/commons/oldapi/models/enums/HeaderTypeV2;)V", "secondaryDiscountCallout", "g", "p", "Lin/swiggy/android/tejas/commons/feature/freedel/DiscountCalloutInfo;", "discountCalloutInfo", "Lin/swiggy/android/tejas/commons/feature/freedel/DiscountCalloutInfo;", "a", "()Lin/swiggy/android/tejas/commons/feature/freedel/DiscountCalloutInfo;", "j", "(Lin/swiggy/android/tejas/commons/feature/freedel/DiscountCalloutInfo;)V", "logoImageId", "f", "o", "Lin/swiggy/android/tejas/commons/oldapi/models/enums/SecondaryHeaderType;", "secondaryHeaderType", "Lin/swiggy/android/tejas/commons/oldapi/models/enums/SecondaryHeaderType;", "h", "()Lin/swiggy/android/tejas/commons/oldapi/models/enums/SecondaryHeaderType;", "q", "(Lin/swiggy/android/tejas/commons/oldapi/models/enums/SecondaryHeaderType;)V", "footerText", "c", "l", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class AggregatedDiscountInfoV3 implements Serializable {

    @SerializedName("discountCalloutInfo")
    private DiscountCalloutInfo discountCalloutInfo;

    @SerializedName("discountTag")
    private String discountTag;

    @SerializedName("footer_text")
    private String footerText;

    @SerializedName("header")
    private String header;

    @SerializedName("headerTypeV2")
    private HeaderTypeV2 headerType = HeaderTypeV2.HEADER_TYPE_V2_INVALID;

    @SerializedName("logoImageId")
    private String logoImageId;

    @SerializedName("secondaryDiscountCallout")
    private String secondaryDiscountCallout;

    @SerializedName("secondary_header_type")
    private SecondaryHeaderType secondaryHeaderType;

    @SerializedName("subHeader")
    private String subHeader;

    /* JADX INFO: renamed from: a, reason: from getter */
    public final DiscountCalloutInfo getDiscountCalloutInfo() {
        return this.discountCalloutInfo;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getDiscountTag() {
        return this.discountTag;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final String getFooterText() {
        return this.footerText;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final String getHeader() {
        return this.header;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final HeaderTypeV2 getHeaderType() {
        return this.headerType;
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final String getLogoImageId() {
        return this.logoImageId;
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public final String getSecondaryDiscountCallout() {
        return this.secondaryDiscountCallout;
    }

    /* JADX INFO: renamed from: h, reason: from getter */
    public final SecondaryHeaderType getSecondaryHeaderType() {
        return this.secondaryHeaderType;
    }

    /* JADX INFO: renamed from: i, reason: from getter */
    public final String getSubHeader() {
        return this.subHeader;
    }

    public final void j(DiscountCalloutInfo discountCalloutInfo) {
        this.discountCalloutInfo = discountCalloutInfo;
    }

    public final void k(String str) {
        this.discountTag = str;
    }

    public final void l(String str) {
        this.footerText = str;
    }

    public final void m(String str) {
        this.header = str;
    }

    public final void n(HeaderTypeV2 headerTypeV2) {
        this.headerType = headerTypeV2;
    }

    public final void o(String str) {
        this.logoImageId = str;
    }

    public final void p(String str) {
        this.secondaryDiscountCallout = str;
    }

    public final void q(SecondaryHeaderType secondaryHeaderType) {
        this.secondaryHeaderType = secondaryHeaderType;
    }

    public final void r(String str) {
        this.subHeader = str;
    }
}
