package in.swiggy.android.tejas.dinersone.feature.dineout.restaurant.detail.transformers;

import com.swiggy.gandalf.widgets.v2.AdditionalInfo;
import com.swiggy.gandalf.widgets.v2.Analytics;
import com.swiggy.gandalf.widgets.v2.RichText;
import com.swiggy.presentation.dinersone.v1.InfoList;
import com.swiggy.presentation.dinersone.v1.StyleInfo;
import com.swiggy.presentation.dinersone.v1.TimingsInfo;
import in.swiggy.android.tejas.commons.feature.dineout.restaurant.detail.model.AdditionalInfoData;
import in.swiggy.android.tejas.commons.feature.dineout.restaurant.detail.model.OutLetTimingData;
import in.swiggy.android.tejas.commons.feature.dineout.restaurant.detail.model.TimingsInfoData;
import in.swiggy.android.tejas.commons.feature.home.model.pageconfig.splash.TextInfo;
import in.swiggy.android.tejas.commons.listing.analytics.transformer.AnalyticsTransformer;
import in.swiggy.android.tejas.commons.model.LabelFont;
import in.swiggy.android.tejas.commons.model.TextInfoV2;
import in.swiggy.android.tejas.commons.transformers.c;
import in.swiggy.android.tejas.commons.transformers.g;
import in.swiggy.android.tejas.dinersone.feature.dineout.restaurant.transformers.AdditionalInfoDataTransformer;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.b0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B!\b\u0007\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u0019\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0012\u001a\u00020\u00032\u0006\u0010\u0011\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0014R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u0015R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0016¨\u0006\u0017"}, d2 = {"Lin/swiggy/android/tejas/dinersone/feature/dineout/restaurant/detail/transformers/TimingsInfoTransformer;", "Lin/swiggy/android/tejas/commons/transformers/c;", "Lcom/swiggy/presentation/dinersone/v1/TimingsInfo;", "Lin/swiggy/android/tejas/commons/feature/dineout/restaurant/detail/model/TimingsInfoData;", "Lin/swiggy/android/tejas/commons/transformers/g;", "textInfoV2Transformer", "Lin/swiggy/android/tejas/dinersone/feature/dineout/restaurant/transformers/AdditionalInfoDataTransformer;", "additionalInfoTransformer", "Lin/swiggy/android/tejas/commons/listing/analytics/transformer/AnalyticsTransformer;", "analyticsTransformer", "<init>", "(Lin/swiggy/android/tejas/commons/transformers/g;Lin/swiggy/android/tejas/dinersone/feature/dineout/restaurant/transformers/AdditionalInfoDataTransformer;Lin/swiggy/android/tejas/commons/listing/analytics/transformer/AnalyticsTransformer;)V", "Lcom/swiggy/presentation/dinersone/v1/InfoList;", "outletTiming", "Lin/swiggy/android/tejas/commons/feature/dineout/restaurant/detail/model/OutLetTimingData;", "getOutLetTimings", "(Lcom/swiggy/presentation/dinersone/v1/InfoList;)Lin/swiggy/android/tejas/commons/feature/dineout/restaurant/detail/model/OutLetTimingData;", "t", "transform", "(Lcom/swiggy/presentation/dinersone/v1/TimingsInfo;)Lin/swiggy/android/tejas/commons/feature/dineout/restaurant/detail/model/TimingsInfoData;", "Lin/swiggy/android/tejas/commons/transformers/g;", "Lin/swiggy/android/tejas/dinersone/feature/dineout/restaurant/transformers/AdditionalInfoDataTransformer;", "Lin/swiggy/android/tejas/commons/listing/analytics/transformer/AnalyticsTransformer;", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class TimingsInfoTransformer implements c {

    @NotNull
    private final AdditionalInfoDataTransformer additionalInfoTransformer;

    @NotNull
    private final AnalyticsTransformer analyticsTransformer;

    @NotNull
    private final g textInfoV2Transformer;

    public TimingsInfoTransformer(@NotNull g gVar, @NotNull AdditionalInfoDataTransformer additionalInfoDataTransformer, @NotNull AnalyticsTransformer analyticsTransformer) {
        gVar.getClass();
        additionalInfoDataTransformer.getClass();
        analyticsTransformer.getClass();
        this.textInfoV2Transformer = gVar;
        this.additionalInfoTransformer = additionalInfoDataTransformer;
        this.analyticsTransformer = analyticsTransformer;
    }

    private final OutLetTimingData getOutLetTimings(InfoList outletTiming) {
        List listE0;
        List<RichText> info_list;
        if (outletTiming == null || (info_list = outletTiming.getInfo_list()) == null) {
            listE0 = null;
        } else {
            List<RichText> list = info_list;
            ArrayList arrayList = new ArrayList(b0.q(list, 10));
            for (RichText richText : list) {
                arrayList.add(new TextInfo(richText.getTitle(), richText.getSubtitle(), richText.getTitle_color(), richText.getSubtitle_color(), (LabelFont) null, (LabelFont) null, 48, (DefaultConstructorMarker) null));
            }
            listE0 = CollectionsKt.E0(arrayList);
        }
        return new OutLetTimingData(outletTiming != null ? outletTiming.getTitle() : null, listE0);
    }

    @Override // in.swiggy.android.tejas.commons.transformers.c
    @NotNull
    public TimingsInfoData transform(@NotNull TimingsInfo t) {
        t.getClass();
        String status = t.getStatus();
        StyleInfo style_info = t.getStyle_info();
        TextInfoV2 textInfoV2 = new TextInfoV2(status, style_info != null ? style_info.getTitle_color() : null, null, 28);
        String message = t.getMessage();
        StyleInfo style_info2 = t.getStyle_info();
        TextInfoV2 textInfoV3 = new TextInfoV2(message, style_info2 != null ? style_info2.getSubtitle_color() : null, null, 28);
        OutLetTimingData outLetTimings = getOutLetTimings(t.getOutlet_timing());
        g gVar = this.textInfoV2Transformer;
        com.swiggy.gandalf.widgets.v2.TextInfo text = t.getText();
        if (text == null) {
            text = new com.swiggy.gandalf.widgets.v2.TextInfo(null, null, null, false, null, null, null, 127, null);
        }
        TextInfoV2 textInfoV2Transform = gVar.transform(text);
        g gVar2 = this.textInfoV2Transformer;
        com.swiggy.gandalf.widgets.v2.TextInfo subtext = t.getSubtext();
        if (subtext == null) {
            subtext = new com.swiggy.gandalf.widgets.v2.TextInfo(null, null, null, false, null, null, null, 127, null);
        }
        TextInfoV2 textInfoV2Transform2 = gVar2.transform(subtext);
        String icon_url = t.getIcon_url();
        AdditionalInfoDataTransformer additionalInfoDataTransformer = this.additionalInfoTransformer;
        AdditionalInfo additional_info = t.getAdditional_info();
        if (additional_info == null) {
            additional_info = new AdditionalInfo(null, null, null, null, 15, null);
        }
        AdditionalInfoData additionalInfoDataTransform = additionalInfoDataTransformer.transform(additional_info);
        AnalyticsTransformer analyticsTransformer = this.analyticsTransformer;
        Analytics analytics = t.getAnalytics();
        if (analytics == null) {
            analytics = new Analytics(null, null, null, null, null, null, null, 0, null, 511, null);
        }
        return new TimingsInfoData(textInfoV2, textInfoV3, outLetTimings, textInfoV2Transform, textInfoV2Transform2, icon_url, additionalInfoDataTransform, analyticsTransformer.transform(analytics));
    }
}
