package in.swiggy.android.tejas.commons.feature.dineout.restaurant.transformers;

import com.swiggy.gandalf.widgets.v2.Dimension;
import com.swiggy.gandalf.widgets.v2.Layout;
import com.swiggy.gandalf.widgets.v2.Padding;
import com.swiggy.gandalf.widgets.v2.VideoCardInfo;
import in.swiggy.android.tejas.commons.feature.dineout.restaurant.model.Media;
import in.swiggy.android.tejas.commons.home.model.multicreative.VideoCard;
import in.swiggy.android.tejas.commons.home.transformers.pageconfig.floatywidget.FloatyWidgetPositionTransformer;
import in.swiggy.android.tejas.commons.listing.grid.model.CornerRadius;
import in.swiggy.android.tejas.commons.listing.grid.transformer.v2.DimensionTransformer;
import in.swiggy.android.tejas.commons.oldapi.models.track.pageconfig.FloatyWidgetPosition;
import in.swiggy.android.tejas.commons.transformers.c;
import in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B-\b\u0007\u0012\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0001\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ\u0019\u0010\u000e\u001a\u0004\u0018\u00010\u00032\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000e\u0010\u000fR \u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0010R\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\u0011R\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u0012¨\u0006\u0013"}, d2 = {"Lin/swiggy/android/tejas/commons/feature/dineout/restaurant/transformers/MediaTransformer;", "Lin/swiggy/android/tejas/commons/transformers/c;", "Lcom/swiggy/gandalf/widgets/v2/Media;", "Lin/swiggy/android/tejas/commons/feature/dineout/restaurant/model/Media;", "Lcom/swiggy/gandalf/widgets/v2/VideoCardInfo;", "Lin/swiggy/android/tejas/commons/home/model/multicreative/VideoCard;", "videoCardTransformer", "Lin/swiggy/android/tejas/commons/home/transformers/pageconfig/floatywidget/FloatyWidgetPositionTransformer;", "floatyWidgetPositionTransformer", "Lin/swiggy/android/tejas/commons/listing/grid/transformer/v2/DimensionTransformer;", "dimensionTransformer", "<init>", "(Lin/swiggy/android/tejas/commons/transformers/c;Lin/swiggy/android/tejas/commons/home/transformers/pageconfig/floatywidget/FloatyWidgetPositionTransformer;Lin/swiggy/android/tejas/commons/listing/grid/transformer/v2/DimensionTransformer;)V", "t", "transform", "(Lcom/swiggy/gandalf/widgets/v2/Media;)Lin/swiggy/android/tejas/commons/feature/dineout/restaurant/model/Media;", "Lin/swiggy/android/tejas/commons/transformers/c;", "Lin/swiggy/android/tejas/commons/home/transformers/pageconfig/floatywidget/FloatyWidgetPositionTransformer;", "Lin/swiggy/android/tejas/commons/listing/grid/transformer/v2/DimensionTransformer;", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class MediaTransformer implements c {

    @NotNull
    private final DimensionTransformer dimensionTransformer;

    @NotNull
    private final FloatyWidgetPositionTransformer floatyWidgetPositionTransformer;

    @NotNull
    private final c videoCardTransformer;

    public MediaTransformer(@NotNull c cVar, @NotNull FloatyWidgetPositionTransformer floatyWidgetPositionTransformer, @NotNull DimensionTransformer dimensionTransformer) {
        cVar.getClass();
        floatyWidgetPositionTransformer.getClass();
        dimensionTransformer.getClass();
        this.videoCardTransformer = cVar;
        this.floatyWidgetPositionTransformer = floatyWidgetPositionTransformer;
        this.dimensionTransformer = dimensionTransformer;
    }

    @Override // in.swiggy.android.tejas.commons.transformers.c
    public Media transform(@NotNull com.swiggy.gandalf.widgets.v2.Media t) {
        t.getClass();
        if (Intrinsics.e(t, new com.swiggy.gandalf.widgets.v2.Media(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 524287, null))) {
            return null;
        }
        Layout.CornerRadius corner_radius = t.getCorner_radius();
        if (corner_radius == null) {
            corner_radius = new Layout.CornerRadius(b.DEFAULT_ASPECT_RATIO, b.DEFAULT_ASPECT_RATIO, b.DEFAULT_ASPECT_RATIO, b.DEFAULT_ASPECT_RATIO, null, 31, null);
        }
        CornerRadius cornerRadius = new CornerRadius(corner_radius.getTop_left(), corner_radius.getTop_right(), corner_radius.getBottom_left(), corner_radius.getBottom_right());
        Padding padding = t.getPadding();
        if (padding == null) {
            padding = new Padding(b.DEFAULT_ASPECT_RATIO, b.DEFAULT_ASPECT_RATIO, b.DEFAULT_ASPECT_RATIO, b.DEFAULT_ASPECT_RATIO, null, 31, null);
        }
        in.swiggy.android.tejas.commons.listing.grid.model.Padding padding2 = new in.swiggy.android.tejas.commons.listing.grid.model.Padding(padding.getLeft(), padding.getTop(), padding.getRight(), padding.getBottom());
        String type = t.getType();
        String tag = t.getTag();
        String id = t.getId();
        String description = t.getDescription();
        com.swiggy.gandalf.widgets.v2.Media placeholder = t.getPlaceholder();
        if (placeholder == null) {
            placeholder = new com.swiggy.gandalf.widgets.v2.Media(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 524287, null);
        }
        Media mediaTransform = transform(placeholder);
        String name = t.getName();
        String url = t.getUrl();
        c cVar = this.videoCardTransformer;
        VideoCardInfo video_card_info = t.getVideo_card_info();
        if (video_card_info == null) {
            video_card_info = new VideoCardInfo(null, null, null, null, false, false, false, null, null, false, null, null, false, false, 0, false, null, null, null, null, null, 0, null, null, null, null, null, null, null, null, null, Integer.MAX_VALUE, null);
        }
        VideoCard videoCard = (VideoCard) cVar.transform(video_card_info);
        FloatyWidgetPosition floatyWidgetPositionTransform = this.floatyWidgetPositionTransformer.transform(t.getPosition());
        DimensionTransformer dimensionTransformer = this.dimensionTransformer;
        Dimension height = t.getHeight();
        if (height == null) {
            height = new Dimension(null, b.DEFAULT_ASPECT_RATIO, null, null, 15, null);
        }
        in.swiggy.android.tejas.commons.listing.grid.model.Dimension dimensionTransform = dimensionTransformer.transform(height);
        DimensionTransformer dimensionTransformer2 = this.dimensionTransformer;
        Dimension width = t.getWidth();
        if (width == null) {
            width = new Dimension(null, b.DEFAULT_ASPECT_RATIO, null, null, 15, null);
        }
        return new Media(type, tag, id, description, mediaTransform, name, url, videoCard, floatyWidgetPositionTransform, dimensionTransform, dimensionTransformer2.transform(width), cornerRadius, padding2);
    }
}
