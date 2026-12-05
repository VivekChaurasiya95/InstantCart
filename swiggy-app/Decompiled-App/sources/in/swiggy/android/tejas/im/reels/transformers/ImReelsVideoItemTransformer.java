package in.swiggy.android.tejas.im.reels.transformers;

import com.swiggy.gandalf.widgets.v2.Analytics;
import com.swiggy.gandalf.widgets.v2.Cta;
import com.swiggy.im.v1.ReelsCollectionCard;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.listing.cta.model.CTA;
import in.swiggy.android.tejas.commons.transformers.c;
import in.swiggy.android.tejas.im.reels.models.a;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000 \u00182\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0001\u0018B1\b\u0007\u0012\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0001\u0012\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u0019\u0010\u0012\u001a\u00020\u00112\b\u0010\f\u001a\u0004\u0018\u00010\u0010H\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u0019\u0010\u0015\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0014\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0015\u0010\u0016R \u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0017R \u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0017¨\u0006\u0019"}, d2 = {"Lin/swiggy/android/tejas/im/reels/transformers/ImReelsVideoItemTransformer;", "Lin/swiggy/android/tejas/commons/transformers/c;", "Lcom/swiggy/im/v1/ReelsCollectionCard$VideoItem;", "Lin/swiggy/android/tejas/im/analytics/a;", "Lcom/swiggy/gandalf/widgets/v2/Analytics;", "Lin/swiggy/android/tejas/commons/listing/analytics/model/AnalyticsData;", "analyticsTransformer", "Lcom/swiggy/gandalf/widgets/v2/Cta;", "Lin/swiggy/android/tejas/commons/listing/cta/model/CTA;", "ctaTransformer", "<init>", "(Lin/swiggy/android/tejas/commons/transformers/c;Lin/swiggy/android/tejas/commons/transformers/c;)V", "item", "Lin/swiggy/android/tejas/im/reels/models/c;", "transformToVideoItem", "(Lcom/swiggy/im/v1/ReelsCollectionCard$VideoItem;)Lin/swiggy/android/tejas/im/reels/models/c;", "Lcom/swiggy/im/v1/ReelsCollectionCard$VideoItem$BorderConfig;", "Lin/swiggy/android/tejas/im/reels/models/a;", "transformBorderConfig", "(Lcom/swiggy/im/v1/ReelsCollectionCard$VideoItem$BorderConfig;)Lin/swiggy/android/tejas/im/reels/models/a;", "t", "transform", "(Lcom/swiggy/im/v1/ReelsCollectionCard$VideoItem;)Lin/swiggy/android/tejas/im/analytics/a;", "Lin/swiggy/android/tejas/commons/transformers/c;", "Companion", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class ImReelsVideoItemTransformer implements c {

    @NotNull
    private static final ReelsCollectionCard.VideoItem EMPTY_VIDEO_ITEM = new ReelsCollectionCard.VideoItem(null, null, null, false, null, null, null, null, 255, null);

    @NotNull
    private final c analyticsTransformer;

    @NotNull
    private final c ctaTransformer;

    public ImReelsVideoItemTransformer(@NotNull c cVar, @NotNull c cVar2) {
        cVar.getClass();
        cVar2.getClass();
        this.analyticsTransformer = cVar;
        this.ctaTransformer = cVar2;
    }

    private final a transformBorderConfig(ReelsCollectionCard.VideoItem.BorderConfig item) {
        return new a(item != null ? item.getSeen_color() : null, item != null ? item.getUnseen_color() : null);
    }

    private final in.swiggy.android.tejas.im.reels.models.c transformToVideoItem(ReelsCollectionCard.VideoItem item) {
        return new in.swiggy.android.tejas.im.reels.models.c(item.getReel_id(), item.getAutoplay_video_id(), item.getThumbnail_id(), Boolean.valueOf(item.getIs_viewed()), transformBorderConfig(item.getBorder_config()));
    }

    @Override // in.swiggy.android.tejas.commons.transformers.c
    public in.swiggy.android.tejas.im.analytics.a transform(@NotNull ReelsCollectionCard.VideoItem t) {
        t.getClass();
        if (Intrinsics.e(t, EMPTY_VIDEO_ITEM)) {
            return null;
        }
        in.swiggy.android.tejas.im.reels.models.c cVarTransformToVideoItem = transformToVideoItem(t);
        c cVar = this.ctaTransformer;
        Cta cta = t.getCta();
        if (cta == null) {
            cta = new Cta(null, null, null, null, null, null, null, null, null, null, null, null, null, false, null, 32767, null);
        }
        CTA cta2 = (CTA) cVar.transform(cta);
        c cVar2 = this.analyticsTransformer;
        Analytics analytics = t.getAnalytics();
        if (analytics == null) {
            analytics = new Analytics(null, null, null, null, null, null, null, 0, null, 511, null);
        }
        return new in.swiggy.android.tejas.im.analytics.a(cVarTransformToVideoItem, (AnalyticsData) cVar2.transform(analytics), cta2);
    }
}
