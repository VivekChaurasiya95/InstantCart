package in.swiggy.android.tejas.dinersone.feature.dineout.widgets.transformers;

import com.swiggy.gandalf.widgets.v2.AdditionalInfo;
import com.swiggy.gandalf.widgets.v2.Analytics;
import com.swiggy.gandalf.widgets.v2.Cta;
import com.swiggy.gandalf.widgets.v2.Layout;
import com.swiggy.gandalf.widgets.v2.Padding;
import com.swiggy.gandalf.widgets.v2.TextContainer;
import com.swiggy.gandalf.widgets.v2.TextInfo;
import com.swiggy.gandalf.widgets.v2.TextInfoWidget;
import com.swiggy.gandalf.widgets.v2.TextWithLimiter;
import in.swiggy.android.tejas.commons.events.grid.model.TextLimiterInternal;
import in.swiggy.android.tejas.commons.feature.dineout.restaurant.detail.model.AdditionalInfoData;
import in.swiggy.android.tejas.commons.feature.dineout.widgets.model.TextInfoWidgetData;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.listing.cta.model.CTA;
import in.swiggy.android.tejas.commons.listing.grid.model.WidgetTheme;
import in.swiggy.android.tejas.commons.model.TextInfoV2;
import in.swiggy.android.tejas.commons.reminderWidgetV2.models.PaddingInfo;
import in.swiggy.android.tejas.commons.transformers.c;
import in.swiggy.android.tejas.dinersone.feature.dineout.restaurant.transformers.AdditionalInfoDataTransformer;
import in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0089\u0001\b\u0007\u0012\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0001\u0012\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0001\u0012\u0012\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\u0001\u0012\u0012\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000e0\u0001\u0012\u0012\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00110\u0001\u0012\u0006\u0010\u0014\u001a\u00020\u0013\u0012\u0012\u0010\u0017\u001a\u000e\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u00160\u0001¢\u0006\u0004\b\u0018\u0010\u0019J\u0019\u0010\u001b\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u001a\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u001b\u0010\u001cR \u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u001dR \u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u001dR \u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\u001dR \u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000e0\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u001dR \u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00110\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u001dR\u0014\u0010\u0014\u001a\u00020\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u001eR \u0010\u0017\u001a\u000e\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u00160\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u001d¨\u0006\u001f"}, d2 = {"Lin/swiggy/android/tejas/dinersone/feature/dineout/widgets/transformers/TextInfoWidgetTransformer;", "Lin/swiggy/android/tejas/commons/transformers/c;", "Lcom/swiggy/gandalf/widgets/v2/TextInfoWidget;", "Lin/swiggy/android/tejas/commons/feature/dineout/widgets/model/TextInfoWidgetData;", "Lcom/swiggy/gandalf/widgets/v2/Cta;", "Lin/swiggy/android/tejas/commons/listing/cta/model/CTA;", "ctaTransformer", "Lcom/swiggy/gandalf/widgets/v2/TextInfo;", "Lin/swiggy/android/tejas/commons/model/TextInfoV2;", "textInfoV2Transformer", "Lcom/swiggy/gandalf/widgets/v2/TextWithLimiter;", "Lin/swiggy/android/tejas/commons/events/grid/model/TextLimiterInternal;", "textWithLimiterTransformer", "Lcom/swiggy/gandalf/widgets/v2/Layout$Theme;", "Lin/swiggy/android/tejas/commons/listing/grid/model/WidgetTheme;", "gridThemeTransformer", "Lcom/swiggy/gandalf/widgets/v2/Analytics;", "Lin/swiggy/android/tejas/commons/listing/analytics/model/AnalyticsData;", "analyticsTransformer", "Lin/swiggy/android/tejas/dinersone/feature/dineout/restaurant/transformers/AdditionalInfoDataTransformer;", "additionalInfoTransformer", "Lcom/swiggy/gandalf/widgets/v2/Padding;", "Lin/swiggy/android/tejas/commons/reminderWidgetV2/models/PaddingInfo;", "paddingTransformer", "<init>", "(Lin/swiggy/android/tejas/commons/transformers/c;Lin/swiggy/android/tejas/commons/transformers/c;Lin/swiggy/android/tejas/commons/transformers/c;Lin/swiggy/android/tejas/commons/transformers/c;Lin/swiggy/android/tejas/commons/transformers/c;Lin/swiggy/android/tejas/dinersone/feature/dineout/restaurant/transformers/AdditionalInfoDataTransformer;Lin/swiggy/android/tejas/commons/transformers/c;)V", "t", "transform", "(Lcom/swiggy/gandalf/widgets/v2/TextInfoWidget;)Lin/swiggy/android/tejas/commons/feature/dineout/widgets/model/TextInfoWidgetData;", "Lin/swiggy/android/tejas/commons/transformers/c;", "Lin/swiggy/android/tejas/dinersone/feature/dineout/restaurant/transformers/AdditionalInfoDataTransformer;", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class TextInfoWidgetTransformer implements c {

    @NotNull
    private final AdditionalInfoDataTransformer additionalInfoTransformer;

    @NotNull
    private final c analyticsTransformer;

    @NotNull
    private final c ctaTransformer;

    @NotNull
    private final c gridThemeTransformer;

    @NotNull
    private final c paddingTransformer;

    @NotNull
    private final c textInfoV2Transformer;

    @NotNull
    private final c textWithLimiterTransformer;

    public TextInfoWidgetTransformer(@NotNull c cVar, @NotNull c cVar2, @NotNull c cVar3, @NotNull c cVar4, @NotNull c cVar5, @NotNull AdditionalInfoDataTransformer additionalInfoDataTransformer, @NotNull c cVar6) {
        cVar.getClass();
        cVar2.getClass();
        cVar3.getClass();
        cVar4.getClass();
        cVar5.getClass();
        additionalInfoDataTransformer.getClass();
        cVar6.getClass();
        this.ctaTransformer = cVar;
        this.textInfoV2Transformer = cVar2;
        this.textWithLimiterTransformer = cVar3;
        this.gridThemeTransformer = cVar4;
        this.analyticsTransformer = cVar5;
        this.additionalInfoTransformer = additionalInfoDataTransformer;
        this.paddingTransformer = cVar6;
    }

    @Override // in.swiggy.android.tejas.commons.transformers.c
    public TextInfoWidgetData transform(@NotNull TextInfoWidget t) {
        t.getClass();
        if (Intrinsics.e(t, new TextInfoWidget(null, null, null, null, null, null, null, null, null, null, false, null, null, null, null, null, null, null, null, null, null, null, 4194303, null))) {
            return null;
        }
        HashMap map = new HashMap();
        for (Map.Entry<String, String> entry : t.getMeta_info().entrySet()) {
            map.put(entry.getKey(), entry.getValue());
        }
        c cVar = this.textInfoV2Transformer;
        TextInfo title = t.getTitle();
        if (title == null) {
            title = new TextInfo(null, null, null, false, null, null, null, 127, null);
        }
        TextInfoV2 textInfoV2 = (TextInfoV2) cVar.transform(title);
        c cVar2 = this.textInfoV2Transformer;
        TextInfo description = t.getDescription();
        if (description == null) {
            description = new TextInfo(null, null, null, false, null, null, null, 127, null);
        }
        TextInfoV2 textInfoV3 = (TextInfoV2) cVar2.transform(description);
        String icon_url = t.getIcon_url();
        String image_url = t.getImage_url();
        c cVar3 = this.ctaTransformer;
        Cta cta = t.getCta();
        if (cta == null) {
            cta = new Cta(null, null, null, null, null, null, null, null, null, null, null, null, null, false, null, 32767, null);
        }
        CTA cta2 = (CTA) cVar3.transform(cta);
        List<TextContainer> text_containers = t.getText_containers();
        ArrayList arrayList = new ArrayList();
        for (TextContainer textContainer : text_containers) {
            c cVar4 = this.textWithLimiterTransformer;
            TextWithLimiter text_with_limiter = textContainer.getText_with_limiter();
            if (text_with_limiter == null) {
                text_with_limiter = new TextWithLimiter(null, null, null, 7, null);
            }
            TextLimiterInternal textLimiterInternal = (TextLimiterInternal) cVar4.transform(text_with_limiter);
            if (textLimiterInternal != null) {
                arrayList.add(textLimiterInternal);
            }
        }
        boolean hide_separator = t.getHide_separator();
        c cVar5 = this.gridThemeTransformer;
        Layout.Theme widget_theme = t.getWidget_theme();
        if (widget_theme == null) {
            widget_theme = new Layout.Theme(null, null, null, 7, null);
        }
        WidgetTheme widgetTheme = (WidgetTheme) cVar5.transform(widget_theme);
        c cVar6 = this.analyticsTransformer;
        Analytics analytics_info = t.getAnalytics_info();
        if (analytics_info == null) {
            analytics_info = new Analytics(null, null, null, null, null, null, null, 0, null, 511, null);
        }
        AnalyticsData analyticsData = (AnalyticsData) cVar6.transform(analytics_info);
        AdditionalInfoDataTransformer additionalInfoDataTransformer = this.additionalInfoTransformer;
        AdditionalInfo additional_info = t.getAdditional_info();
        if (additional_info == null) {
            additional_info = new AdditionalInfo(null, null, null, null, 15, null);
        }
        AdditionalInfoData additionalInfoDataTransform = additionalInfoDataTransformer.transform(additional_info);
        c cVar7 = this.textWithLimiterTransformer;
        TextWithLimiter description_with_limiter = t.getDescription_with_limiter();
        if (description_with_limiter == null) {
            description_with_limiter = new TextWithLimiter(null, null, null, 7, null);
        }
        TextLimiterInternal textLimiterInternal2 = (TextLimiterInternal) cVar7.transform(description_with_limiter);
        c cVar8 = this.paddingTransformer;
        Padding padding = t.getPadding();
        if (padding == null) {
            padding = new Padding(b.DEFAULT_ASPECT_RATIO, b.DEFAULT_ASPECT_RATIO, b.DEFAULT_ASPECT_RATIO, b.DEFAULT_ASPECT_RATIO, null, 31, null);
        }
        return new TextInfoWidgetData(textInfoV2, textInfoV3, icon_url, image_url, cta2, arrayList, map, hide_separator, widgetTheme, analyticsData, additionalInfoDataTransform, textLimiterInternal2, (PaddingInfo) cVar8.transform(padding), (t.getPadding() == null || Intrinsics.e(t.getPadding(), new Padding(b.DEFAULT_ASPECT_RATIO, b.DEFAULT_ASPECT_RATIO, b.DEFAULT_ASPECT_RATIO, b.DEFAULT_ASPECT_RATIO, null, 31, null))) ? false : true);
    }
}
