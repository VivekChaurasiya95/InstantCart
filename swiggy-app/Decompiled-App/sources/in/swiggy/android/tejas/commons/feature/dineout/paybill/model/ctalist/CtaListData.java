package in.swiggy.android.tejas.commons.feature.dineout.paybill.model.ctalist;

import com.newrelic.agent.android.analytics.AnalyticsAttribute;
import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import in.swiggy.android.tejas.commons.feature.home.model.pageconfig.splash.TextInfo;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.listing.cta.model.CTA;
import in.swiggy.android.tejas.commons.listing.grid.model.WidgetTheme;
import in.swiggy.android.tejas.commons.model.TextInfoV2;
import in.swiggy.android.tejas.commons.widgets.model.NudgeData;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u001f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001Bi\u0012\u000e\u0010\u0002\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\b\u0010\t\u001a\u0004\u0018\u00010\n\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\f\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u000e\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\u0014\u0010\u0015J\u0011\u0010'\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u0003HÆ\u0003J\u000b\u0010(\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000b\u0010)\u001a\u0004\u0018\u00010\bHÆ\u0003J\u000b\u0010*\u001a\u0004\u0018\u00010\nHÆ\u0003J\u000b\u0010+\u001a\u0004\u0018\u00010\fHÆ\u0003J\u000b\u0010,\u001a\u0004\u0018\u00010\u000eHÆ\u0003J\u000b\u0010-\u001a\u0004\u0018\u00010\u0010HÆ\u0003J\u000b\u0010.\u001a\u0004\u0018\u00010\u0012HÆ\u0003J\u000b\u0010/\u001a\u0004\u0018\u00010\bHÆ\u0003J{\u00100\u001a\u00020\u00002\u0010\b\u0002\u0010\u0002\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\f2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000e2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00102\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00122\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\bHÆ\u0001J\u0013\u00101\u001a\u0002022\b\u00103\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u00104\u001a\u000205HÖ\u0001J\t\u00106\u001a\u000207HÖ\u0001R\u0019\u0010\u0002\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0013\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u0013\u0010\u000b\u001a\u0004\u0018\u00010\f¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001fR\u0013\u0010\r\u001a\u0004\u0018\u00010\u000e¢\u0006\b\n\u0000\u001a\u0004\b \u0010!R\u0013\u0010\u000f\u001a\u0004\u0018\u00010\u0010¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010#R\u0013\u0010\u0011\u001a\u0004\u0018\u00010\u0012¢\u0006\b\n\u0000\u001a\u0004\b$\u0010%R\u0013\u0010\u0013\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b&\u0010\u001b¨\u00068"}, d2 = {"Lin/swiggy/android/tejas/commons/feature/dineout/paybill/model/ctalist/CtaListData;", "", "cta", "", "Lin/swiggy/android/tejas/commons/listing/cta/model/CTA;", ComposeSessionReplayConstants.HtmlElements.INPUT_TYPE_TEXT, "Lin/swiggy/android/tejas/commons/feature/home/model/pageconfig/splash/TextInfo;", "subText", "Lin/swiggy/android/tejas/commons/model/TextInfoV2;", "widgetTheme", "Lin/swiggy/android/tejas/commons/listing/grid/model/WidgetTheme;", "analyticsData", "Lin/swiggy/android/tejas/commons/listing/analytics/model/AnalyticsData;", "nudges", "Lin/swiggy/android/tejas/commons/widgets/model/NudgeData;", "ctaListType", "Lin/swiggy/android/tejas/commons/feature/dineout/paybill/model/ctalist/CtaListType;", "ctaListState", "Lin/swiggy/android/tejas/commons/feature/dineout/paybill/model/ctalist/CtaListState;", AnalyticsAttribute.APP_EXIT_DESCRIPTION_ATTRIBUTE, "<init>", "(Ljava/util/List;Lin/swiggy/android/tejas/commons/feature/home/model/pageconfig/splash/TextInfo;Lin/swiggy/android/tejas/commons/model/TextInfoV2;Lin/swiggy/android/tejas/commons/listing/grid/model/WidgetTheme;Lin/swiggy/android/tejas/commons/listing/analytics/model/AnalyticsData;Lin/swiggy/android/tejas/commons/widgets/model/NudgeData;Lin/swiggy/android/tejas/commons/feature/dineout/paybill/model/ctalist/CtaListType;Lin/swiggy/android/tejas/commons/feature/dineout/paybill/model/ctalist/CtaListState;Lin/swiggy/android/tejas/commons/model/TextInfoV2;)V", "getCta", "()Ljava/util/List;", "getText", "()Lin/swiggy/android/tejas/commons/feature/home/model/pageconfig/splash/TextInfo;", "getSubText", "()Lin/swiggy/android/tejas/commons/model/TextInfoV2;", "getWidgetTheme", "()Lin/swiggy/android/tejas/commons/listing/grid/model/WidgetTheme;", "getAnalyticsData", "()Lin/swiggy/android/tejas/commons/listing/analytics/model/AnalyticsData;", "getNudges", "()Lin/swiggy/android/tejas/commons/widgets/model/NudgeData;", "getCtaListType", "()Lin/swiggy/android/tejas/commons/feature/dineout/paybill/model/ctalist/CtaListType;", "getCtaListState", "()Lin/swiggy/android/tejas/commons/feature/dineout/paybill/model/ctalist/CtaListState;", "getDescription", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", "", "other", "hashCode", "", "toString", "", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class CtaListData {
    private final AnalyticsData analyticsData;

    @NotNull
    private final List<CTA> cta;
    private final CtaListState ctaListState;
    private final CtaListType ctaListType;
    private final TextInfoV2 description;
    private final NudgeData nudges;
    private final TextInfoV2 subText;
    private final TextInfo text;
    private final WidgetTheme widgetTheme;

    public /* synthetic */ CtaListData(List list, TextInfo textInfo, TextInfoV2 textInfoV2, WidgetTheme widgetTheme, AnalyticsData analyticsData, NudgeData nudgeData, CtaListType ctaListType, CtaListState ctaListState, TextInfoV2 textInfoV3, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(list, textInfo, textInfoV2, widgetTheme, analyticsData, nudgeData, ctaListType, ctaListState, (i2 & 256) != 0 ? null : textInfoV3);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ CtaListData copy$default(CtaListData ctaListData, List list, TextInfo textInfo, TextInfoV2 textInfoV2, WidgetTheme widgetTheme, AnalyticsData analyticsData, NudgeData nudgeData, CtaListType ctaListType, CtaListState ctaListState, TextInfoV2 textInfoV3, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            list = ctaListData.cta;
        }
        if ((i2 & 2) != 0) {
            textInfo = ctaListData.text;
        }
        if ((i2 & 4) != 0) {
            textInfoV2 = ctaListData.subText;
        }
        if ((i2 & 8) != 0) {
            widgetTheme = ctaListData.widgetTheme;
        }
        if ((i2 & 16) != 0) {
            analyticsData = ctaListData.analyticsData;
        }
        if ((i2 & 32) != 0) {
            nudgeData = ctaListData.nudges;
        }
        if ((i2 & 64) != 0) {
            ctaListType = ctaListData.ctaListType;
        }
        if ((i2 & 128) != 0) {
            ctaListState = ctaListData.ctaListState;
        }
        if ((i2 & 256) != 0) {
            textInfoV3 = ctaListData.description;
        }
        CtaListState ctaListState2 = ctaListState;
        TextInfoV2 textInfoV4 = textInfoV3;
        NudgeData nudgeData2 = nudgeData;
        CtaListType ctaListType2 = ctaListType;
        AnalyticsData analyticsData2 = analyticsData;
        TextInfoV2 textInfoV5 = textInfoV2;
        return ctaListData.copy(list, textInfo, textInfoV5, widgetTheme, analyticsData2, nudgeData2, ctaListType2, ctaListState2, textInfoV4);
    }

    @NotNull
    public final List<CTA> component1() {
        return this.cta;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final TextInfo getText() {
        return this.text;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final TextInfoV2 getSubText() {
        return this.subText;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final WidgetTheme getWidgetTheme() {
        return this.widgetTheme;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final AnalyticsData getAnalyticsData() {
        return this.analyticsData;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final NudgeData getNudges() {
        return this.nudges;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final CtaListType getCtaListType() {
        return this.ctaListType;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final CtaListState getCtaListState() {
        return this.ctaListState;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final TextInfoV2 getDescription() {
        return this.description;
    }

    @NotNull
    public final CtaListData copy(@NotNull List<CTA> cta, TextInfo text, TextInfoV2 subText, WidgetTheme widgetTheme, AnalyticsData analyticsData, NudgeData nudges, CtaListType ctaListType, CtaListState ctaListState, TextInfoV2 description) {
        cta.getClass();
        return new CtaListData(cta, text, subText, widgetTheme, analyticsData, nudges, ctaListType, ctaListState, description);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CtaListData)) {
            return false;
        }
        CtaListData ctaListData = (CtaListData) other;
        return Intrinsics.e(this.cta, ctaListData.cta) && Intrinsics.e(this.text, ctaListData.text) && Intrinsics.e(this.subText, ctaListData.subText) && Intrinsics.e(this.widgetTheme, ctaListData.widgetTheme) && Intrinsics.e(this.analyticsData, ctaListData.analyticsData) && Intrinsics.e(this.nudges, ctaListData.nudges) && this.ctaListType == ctaListData.ctaListType && this.ctaListState == ctaListData.ctaListState && Intrinsics.e(this.description, ctaListData.description);
    }

    public final AnalyticsData getAnalyticsData() {
        return this.analyticsData;
    }

    @NotNull
    public final List<CTA> getCta() {
        return this.cta;
    }

    public final CtaListState getCtaListState() {
        return this.ctaListState;
    }

    public final CtaListType getCtaListType() {
        return this.ctaListType;
    }

    public final TextInfoV2 getDescription() {
        return this.description;
    }

    public final NudgeData getNudges() {
        return this.nudges;
    }

    public final TextInfoV2 getSubText() {
        return this.subText;
    }

    public final TextInfo getText() {
        return this.text;
    }

    public final WidgetTheme getWidgetTheme() {
        return this.widgetTheme;
    }

    public int hashCode() {
        int iHashCode = this.cta.hashCode() * 31;
        TextInfo textInfo = this.text;
        int iHashCode2 = (iHashCode + (textInfo == null ? 0 : textInfo.hashCode())) * 31;
        TextInfoV2 textInfoV2 = this.subText;
        int iHashCode3 = (iHashCode2 + (textInfoV2 == null ? 0 : textInfoV2.hashCode())) * 31;
        WidgetTheme widgetTheme = this.widgetTheme;
        int iHashCode4 = (iHashCode3 + (widgetTheme == null ? 0 : widgetTheme.hashCode())) * 31;
        AnalyticsData analyticsData = this.analyticsData;
        int iHashCode5 = (iHashCode4 + (analyticsData == null ? 0 : analyticsData.hashCode())) * 31;
        NudgeData nudgeData = this.nudges;
        int iHashCode6 = (iHashCode5 + (nudgeData == null ? 0 : nudgeData.hashCode())) * 31;
        CtaListType ctaListType = this.ctaListType;
        int iHashCode7 = (iHashCode6 + (ctaListType == null ? 0 : ctaListType.hashCode())) * 31;
        CtaListState ctaListState = this.ctaListState;
        int iHashCode8 = (iHashCode7 + (ctaListState == null ? 0 : ctaListState.hashCode())) * 31;
        TextInfoV2 textInfoV3 = this.description;
        return iHashCode8 + (textInfoV3 != null ? textInfoV3.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "CtaListData(cta=" + this.cta + ", text=" + this.text + ", subText=" + this.subText + ", widgetTheme=" + this.widgetTheme + ", analyticsData=" + this.analyticsData + ", nudges=" + this.nudges + ", ctaListType=" + this.ctaListType + ", ctaListState=" + this.ctaListState + ", description=" + this.description + ")";
    }

    public CtaListData(@NotNull List<CTA> list, TextInfo textInfo, TextInfoV2 textInfoV2, WidgetTheme widgetTheme, AnalyticsData analyticsData, NudgeData nudgeData, CtaListType ctaListType, CtaListState ctaListState, TextInfoV2 textInfoV3) {
        list.getClass();
        this.cta = list;
        this.text = textInfo;
        this.subText = textInfoV2;
        this.widgetTheme = widgetTheme;
        this.analyticsData = analyticsData;
        this.nudges = nudgeData;
        this.ctaListType = ctaListType;
        this.ctaListState = ctaListState;
        this.description = textInfoV3;
    }
}
