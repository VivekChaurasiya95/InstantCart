package in.swiggy.android.tejas.feature.home.model.pageconfig.bottomstickywidget;

import com.swiggy.assure.v1.x0;
import defpackage.w;
import in.swiggy.android.tejas.commons.feature.home.model.pageconfig.HomePopup;
import in.swiggy.android.tejas.commons.feature.home.model.pageconfig.splash.CTAInfo;
import in.swiggy.android.tejas.commons.gradient.GradientStyle;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.oldapi.models.track.cards.carddata.LottieStyle;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class a extends HomePopup {
    private final CTAInfo action;
    private final AnalyticsData analytics;

    @NotNull
    private final in.swiggy.android.tejas.commons.oldapi.models.track.pageconfig.a containerStyle;

    @NotNull
    private final String displayText;
    private final GradientStyle gradientStyle;
    private final LottieStyle lottieStyle;

    @NotNull
    private final String lottieUrl;

    public a(CTAInfo cTAInfo, String str, String str2, LottieStyle lottieStyle, in.swiggy.android.tejas.commons.oldapi.models.track.pageconfig.a aVar, GradientStyle gradientStyle, AnalyticsData analyticsData) {
        this.action = cTAInfo;
        this.lottieUrl = str;
        this.displayText = str2;
        this.lottieStyle = lottieStyle;
        this.containerStyle = aVar;
        this.gradientStyle = gradientStyle;
        this.analytics = analyticsData;
    }

    public final CTAInfo b() {
        return this.action;
    }

    public final AnalyticsData c() {
        return this.analytics;
    }

    public final String d() {
        return this.displayText;
    }

    public final GradientStyle e() {
        return this.gradientStyle;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return Intrinsics.e(this.action, aVar.action) && Intrinsics.e(this.lottieUrl, aVar.lottieUrl) && Intrinsics.e(this.displayText, aVar.displayText) && Intrinsics.e(this.lottieStyle, aVar.lottieStyle) && Intrinsics.e(this.containerStyle, aVar.containerStyle) && Intrinsics.e(this.gradientStyle, aVar.gradientStyle) && Intrinsics.e(this.analytics, aVar.analytics);
    }

    public final String f() {
        return this.lottieUrl;
    }

    public final int hashCode() {
        CTAInfo cTAInfo = this.action;
        int iB = w.b(w.b((cTAInfo == null ? 0 : cTAInfo.hashCode()) * 31, 31, this.lottieUrl), 31, this.displayText);
        LottieStyle lottieStyle = this.lottieStyle;
        int iHashCode = (this.containerStyle.hashCode() + ((iB + (lottieStyle == null ? 0 : lottieStyle.hashCode())) * 31)) * 31;
        GradientStyle gradientStyle = this.gradientStyle;
        int iHashCode2 = (iHashCode + (gradientStyle == null ? 0 : gradientStyle.hashCode())) * 31;
        AnalyticsData analyticsData = this.analytics;
        return iHashCode2 + (analyticsData != null ? analyticsData.hashCode() : 0);
    }

    public final String toString() {
        CTAInfo cTAInfo = this.action;
        String str = this.lottieUrl;
        String str2 = this.displayText;
        LottieStyle lottieStyle = this.lottieStyle;
        in.swiggy.android.tejas.commons.oldapi.models.track.pageconfig.a aVar = this.containerStyle;
        GradientStyle gradientStyle = this.gradientStyle;
        AnalyticsData analyticsData = this.analytics;
        StringBuilder sb = new StringBuilder("BottomStickyWidgetModel(action=");
        sb.append(cTAInfo);
        sb.append(", lottieUrl=");
        sb.append(str);
        sb.append(", displayText=");
        sb.append(str2);
        sb.append(", lottieStyle=");
        sb.append(lottieStyle);
        sb.append(", containerStyle=");
        sb.append(aVar);
        sb.append(", gradientStyle=");
        sb.append(gradientStyle);
        sb.append(", analytics=");
        return x0.m(sb, analyticsData, ")");
    }
}
