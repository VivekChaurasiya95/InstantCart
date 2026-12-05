package in.swiggy.android.tejas.feature.dineout.restaurantcollection;

import com.swiggy.gandalf.widgets.v2.Analytics;
import com.swiggy.gandalf.widgets.v2.Container;
import com.swiggy.gandalf.widgets.v2.Cta;
import com.swiggy.gandalf.widgets.v2.Dimension;
import com.swiggy.gandalf.widgets.v2.Icon;
import com.swiggy.gandalf.widgets.v2.Media;
import com.swiggy.gandalf.widgets.v2.TextInfo;
import com.swiggy.presentation.food.v2.ContentBanner;
import in.swiggy.android.dagger.j4;
import in.swiggy.android.tejas.commons.feature.dineout.restaurant.transformers.MediaTransformer;
import in.swiggy.android.tejas.commons.feature.dineout.widgets.model.BrandLogo;
import in.swiggy.android.tejas.commons.feature.dineout.widgets.model.DineoutContentBannerData;
import in.swiggy.android.tejas.commons.feature.dineout.widgets.model.DineoutContentBannerEntity;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.listing.cta.model.CTA;
import in.swiggy.android.tejas.commons.listing.grid.transformer.v2.DimensionTransformer;
import in.swiggy.android.tejas.commons.model.TextInfoV2;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class b implements in.swiggy.android.tejas.commons.transformers.c {

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c analyticsTransformer;

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c ctaTransformer;

    @NotNull
    private final DimensionTransformer dimensionTransformer;

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c mediaTransformer;

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c textInfoTransformer;

    public b(MediaTransformer mediaTransformer, DimensionTransformer dimensionTransformer, in.swiggy.android.tejas.commons.transformers.c cVar, in.swiggy.android.tejas.commons.transformers.c cVar2, in.swiggy.android.tejas.commons.transformers.c cVar3) {
        j4.u(cVar, cVar2, cVar3);
        this.textInfoTransformer = cVar;
        this.mediaTransformer = mediaTransformer;
        this.ctaTransformer = cVar2;
        this.analyticsTransformer = cVar3;
        this.dimensionTransformer = dimensionTransformer;
    }

    @Override // in.swiggy.android.tejas.commons.transformers.c
    public final Object transform(Object obj) {
        BrandLogo brandLogo;
        Dimension dimension;
        Dimension dimension2;
        ContentBanner contentBanner = (ContentBanner) obj;
        contentBanner.getClass();
        if (Intrinsics.e(contentBanner, new ContentBanner(null, null, null, null, null, null, null, null, null, null, null, null, 4095, null))) {
            return null;
        }
        String id = contentBanner.getId();
        String type = contentBanner.getType();
        TextInfo title = contentBanner.getTitle();
        TextInfoV2 textInfoV2 = title != null ? (TextInfoV2) this.textInfoTransformer.transform(title) : null;
        TextInfo secondary_info = contentBanner.getSecondary_info();
        TextInfoV2 textInfoV3 = secondary_info != null ? (TextInfoV2) this.textInfoTransformer.transform(secondary_info) : null;
        Cta cta = contentBanner.getCta();
        CTA cta2 = cta != null ? (CTA) this.ctaTransformer.transform(cta) : null;
        Media media = contentBanner.getMedia();
        in.swiggy.android.tejas.commons.feature.dineout.restaurant.model.Media media2 = media != null ? (in.swiggy.android.tejas.commons.feature.dineout.restaurant.model.Media) this.mediaTransformer.transform(media) : null;
        Icon brand_logo = contentBanner.getBrand_logo();
        if (brand_logo != null) {
            String id2 = brand_logo.getId();
            if (id2 == null) {
                id2 = "";
            }
            String color = brand_logo.getColor();
            String str = color != null ? color : "";
            DimensionTransformer dimensionTransformer = this.dimensionTransformer;
            Container.ContainerSize size = brand_logo.getSize();
            if (size == null || (dimension = size.getWidth()) == null) {
                dimension = new Dimension(null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, null, 15, null);
            }
            in.swiggy.android.tejas.commons.listing.grid.model.Dimension dimensionTransform = dimensionTransformer.transform(dimension);
            DimensionTransformer dimensionTransformer2 = this.dimensionTransformer;
            Container.ContainerSize size2 = brand_logo.getSize();
            if (size2 == null || (dimension2 = size2.getHeight()) == null) {
                dimension2 = new Dimension(null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, null, 15, null);
            }
            brandLogo = new BrandLogo(id2, str, dimensionTransform, dimensionTransformer2.transform(dimension2));
        } else {
            brandLogo = null;
        }
        DineoutContentBannerData dineoutContentBannerData = new DineoutContentBannerData(id, type, textInfoV2, textInfoV3, cta2, media2, brandLogo, contentBanner.getBackground_color());
        Analytics analytics = contentBanner.getAnalytics();
        return new DineoutContentBannerEntity(dineoutContentBannerData, analytics != null ? (AnalyticsData) this.analyticsTransformer.transform(analytics) : null);
    }
}
