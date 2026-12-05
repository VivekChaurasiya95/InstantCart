package in.swiggy.android.tejas.feature.listing.fyibanner.transformer;

import com.swiggy.gandalf.widgets.v2.Analytics;
import com.swiggy.gandalf.widgets.v2.Cta;
import com.swiggy.gandalf.widgets.v2.FYIBanner;
import com.swiggy.gandalf.widgets.v2.FreeDeliveryInfo;
import com.swiggy.gandalf.widgets.v2.FrequencyCappingInfo;
import in.swiggy.android.dagger.j4;
import in.swiggy.android.tejas.commons.feature.fyibanner.model.FYIBannerTypes;
import in.swiggy.android.tejas.commons.feature.fyibanner.model.TextLine;
import in.swiggy.android.tejas.commons.feature.listing.fyibanner.model.FreeDeliveryInfoData;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.listing.cta.model.CTA;
import in.swiggy.android.tejas.commons.transformers.c;
import in.swiggy.android.tejas.feature.fyibanner.transformer.b;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class a implements c {

    @NotNull
    private final c analyticsTransformer;

    @NotNull
    private final c ctaTransformer;

    @NotNull
    private final c freeDeliveryInfoDataTransformer;

    @NotNull
    private final c frequencyCappingTransformer;

    @NotNull
    private final c fyiBannerTypesTransformer;

    @NotNull
    private final c textLineTransformer;

    public a(in.swiggy.android.tejas.feature.fyibanner.transformer.a aVar, in.swiggy.android.tejas.feature.fyibanner.transformer.c cVar, c cVar2, b bVar, c cVar3, c cVar4) {
        j4.u(cVar2, cVar3, cVar4);
        this.fyiBannerTypesTransformer = aVar;
        this.textLineTransformer = cVar;
        this.frequencyCappingTransformer = cVar2;
        this.freeDeliveryInfoDataTransformer = bVar;
        this.ctaTransformer = cVar3;
        this.analyticsTransformer = cVar4;
    }

    @Override // in.swiggy.android.tejas.commons.transformers.c
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final in.swiggy.android.tejas.feature.fyibanner.model.b transform(FYIBanner fYIBanner) {
        fYIBanner.getClass();
        String id = fYIBanner.getId();
        String color = fYIBanner.getColor();
        Object objTransform = this.fyiBannerTypesTransformer.transform(fYIBanner.getBanner_type());
        objTransform.getClass();
        FYIBannerTypes fYIBannerTypes = (FYIBannerTypes) objTransform;
        c cVar = this.textLineTransformer;
        FYIBanner.RenderableInfo title = fYIBanner.getTitle();
        if (title == null) {
            title = new FYIBanner.RenderableInfo(null, null, null, 7, null);
        }
        Object objTransform2 = cVar.transform(title);
        objTransform2.getClass();
        TextLine textLine = (TextLine) objTransform2;
        c cVar2 = this.textLineTransformer;
        FYIBanner.RenderableInfo subtitle = fYIBanner.getSubtitle();
        if (subtitle == null) {
            subtitle = new FYIBanner.RenderableInfo(null, null, null, 7, null);
        }
        Object objTransform3 = cVar2.transform(subtitle);
        objTransform3.getClass();
        TextLine textLine2 = (TextLine) objTransform3;
        boolean cross_button = fYIBanner.getCross_button();
        c cVar3 = this.freeDeliveryInfoDataTransformer;
        FreeDeliveryInfo info = fYIBanner.getInfo();
        if (info == null) {
            info = new FreeDeliveryInfo(null, null, null, 0, null, null, 63, null);
        }
        FreeDeliveryInfoData freeDeliveryInfoData = (FreeDeliveryInfoData) cVar3.transform(info);
        c cVar4 = this.ctaTransformer;
        Cta cta = fYIBanner.getCta();
        if (cta == null) {
            cta = new Cta(null, null, null, null, null, null, null, null, null, null, null, null, null, false, null, 32767, null);
        }
        CTA cta2 = (CTA) cVar4.transform(cta);
        String image_id = fYIBanner.getImage_id();
        String left_image_id = fYIBanner.getLeft_image_id();
        String right_image_id = fYIBanner.getRight_image_id();
        String inline_image_id = fYIBanner.getInline_image_id();
        c cVar5 = this.frequencyCappingTransformer;
        FrequencyCappingInfo frequency_capping_info = fYIBanner.getFrequency_capping_info();
        in.swiggy.android.tejas.commons.feature.home.model.pageconfig.bottommediasheet.FrequencyCappingInfo frequencyCappingInfo = (in.swiggy.android.tejas.commons.feature.home.model.pageconfig.bottommediasheet.FrequencyCappingInfo) cVar5.transform(frequency_capping_info == null ? new FrequencyCappingInfo(0, null, null, null, null, 31, null) : frequency_capping_info);
        c cVar6 = this.analyticsTransformer;
        Analytics analytics = fYIBanner.getAnalytics();
        if (analytics == null) {
            analytics = new Analytics(null, null, null, null, null, null, null, 0, null, 511, null);
        }
        return new in.swiggy.android.tejas.feature.fyibanner.model.b(new in.swiggy.android.tejas.feature.fyibanner.model.a(id, color, fYIBannerTypes, textLine, textLine2, cross_button, freeDeliveryInfoData, cta2, image_id, left_image_id, right_image_id, inline_image_id, frequencyCappingInfo, (AnalyticsData) cVar6.transform(analytics)));
    }
}
