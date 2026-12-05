package in.swiggy.android.tejas.dinersone.feature.dineout.restaurant.detail.transformers;

import com.swiggy.gandalf.widgets.v2.Analytics;
import com.swiggy.gandalf.widgets.v2.Cta;
import com.swiggy.gandalf.widgets.v2.Layout;
import com.swiggy.gandalf.widgets.v2.Media;
import com.swiggy.gandalf.widgets.v2.MediaCard;
import com.swiggy.gandalf.widgets.v2.ScrollAnchor;
import com.swiggy.presentation.dinersone.v1.EntityInfoWithMasthead;
import com.swiggy.presentation.dinersone.v1.EntityShortInfo;
import in.swiggy.android.tejas.commons.feature.dineout.restaurant.detail.model.EntityInfoWithMastheadData;
import in.swiggy.android.tejas.commons.feature.dineout.restaurant.detail.model.EntityInfoWithMastheadEntity;
import in.swiggy.android.tejas.commons.feature.dineout.restaurant.detail.model.EntityShortInfoData;
import in.swiggy.android.tejas.commons.feature.dineout.restaurant.transformers.MediaTransformer;
import in.swiggy.android.tejas.commons.home.model.AutoscrollConfig;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.listing.cta.model.CTA;
import in.swiggy.android.tejas.commons.listing.grid.model.CornerRadius;
import in.swiggy.android.tejas.commons.listing.grid.model.ScrollAnchorData;
import in.swiggy.android.tejas.commons.listing.grid.transformer.v2.AutoscrollTransformer;
import in.swiggy.android.tejas.commons.listing.grid.transformer.v2.ScrollAnchorTransformer;
import in.swiggy.android.tejas.commons.transformers.c;
import in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b;
import io.michaelrocks.paranoid.DeobfuscatorHelper;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.EmptyList;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B]\b\u0007\u0012\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0001\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0012\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f0\u0001\u0012\u0012\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000f0\u0001\u0012\u0006\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0016\u001a\u00020\u00032\u0006\u0010\u0015\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0016\u0010\u0017R \u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0018R\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\u0019R\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u001aR \u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f0\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u0018R \u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000f0\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0018R\u0014\u0010\u0012\u001a\u00020\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u001b¨\u0006\u001c"}, d2 = {"Lin/swiggy/android/tejas/dinersone/feature/dineout/restaurant/detail/transformers/EntityInfoWithMastheadEntityTransformer;", "Lin/swiggy/android/tejas/commons/transformers/c;", "Lcom/swiggy/presentation/dinersone/v1/EntityInfoWithMasthead;", "Lin/swiggy/android/tejas/commons/feature/dineout/restaurant/detail/model/EntityInfoWithMastheadEntity;", "Lcom/swiggy/presentation/dinersone/v1/EntityShortInfo;", "Lin/swiggy/android/tejas/commons/feature/dineout/restaurant/detail/model/EntityShortInfoData;", "entityInfoTransformer", "Lin/swiggy/android/tejas/commons/feature/dineout/restaurant/transformers/MediaTransformer;", "mediaTransformer", "Lin/swiggy/android/tejas/commons/listing/grid/transformer/v2/AutoscrollTransformer;", "autoscrollTransformer", "Lcom/swiggy/gandalf/widgets/v2/Cta;", "Lin/swiggy/android/tejas/commons/listing/cta/model/CTA;", "ctaTransformer", "Lcom/swiggy/gandalf/widgets/v2/Analytics;", "Lin/swiggy/android/tejas/commons/listing/analytics/model/AnalyticsData;", "analyticsTransformer", "Lin/swiggy/android/tejas/commons/listing/grid/transformer/v2/ScrollAnchorTransformer;", "scrollAnchorTransformer", "<init>", "(Lin/swiggy/android/tejas/commons/transformers/c;Lin/swiggy/android/tejas/commons/feature/dineout/restaurant/transformers/MediaTransformer;Lin/swiggy/android/tejas/commons/listing/grid/transformer/v2/AutoscrollTransformer;Lin/swiggy/android/tejas/commons/transformers/c;Lin/swiggy/android/tejas/commons/transformers/c;Lin/swiggy/android/tejas/commons/listing/grid/transformer/v2/ScrollAnchorTransformer;)V", "t", "transform", "(Lcom/swiggy/presentation/dinersone/v1/EntityInfoWithMasthead;)Lin/swiggy/android/tejas/commons/feature/dineout/restaurant/detail/model/EntityInfoWithMastheadEntity;", "Lin/swiggy/android/tejas/commons/transformers/c;", "Lin/swiggy/android/tejas/commons/feature/dineout/restaurant/transformers/MediaTransformer;", "Lin/swiggy/android/tejas/commons/listing/grid/transformer/v2/AutoscrollTransformer;", "Lin/swiggy/android/tejas/commons/listing/grid/transformer/v2/ScrollAnchorTransformer;", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class EntityInfoWithMastheadEntityTransformer implements c {

    @NotNull
    private final c analyticsTransformer;

    @NotNull
    private final AutoscrollTransformer autoscrollTransformer;

    @NotNull
    private final c ctaTransformer;

    @NotNull
    private final c entityInfoTransformer;

    @NotNull
    private final MediaTransformer mediaTransformer;

    @NotNull
    private final ScrollAnchorTransformer scrollAnchorTransformer;

    public EntityInfoWithMastheadEntityTransformer(@NotNull c cVar, @NotNull MediaTransformer mediaTransformer, @NotNull AutoscrollTransformer autoscrollTransformer, @NotNull c cVar2, @NotNull c cVar3, @NotNull ScrollAnchorTransformer scrollAnchorTransformer) {
        cVar.getClass();
        mediaTransformer.getClass();
        autoscrollTransformer.getClass();
        cVar2.getClass();
        cVar3.getClass();
        scrollAnchorTransformer.getClass();
        this.entityInfoTransformer = cVar;
        this.mediaTransformer = mediaTransformer;
        this.autoscrollTransformer = autoscrollTransformer;
        this.ctaTransformer = cVar2;
        this.analyticsTransformer = cVar3;
        this.scrollAnchorTransformer = scrollAnchorTransformer;
    }

    @Override // in.swiggy.android.tejas.commons.transformers.c
    @NotNull
    public EntityInfoWithMastheadEntity transform(@NotNull EntityInfoWithMasthead t) {
        List arrayList;
        Cta cta;
        Layout.AutoScrollConfig autoScrollConfig;
        Layout.CornerRadius corner_radius;
        Layout.CornerRadius corner_radius2;
        Layout.CornerRadius corner_radius3;
        Layout.CornerRadius corner_radius4;
        List<Media> files;
        t.getClass();
        c cVar = this.entityInfoTransformer;
        EntityShortInfo info = t.getInfo();
        if (info == null) {
            info = new EntityShortInfo(null, null, null, null, null, null, null, null, null, null, null, null, null, DeobfuscatorHelper.MAX_CHUNK_LENGTH, null);
        }
        EntityShortInfoData entityShortInfoData = (EntityShortInfoData) cVar.transform(info);
        MediaCard masthead = t.getMasthead();
        if (masthead == null || (files = masthead.getFiles()) == null) {
            arrayList = EmptyList.f87280a;
        } else {
            arrayList = new ArrayList();
            Iterator<T> it = files.iterator();
            while (it.hasNext()) {
                in.swiggy.android.tejas.commons.feature.dineout.restaurant.model.Media mediaTransform = this.mediaTransformer.transform((Media) it.next());
                if (mediaTransform != null) {
                    arrayList.add(mediaTransform);
                }
            }
        }
        List list = arrayList;
        c cVar2 = this.ctaTransformer;
        MediaCard masthead2 = t.getMasthead();
        if (masthead2 == null || (cta = masthead2.getCta()) == null) {
            cta = new Cta(null, null, null, null, null, null, null, null, null, null, null, null, null, false, null, 32767, null);
        }
        CTA cta2 = (CTA) cVar2.transform(cta);
        AutoscrollTransformer autoscrollTransformer = this.autoscrollTransformer;
        MediaCard masthead3 = t.getMasthead();
        if (masthead3 == null || (autoScrollConfig = masthead3.getAuto_scroll_config()) == null) {
            autoScrollConfig = new Layout.AutoScrollConfig(false, 0, 0, null, null, 31, null);
        }
        AutoscrollConfig autoscrollConfigTransform = autoscrollTransformer.transform(autoScrollConfig);
        MediaCard masthead4 = t.getMasthead();
        float bottom_right = b.DEFAULT_ASPECT_RATIO;
        float top_left = (masthead4 == null || (corner_radius4 = masthead4.getCorner_radius()) == null) ? 0.0f : corner_radius4.getTop_left();
        MediaCard masthead5 = t.getMasthead();
        float top_right = (masthead5 == null || (corner_radius3 = masthead5.getCorner_radius()) == null) ? 0.0f : corner_radius3.getTop_right();
        MediaCard masthead6 = t.getMasthead();
        float bottom_left = (masthead6 == null || (corner_radius2 = masthead6.getCorner_radius()) == null) ? 0.0f : corner_radius2.getBottom_left();
        MediaCard masthead7 = t.getMasthead();
        if (masthead7 != null && (corner_radius = masthead7.getCorner_radius()) != null) {
            bottom_right = corner_radius.getBottom_right();
        }
        CornerRadius cornerRadius = new CornerRadius(top_left, top_right, bottom_left, bottom_right);
        ScrollAnchorTransformer scrollAnchorTransformer = this.scrollAnchorTransformer;
        ScrollAnchor scroll_anchor = t.getScroll_anchor();
        if (scroll_anchor == null) {
            scroll_anchor = new ScrollAnchor(null, null, false, 0, null, null, 63, null);
        }
        ScrollAnchorData scrollAnchorDataTransform = scrollAnchorTransformer.transform(scroll_anchor);
        String id = t.getId();
        c cVar3 = this.analyticsTransformer;
        Analytics analytics_info = t.getAnalytics_info();
        if (analytics_info == null) {
            analytics_info = new Analytics(null, null, null, null, null, null, null, 0, null, 511, null);
        }
        return new EntityInfoWithMastheadEntity(new EntityInfoWithMastheadData(id, entityShortInfoData, list, cta2, cornerRadius, autoscrollConfigTransform, (AnalyticsData) cVar3.transform(analytics_info)), scrollAnchorDataTransform.getScrollAnchorId());
    }
}
