package in.swiggy.android.tejas.feature.listing.mastheadsearch.transformer;

import com.swiggy.gandalf.widgets.v2.Analytics;
import com.swiggy.gandalf.widgets.v2.ContainerStyle;
import com.swiggy.gandalf.widgets.v2.Cta;
import com.swiggy.presentation.food.v2.Masthead;
import in.swiggy.android.tejas.commons.events.grid.transformers.ContainerStyleV2Transformer;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.listing.analytics.transformer.AnalyticsTransformer;
import in.swiggy.android.tejas.commons.listing.cta.model.CTA;
import in.swiggy.android.tejas.feature.menu.itemcategory.models.MastheadV2Item;
import in.swiggy.android.tejas.feature.menu.itemcategory.models.MediaTypeInternal;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class c implements in.swiggy.android.tejas.commons.transformers.c {

    @NotNull
    private final AnalyticsTransformer analyticsTransformer;

    @NotNull
    private final ContainerStyleV2Transformer containerStyleV2Transformer;

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c ctaTransformer;

    public c(AnalyticsTransformer analyticsTransformer, ContainerStyleV2Transformer containerStyleV2Transformer, in.swiggy.android.tejas.commons.transformers.c cVar) {
        cVar.getClass();
        this.analyticsTransformer = analyticsTransformer;
        this.containerStyleV2Transformer = containerStyleV2Transformer;
        this.ctaTransformer = cVar;
    }

    @Override // in.swiggy.android.tejas.commons.transformers.c
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final MastheadV2Item transform(Masthead masthead) {
        masthead.getClass();
        ArrayList arrayList = new ArrayList();
        for (Masthead.Media media : masthead.getMedia_list()) {
            String url = media.getUrl();
            String thumbnail_url = media.getThumbnail_url();
            Masthead.MediaType type = media.getType();
            MediaTypeInternal mediaTypeInternal = Intrinsics.e(type, Masthead.MediaType.MEDIA_TYPE_IMAGE.INSTANCE) ? MediaTypeInternal.MEDIA_TYPE_IMAGE : Intrinsics.e(type, Masthead.MediaType.MEDIA_TYPE_VIDEO.INSTANCE) ? MediaTypeInternal.MEDIA_TYPE_VIDEO : MediaTypeInternal.MEDIA_TYPE_INVALID;
            AnalyticsTransformer analyticsTransformer = this.analyticsTransformer;
            Analytics analytics = media.getAnalytics();
            if (analytics == null) {
                analytics = new Analytics(null, null, null, null, null, null, null, 0, null, 511, null);
            }
            AnalyticsData analyticsDataTransform = analyticsTransformer.transform(analytics);
            in.swiggy.android.tejas.commons.transformers.c cVar = this.ctaTransformer;
            Cta cta = media.getCta();
            if (cta == null) {
                cta = new Cta(null, null, null, null, null, null, null, null, null, null, null, null, null, false, null, 32767, null);
            }
            arrayList.add(new in.swiggy.android.tejas.feature.menu.itemcategory.models.b(url, thumbnail_url, mediaTypeInternal, analyticsDataTransform, (CTA) cVar.transform(cta)));
        }
        ContainerStyleV2Transformer containerStyleV2Transformer = this.containerStyleV2Transformer;
        ContainerStyle container_style = masthead.getContainer_style();
        if (container_style == null) {
            container_style = new ContainerStyle(0, 0, null, null, null, null, null, null, null, null, null, null, 4095, null);
        }
        return new MastheadV2Item(arrayList, containerStyleV2Transformer.transform(container_style));
    }
}
