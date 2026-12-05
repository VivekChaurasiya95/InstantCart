package in.swiggy.android.tejas.feature.home.transformers.pageconfig.bottomstickywidget;

import com.swiggy.gandalf.widgets.v2.Analytics;
import com.swiggy.gandalf.widgets.v2.BottomStickyWidget;
import com.swiggy.gandalf.widgets.v2.ContainerStyle;
import com.swiggy.gandalf.widgets.v2.Cta;
import com.swiggy.gandalf.widgets.v2.GradientStyle;
import com.swiggy.gandalf.widgets.v2.LotteInfoLayoutCard;
import in.swiggy.android.tejas.commons.feature.home.model.pageconfig.splash.CTAInfo;
import in.swiggy.android.tejas.commons.listing.analytics.transformer.AnalyticsTransformer;
import in.swiggy.android.tejas.commons.oldapi.models.track.cards.carddata.LottieStyle;
import in.swiggy.android.tejas.commons.transformers.c;
import in.swiggy.android.tejas.feature.egregiouscart.transformer.h;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class a implements c {

    @NotNull
    private final AnalyticsTransformer analyticsTransformer;

    @NotNull
    private final c ctaTransformer;

    @NotNull
    private final in.swiggy.android.tejas.commons.gradient.a gradientStyleTransformer;

    @NotNull
    private final c lottieStyleTransformer;

    public a(in.swiggy.android.tejas.feature.home.transformers.config.splash.a aVar, h hVar, AnalyticsTransformer analyticsTransformer, in.swiggy.android.tejas.commons.gradient.a aVar2) {
        this.ctaTransformer = aVar;
        this.lottieStyleTransformer = hVar;
        this.analyticsTransformer = analyticsTransformer;
        this.gradientStyleTransformer = aVar2;
    }

    @Override // in.swiggy.android.tejas.commons.transformers.c
    public final Object transform(Object obj) {
        GradientStyle gradient_style;
        BottomStickyWidget bottomStickyWidget = (BottomStickyWidget) obj;
        bottomStickyWidget.getClass();
        Cta action = bottomStickyWidget.getAction();
        in.swiggy.android.tejas.commons.gradient.GradientStyle gradientStyleA = null;
        CTAInfo cTAInfo = action != null ? (CTAInfo) this.ctaTransformer.transform(action) : null;
        String lottie_url = bottomStickyWidget.getLottie_url();
        String str = lottie_url == null ? "" : lottie_url;
        String display_text = bottomStickyWidget.getDisplay_text();
        String str2 = display_text == null ? "" : display_text;
        c cVar = this.lottieStyleTransformer;
        LotteInfoLayoutCard.LotteStyle lottie_style = bottomStickyWidget.getLottie_style();
        if (lottie_style == null) {
            lottie_style = new LotteInfoLayoutCard.LotteStyle(0L, null, null, 7, null);
        }
        LottieStyle lottieStyle = (LottieStyle) cVar.transform(lottie_style);
        ContainerStyle style = bottomStickyWidget.getStyle();
        int width = style != null ? style.getWidth() : 0;
        ContainerStyle style2 = bottomStickyWidget.getStyle();
        in.swiggy.android.tejas.commons.oldapi.models.track.pageconfig.a aVar = new in.swiggy.android.tejas.commons.oldapi.models.track.pageconfig.a(width, style2 != null ? style2.getHeight() : 0);
        ContainerStyle style3 = bottomStickyWidget.getStyle();
        if (style3 != null && (gradient_style = style3.getGradient_style()) != null) {
            this.gradientStyleTransformer.getClass();
            gradientStyleA = in.swiggy.android.tejas.commons.gradient.a.a(gradient_style);
        }
        in.swiggy.android.tejas.commons.gradient.GradientStyle gradientStyle = gradientStyleA;
        AnalyticsTransformer analyticsTransformer = this.analyticsTransformer;
        Analytics analytics = bottomStickyWidget.getAnalytics();
        if (analytics == null) {
            analytics = new Analytics(null, null, null, null, null, null, null, 0, null, 511, null);
        }
        return new in.swiggy.android.tejas.feature.home.model.pageconfig.bottomstickywidget.a(cTAInfo, str, str2, lottieStyle, aVar, gradientStyle, analyticsTransformer.transform(analytics));
    }
}
