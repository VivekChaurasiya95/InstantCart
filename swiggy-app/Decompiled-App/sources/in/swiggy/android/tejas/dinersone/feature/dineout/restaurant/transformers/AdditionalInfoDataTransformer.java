package in.swiggy.android.tejas.dinersone.feature.dineout.restaurant.transformers;

import com.swiggy.gandalf.widgets.v2.AdditionalInfo;
import com.swiggy.gandalf.widgets.v2.Analytics;
import com.swiggy.gandalf.widgets.v2.Cta;
import com.swiggy.gandalf.widgets.v2.ExtendedContentBlock;
import com.swiggy.gandalf.widgets.v2.TextInfo;
import in.swiggy.android.tejas.commons.feature.dineout.restaurant.detail.model.AdditionalInfoData;
import in.swiggy.android.tejas.commons.feature.dineout.restaurant.detail.model.ContentBlockV2;
import in.swiggy.android.tejas.commons.feature.dineout.restaurant.detail.model.DisplayType;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.listing.analytics.transformer.AnalyticsTransformer;
import in.swiggy.android.tejas.commons.listing.cta.model.CTA;
import in.swiggy.android.tejas.commons.listing.cta.transformer.CtaTransformer;
import in.swiggy.android.tejas.commons.listing.grid.model.ThemeInfo;
import in.swiggy.android.tejas.commons.model.TextInfoV2;
import in.swiggy.android.tejas.commons.transformers.c;
import in.swiggy.android.tejas.commons.transformers.g;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.EmptyList;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B)\b\u0007\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ\u0019\u0010\u000f\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u000e\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0011R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u0012R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0013R\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0014¨\u0006\u0015"}, d2 = {"Lin/swiggy/android/tejas/dinersone/feature/dineout/restaurant/transformers/AdditionalInfoDataTransformer;", "Lin/swiggy/android/tejas/commons/transformers/c;", "Lcom/swiggy/gandalf/widgets/v2/AdditionalInfo;", "Lin/swiggy/android/tejas/commons/feature/dineout/restaurant/detail/model/AdditionalInfoData;", "Lin/swiggy/android/tejas/commons/listing/cta/transformer/CtaTransformer;", "ctaTransformer", "Lin/swiggy/android/tejas/commons/transformers/g;", "textInfoV2Transformer", "Lin/swiggy/android/tejas/commons/listing/analytics/transformer/AnalyticsTransformer;", "analyticsTransformer", "Lin/swiggy/android/tejas/dinersone/feature/dineout/restaurant/transformers/ContentBlockV2Transformer;", "contentBlockTransformer", "<init>", "(Lin/swiggy/android/tejas/commons/listing/cta/transformer/CtaTransformer;Lin/swiggy/android/tejas/commons/transformers/g;Lin/swiggy/android/tejas/commons/listing/analytics/transformer/AnalyticsTransformer;Lin/swiggy/android/tejas/dinersone/feature/dineout/restaurant/transformers/ContentBlockV2Transformer;)V", "t", "transform", "(Lcom/swiggy/gandalf/widgets/v2/AdditionalInfo;)Lin/swiggy/android/tejas/commons/feature/dineout/restaurant/detail/model/AdditionalInfoData;", "Lin/swiggy/android/tejas/commons/listing/cta/transformer/CtaTransformer;", "Lin/swiggy/android/tejas/commons/transformers/g;", "Lin/swiggy/android/tejas/commons/listing/analytics/transformer/AnalyticsTransformer;", "Lin/swiggy/android/tejas/dinersone/feature/dineout/restaurant/transformers/ContentBlockV2Transformer;", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class AdditionalInfoDataTransformer implements c {

    @NotNull
    private final AnalyticsTransformer analyticsTransformer;

    @NotNull
    private final ContentBlockV2Transformer contentBlockTransformer;

    @NotNull
    private final CtaTransformer ctaTransformer;

    @NotNull
    private final g textInfoV2Transformer;

    public AdditionalInfoDataTransformer(@NotNull CtaTransformer ctaTransformer, @NotNull g gVar, @NotNull AnalyticsTransformer analyticsTransformer, @NotNull ContentBlockV2Transformer contentBlockV2Transformer) {
        ctaTransformer.getClass();
        gVar.getClass();
        analyticsTransformer.getClass();
        contentBlockV2Transformer.getClass();
        this.ctaTransformer = ctaTransformer;
        this.textInfoV2Transformer = gVar;
        this.analyticsTransformer = analyticsTransformer;
        this.contentBlockTransformer = contentBlockV2Transformer;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // in.swiggy.android.tejas.commons.transformers.c
    public AdditionalInfoData transform(@NotNull AdditionalInfo t) {
        TextInfo textInfo;
        TextInfo textInfo2;
        AdditionalInfo.AdditionalInfoDetails.DisplayType display_type;
        Analytics analytics;
        List<ExtendedContentBlock> content_block_list;
        t.getClass();
        if (Intrinsics.e(t, new AdditionalInfo(null, 0 == true ? 1 : 0, null, null, 15, null))) {
            return null;
        }
        CtaTransformer ctaTransformer = this.ctaTransformer;
        Cta cta = t.getCta();
        if (cta == null) {
            cta = new Cta(null, null, null, null, null, null, null, null, null, null, null, null, null, false, null, 32767, null);
        }
        CTA ctaTransform = ctaTransformer.transform(cta);
        g gVar = this.textInfoV2Transformer;
        AdditionalInfo.AdditionalInfoDetails additional_info_details = t.getAdditional_info_details();
        if (additional_info_details == null || (textInfo = additional_info_details.getTitle()) == null) {
            textInfo = new TextInfo(null, null, null, false, null, null, null, 127, null);
        }
        TextInfoV2 textInfoV2Transform = gVar.transform(textInfo);
        g gVar2 = this.textInfoV2Transformer;
        AdditionalInfo.AdditionalInfoDetails additional_info_details2 = t.getAdditional_info_details();
        if (additional_info_details2 == null || (textInfo2 = additional_info_details2.getSubtitle()) == null) {
            textInfo2 = new TextInfo(null, null, null, false, null, null, null, 127, null);
        }
        TextInfoV2 textInfoV2Transform2 = gVar2.transform(textInfo2);
        AdditionalInfo.AdditionalInfoDetails additional_info_details3 = t.getAdditional_info_details();
        if (additional_info_details3 == null || (display_type = additional_info_details3.getDisplay_type()) == null) {
            display_type = AdditionalInfo.AdditionalInfoDetails.DisplayType.DISPLAY_TYPE_INVALID.INSTANCE;
        }
        DisplayType displayType = AdditionalInfoDataTransformerKt.getDisplayType(display_type);
        AdditionalInfo.AdditionalInfoDetails additional_info_details4 = t.getAdditional_info_details();
        ThemeInfo theme = AdditionalInfoDataTransformerKt.getTheme(additional_info_details4 != null ? additional_info_details4.getTheme() : null);
        AnalyticsTransformer analyticsTransformer = this.analyticsTransformer;
        AdditionalInfo.AdditionalInfoDetails additional_info_details5 = t.getAdditional_info_details();
        if (additional_info_details5 == null || (analytics = additional_info_details5.getAnalytics()) == null) {
            analytics = new Analytics(null, null, null, null, null, null, null, 0, null, 511, null);
        }
        AnalyticsData analyticsDataTransform = analyticsTransformer.transform(analytics);
        AdditionalInfo.AdditionalInfoDetails additional_info_details6 = t.getAdditional_info_details();
        if (additional_info_details6 == null || (content_block_list = additional_info_details6.getContent_block_list()) == null) {
            content_block_list = EmptyList.f87280a;
        }
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = content_block_list.iterator();
        while (it.hasNext()) {
            ContentBlockV2 contentBlockV2Transform = this.contentBlockTransformer.transform((ExtendedContentBlock) it.next());
            if (contentBlockV2Transform != null) {
                arrayList.add(contentBlockV2Transform);
            }
        }
        return new AdditionalInfoData(textInfoV2Transform, textInfoV2Transform2, arrayList, displayType, theme, analyticsDataTransform, ctaTransform, null, 128, null);
    }
}
