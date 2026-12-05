package in.swiggy.android.tejas.commons.feature.dineout.offers.model;

import androidx.compose.ui.unit.a;
import com.newrelic.agent.android.analytics.AnalyticsAttribute;
import in.swiggy.android.tejas.commons.feature.dineout.dynamictooltip.DynamicTooltipV2Entity;
import in.swiggy.android.tejas.commons.feature.dineout.widgets.model.LogoCtx;
import in.swiggy.android.tejas.commons.feature.home.model.pageconfig.splash.TextInfo;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.listing.cta.model.CTA;
import in.swiggy.android.tejas.commons.model.LabelFont;
import in.swiggy.android.tejas.commons.model.TextInfoV2;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b-\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u00ad\u0001\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\t\u001a\u0004\u0018\u00010\n\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\f\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u000e\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012\u0012\b\u0010\u0013\u001a\u0004\u0018\u00010\f\u0012\u001a\u0010\u0014\u001a\u0016\u0012\u0006\u0012\u0004\u0018\u00010\f0\u0015j\n\u0012\u0006\u0012\u0004\u0018\u00010\f`\u0016\u0012\b\u0010\u0017\u001a\u0004\u0018\u00010\u0018\u0012\b\u0010\u0019\u001a\u0004\u0018\u00010\u001a\u0012\b\u0010\u001b\u001a\u0004\u0018\u00010\u001a¢\u0006\u0004\b\u001c\u0010\u001dJ\t\u00107\u001a\u00020\u0003HÆ\u0003J\u000b\u00108\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u00109\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010:\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010;\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010<\u001a\u0004\u0018\u00010\nHÆ\u0003J\u000b\u0010=\u001a\u0004\u0018\u00010\fHÆ\u0003J\u000b\u0010>\u001a\u0004\u0018\u00010\u000eHÆ\u0003J\u000b\u0010?\u001a\u0004\u0018\u00010\u0010HÆ\u0003J\u000b\u0010@\u001a\u0004\u0018\u00010\u0012HÆ\u0003J\u000b\u0010A\u001a\u0004\u0018\u00010\fHÆ\u0003J\u001d\u0010B\u001a\u0016\u0012\u0006\u0012\u0004\u0018\u00010\f0\u0015j\n\u0012\u0006\u0012\u0004\u0018\u00010\f`\u0016HÆ\u0003J\u000b\u0010C\u001a\u0004\u0018\u00010\u0018HÆ\u0003J\u000b\u0010D\u001a\u0004\u0018\u00010\u001aHÆ\u0003J\u000b\u0010E\u001a\u0004\u0018\u00010\u001aHÆ\u0003JÍ\u0001\u0010F\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\f2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000e2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00102\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00122\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\f2\u001c\b\u0002\u0010\u0014\u001a\u0016\u0012\u0006\u0012\u0004\u0018\u00010\f0\u0015j\n\u0012\u0006\u0012\u0004\u0018\u00010\f`\u00162\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u00182\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u001a2\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u001aHÆ\u0001J\u0013\u0010G\u001a\u00020H2\b\u0010I\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010J\u001a\u00020KHÖ\u0001J\t\u0010L\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001fR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b \u0010!R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010\u001fR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b#\u0010\u001fR\u0013\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b$\u0010\u001fR\u0013\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\b\n\u0000\u001a\u0004\b%\u0010&R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\f¢\u0006\b\n\u0000\u001a\u0004\b'\u0010(R\u0013\u0010\r\u001a\u0004\u0018\u00010\u000e¢\u0006\b\n\u0000\u001a\u0004\b)\u0010*R\u0013\u0010\u000f\u001a\u0004\u0018\u00010\u0010¢\u0006\b\n\u0000\u001a\u0004\b+\u0010,R\u0013\u0010\u0011\u001a\u0004\u0018\u00010\u0012¢\u0006\b\n\u0000\u001a\u0004\b-\u0010.R\u0013\u0010\u0013\u001a\u0004\u0018\u00010\f¢\u0006\b\n\u0000\u001a\u0004\b/\u0010(R%\u0010\u0014\u001a\u0016\u0012\u0006\u0012\u0004\u0018\u00010\f0\u0015j\n\u0012\u0006\u0012\u0004\u0018\u00010\f`\u0016¢\u0006\b\n\u0000\u001a\u0004\b0\u00101R\u0013\u0010\u0017\u001a\u0004\u0018\u00010\u0018¢\u0006\b\n\u0000\u001a\u0004\b2\u00103R\u0013\u0010\u0019\u001a\u0004\u0018\u00010\u001a¢\u0006\b\n\u0000\u001a\u0004\b4\u00105R\u0013\u0010\u001b\u001a\u0004\u0018\u00010\u001a¢\u0006\b\n\u0000\u001a\u0004\b6\u00105¨\u0006M"}, d2 = {"Lin/swiggy/android/tejas/commons/feature/dineout/offers/model/DineoutOffer;", "", "id", "", "titleV2", "Lin/swiggy/android/tejas/commons/model/TextInfoV2;", "subtitle", AnalyticsAttribute.APP_EXIT_DESCRIPTION_ATTRIBUTE, "adjoiningSubtext", "secondarySubtext", "Lin/swiggy/android/tejas/commons/feature/home/model/pageconfig/splash/TextInfo;", "offerLogo", "Lin/swiggy/android/tejas/commons/feature/dineout/widgets/model/LogoCtx;", "cta", "Lin/swiggy/android/tejas/commons/listing/cta/model/CTA;", "tnc", "Lin/swiggy/android/tejas/commons/feature/dineout/offers/model/OfferTermsAndConditions;", "analytics", "Lin/swiggy/android/tejas/commons/listing/analytics/model/AnalyticsData;", "offerTheme", "offerCalloutList", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "dinecashToolTip", "Lin/swiggy/android/tejas/commons/feature/dineout/dynamictooltip/DynamicTooltipV2Entity;", "titleTypography", "Lin/swiggy/android/tejas/commons/model/LabelFont;", "subtitleTypography", "<init>", "(Ljava/lang/String;Lin/swiggy/android/tejas/commons/model/TextInfoV2;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lin/swiggy/android/tejas/commons/feature/home/model/pageconfig/splash/TextInfo;Lin/swiggy/android/tejas/commons/feature/dineout/widgets/model/LogoCtx;Lin/swiggy/android/tejas/commons/listing/cta/model/CTA;Lin/swiggy/android/tejas/commons/feature/dineout/offers/model/OfferTermsAndConditions;Lin/swiggy/android/tejas/commons/listing/analytics/model/AnalyticsData;Lin/swiggy/android/tejas/commons/feature/dineout/widgets/model/LogoCtx;Ljava/util/ArrayList;Lin/swiggy/android/tejas/commons/feature/dineout/dynamictooltip/DynamicTooltipV2Entity;Lin/swiggy/android/tejas/commons/model/LabelFont;Lin/swiggy/android/tejas/commons/model/LabelFont;)V", "getId", "()Ljava/lang/String;", "getTitleV2", "()Lin/swiggy/android/tejas/commons/model/TextInfoV2;", "getSubtitle", "getDescription", "getAdjoiningSubtext", "getSecondarySubtext", "()Lin/swiggy/android/tejas/commons/feature/home/model/pageconfig/splash/TextInfo;", "getOfferLogo", "()Lin/swiggy/android/tejas/commons/feature/dineout/widgets/model/LogoCtx;", "getCta", "()Lin/swiggy/android/tejas/commons/listing/cta/model/CTA;", "getTnc", "()Lin/swiggy/android/tejas/commons/feature/dineout/offers/model/OfferTermsAndConditions;", "getAnalytics", "()Lin/swiggy/android/tejas/commons/listing/analytics/model/AnalyticsData;", "getOfferTheme", "getOfferCalloutList", "()Ljava/util/ArrayList;", "getDinecashToolTip", "()Lin/swiggy/android/tejas/commons/feature/dineout/dynamictooltip/DynamicTooltipV2Entity;", "getTitleTypography", "()Lin/swiggy/android/tejas/commons/model/LabelFont;", "getSubtitleTypography", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "copy", "equals", "", "other", "hashCode", "", "toString", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class DineoutOffer {
    private final String adjoiningSubtext;
    private final AnalyticsData analytics;
    private final CTA cta;
    private final String description;
    private final DynamicTooltipV2Entity dinecashToolTip;

    @NotNull
    private final String id;

    @NotNull
    private final ArrayList<LogoCtx> offerCalloutList;
    private final LogoCtx offerLogo;
    private final LogoCtx offerTheme;
    private final TextInfo secondarySubtext;
    private final String subtitle;
    private final LabelFont subtitleTypography;
    private final LabelFont titleTypography;
    private final TextInfoV2 titleV2;
    private final OfferTermsAndConditions tnc;

    public DineoutOffer(@NotNull String str, TextInfoV2 textInfoV2, String str2, String str3, String str4, TextInfo textInfo, LogoCtx logoCtx, CTA cta, OfferTermsAndConditions offerTermsAndConditions, AnalyticsData analyticsData, LogoCtx logoCtx2, @NotNull ArrayList<LogoCtx> arrayList, DynamicTooltipV2Entity dynamicTooltipV2Entity, LabelFont labelFont, LabelFont labelFont2) {
        str.getClass();
        arrayList.getClass();
        this.id = str;
        this.titleV2 = textInfoV2;
        this.subtitle = str2;
        this.description = str3;
        this.adjoiningSubtext = str4;
        this.secondarySubtext = textInfo;
        this.offerLogo = logoCtx;
        this.cta = cta;
        this.tnc = offerTermsAndConditions;
        this.analytics = analyticsData;
        this.offerTheme = logoCtx2;
        this.offerCalloutList = arrayList;
        this.dinecashToolTip = dynamicTooltipV2Entity;
        this.titleTypography = labelFont;
        this.subtitleTypography = labelFont2;
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final AnalyticsData getAnalytics() {
        return this.analytics;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final LogoCtx getOfferTheme() {
        return this.offerTheme;
    }

    @NotNull
    public final ArrayList<LogoCtx> component12() {
        return this.offerCalloutList;
    }

    /* JADX INFO: renamed from: component13, reason: from getter */
    public final DynamicTooltipV2Entity getDinecashToolTip() {
        return this.dinecashToolTip;
    }

    /* JADX INFO: renamed from: component14, reason: from getter */
    public final LabelFont getTitleTypography() {
        return this.titleTypography;
    }

    /* JADX INFO: renamed from: component15, reason: from getter */
    public final LabelFont getSubtitleTypography() {
        return this.subtitleTypography;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final TextInfoV2 getTitleV2() {
        return this.titleV2;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getSubtitle() {
        return this.subtitle;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getDescription() {
        return this.description;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getAdjoiningSubtext() {
        return this.adjoiningSubtext;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final TextInfo getSecondarySubtext() {
        return this.secondarySubtext;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final LogoCtx getOfferLogo() {
        return this.offerLogo;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final CTA getCta() {
        return this.cta;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final OfferTermsAndConditions getTnc() {
        return this.tnc;
    }

    @NotNull
    public final DineoutOffer copy(@NotNull String id, TextInfoV2 titleV2, String subtitle, String description, String adjoiningSubtext, TextInfo secondarySubtext, LogoCtx offerLogo, CTA cta, OfferTermsAndConditions tnc, AnalyticsData analytics, LogoCtx offerTheme, @NotNull ArrayList<LogoCtx> offerCalloutList, DynamicTooltipV2Entity dinecashToolTip, LabelFont titleTypography, LabelFont subtitleTypography) {
        id.getClass();
        offerCalloutList.getClass();
        return new DineoutOffer(id, titleV2, subtitle, description, adjoiningSubtext, secondarySubtext, offerLogo, cta, tnc, analytics, offerTheme, offerCalloutList, dinecashToolTip, titleTypography, subtitleTypography);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DineoutOffer)) {
            return false;
        }
        DineoutOffer dineoutOffer = (DineoutOffer) other;
        return Intrinsics.e(this.id, dineoutOffer.id) && Intrinsics.e(this.titleV2, dineoutOffer.titleV2) && Intrinsics.e(this.subtitle, dineoutOffer.subtitle) && Intrinsics.e(this.description, dineoutOffer.description) && Intrinsics.e(this.adjoiningSubtext, dineoutOffer.adjoiningSubtext) && Intrinsics.e(this.secondarySubtext, dineoutOffer.secondarySubtext) && Intrinsics.e(this.offerLogo, dineoutOffer.offerLogo) && Intrinsics.e(this.cta, dineoutOffer.cta) && Intrinsics.e(this.tnc, dineoutOffer.tnc) && Intrinsics.e(this.analytics, dineoutOffer.analytics) && Intrinsics.e(this.offerTheme, dineoutOffer.offerTheme) && Intrinsics.e(this.offerCalloutList, dineoutOffer.offerCalloutList) && Intrinsics.e(this.dinecashToolTip, dineoutOffer.dinecashToolTip) && this.titleTypography == dineoutOffer.titleTypography && this.subtitleTypography == dineoutOffer.subtitleTypography;
    }

    public final String getAdjoiningSubtext() {
        return this.adjoiningSubtext;
    }

    public final AnalyticsData getAnalytics() {
        return this.analytics;
    }

    public final CTA getCta() {
        return this.cta;
    }

    public final String getDescription() {
        return this.description;
    }

    public final DynamicTooltipV2Entity getDinecashToolTip() {
        return this.dinecashToolTip;
    }

    @NotNull
    public final String getId() {
        return this.id;
    }

    @NotNull
    public final ArrayList<LogoCtx> getOfferCalloutList() {
        return this.offerCalloutList;
    }

    public final LogoCtx getOfferLogo() {
        return this.offerLogo;
    }

    public final LogoCtx getOfferTheme() {
        return this.offerTheme;
    }

    public final TextInfo getSecondarySubtext() {
        return this.secondarySubtext;
    }

    public final String getSubtitle() {
        return this.subtitle;
    }

    public final LabelFont getSubtitleTypography() {
        return this.subtitleTypography;
    }

    public final LabelFont getTitleTypography() {
        return this.titleTypography;
    }

    public final TextInfoV2 getTitleV2() {
        return this.titleV2;
    }

    public final OfferTermsAndConditions getTnc() {
        return this.tnc;
    }

    public int hashCode() {
        int iHashCode = this.id.hashCode() * 31;
        TextInfoV2 textInfoV2 = this.titleV2;
        int iHashCode2 = (iHashCode + (textInfoV2 == null ? 0 : textInfoV2.hashCode())) * 31;
        String str = this.subtitle;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.description;
        int iHashCode4 = (iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.adjoiningSubtext;
        int iHashCode5 = (iHashCode4 + (str3 == null ? 0 : str3.hashCode())) * 31;
        TextInfo textInfo = this.secondarySubtext;
        int iHashCode6 = (iHashCode5 + (textInfo == null ? 0 : textInfo.hashCode())) * 31;
        LogoCtx logoCtx = this.offerLogo;
        int iHashCode7 = (iHashCode6 + (logoCtx == null ? 0 : logoCtx.hashCode())) * 31;
        CTA cta = this.cta;
        int iHashCode8 = (iHashCode7 + (cta == null ? 0 : cta.hashCode())) * 31;
        OfferTermsAndConditions offerTermsAndConditions = this.tnc;
        int iHashCode9 = (iHashCode8 + (offerTermsAndConditions == null ? 0 : offerTermsAndConditions.hashCode())) * 31;
        AnalyticsData analyticsData = this.analytics;
        int iHashCode10 = (iHashCode9 + (analyticsData == null ? 0 : analyticsData.hashCode())) * 31;
        LogoCtx logoCtx2 = this.offerTheme;
        int iHashCode11 = (this.offerCalloutList.hashCode() + ((iHashCode10 + (logoCtx2 == null ? 0 : logoCtx2.hashCode())) * 31)) * 31;
        DynamicTooltipV2Entity dynamicTooltipV2Entity = this.dinecashToolTip;
        int iHashCode12 = (iHashCode11 + (dynamicTooltipV2Entity == null ? 0 : dynamicTooltipV2Entity.hashCode())) * 31;
        LabelFont labelFont = this.titleTypography;
        int iHashCode13 = (iHashCode12 + (labelFont == null ? 0 : labelFont.hashCode())) * 31;
        LabelFont labelFont2 = this.subtitleTypography;
        return iHashCode13 + (labelFont2 != null ? labelFont2.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        String str = this.id;
        TextInfoV2 textInfoV2 = this.titleV2;
        String str2 = this.subtitle;
        String str3 = this.description;
        String str4 = this.adjoiningSubtext;
        TextInfo textInfo = this.secondarySubtext;
        LogoCtx logoCtx = this.offerLogo;
        CTA cta = this.cta;
        OfferTermsAndConditions offerTermsAndConditions = this.tnc;
        AnalyticsData analyticsData = this.analytics;
        LogoCtx logoCtx2 = this.offerTheme;
        ArrayList<LogoCtx> arrayList = this.offerCalloutList;
        DynamicTooltipV2Entity dynamicTooltipV2Entity = this.dinecashToolTip;
        LabelFont labelFont = this.titleTypography;
        LabelFont labelFont2 = this.subtitleTypography;
        StringBuilder sb = new StringBuilder("DineoutOffer(id=");
        sb.append(str);
        sb.append(", titleV2=");
        sb.append(textInfoV2);
        sb.append(", subtitle=");
        a.z(sb, str2, ", description=", str3, ", adjoiningSubtext=");
        sb.append(str4);
        sb.append(", secondarySubtext=");
        sb.append(textInfo);
        sb.append(", offerLogo=");
        sb.append(logoCtx);
        sb.append(", cta=");
        sb.append(cta);
        sb.append(", tnc=");
        sb.append(offerTermsAndConditions);
        sb.append(", analytics=");
        sb.append(analyticsData);
        sb.append(", offerTheme=");
        sb.append(logoCtx2);
        sb.append(", offerCalloutList=");
        sb.append(arrayList);
        sb.append(", dinecashToolTip=");
        sb.append(dynamicTooltipV2Entity);
        sb.append(", titleTypography=");
        sb.append(labelFont);
        sb.append(", subtitleTypography=");
        sb.append(labelFont2);
        sb.append(")");
        return sb.toString();
    }
}
