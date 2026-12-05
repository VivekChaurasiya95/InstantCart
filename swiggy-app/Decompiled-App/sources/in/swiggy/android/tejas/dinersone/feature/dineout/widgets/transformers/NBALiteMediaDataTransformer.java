package in.swiggy.android.tejas.dinersone.feature.dineout.widgets.transformers;

import com.swiggy.gandalf.widgets.v2.Container;
import com.swiggy.gandalf.widgets.v2.Dimension;
import com.swiggy.gandalf.widgets.v2.FloatingProgressButton;
import com.swiggy.gandalf.widgets.v2.Layout;
import com.swiggy.gandalf.widgets.v2.LiteMedia;
import in.swiggy.android.tejas.commons.feature.dineout.widgets.model.NBALiteMediaData;
import in.swiggy.android.tejas.commons.listing.grid.model.CornerRadius;
import in.swiggy.android.tejas.commons.listing.grid.transformer.v2.DimensionTransformer;
import in.swiggy.android.tejas.commons.transformers.c;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0019\u0010\t\u001a\u0004\u0018\u00010\u00032\u0006\u0010\b\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u000b¨\u0006\f"}, d2 = {"Lin/swiggy/android/tejas/dinersone/feature/dineout/widgets/transformers/NBALiteMediaDataTransformer;", "Lin/swiggy/android/tejas/commons/transformers/c;", "Lcom/swiggy/gandalf/widgets/v2/LiteMedia;", "Lin/swiggy/android/tejas/commons/feature/dineout/widgets/model/NBALiteMediaData;", "Lin/swiggy/android/tejas/commons/listing/grid/transformer/v2/DimensionTransformer;", "dimensionTransformer", "<init>", "(Lin/swiggy/android/tejas/commons/listing/grid/transformer/v2/DimensionTransformer;)V", "t", "transform", "(Lcom/swiggy/gandalf/widgets/v2/LiteMedia;)Lin/swiggy/android/tejas/commons/feature/dineout/widgets/model/NBALiteMediaData;", "Lin/swiggy/android/tejas/commons/listing/grid/transformer/v2/DimensionTransformer;", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class NBALiteMediaDataTransformer implements c {

    @NotNull
    private final DimensionTransformer dimensionTransformer;

    public NBALiteMediaDataTransformer(@NotNull DimensionTransformer dimensionTransformer) {
        dimensionTransformer.getClass();
        this.dimensionTransformer = dimensionTransformer;
    }

    @Override // in.swiggy.android.tejas.commons.transformers.c
    public NBALiteMediaData transform(@NotNull LiteMedia t) {
        FloatingProgressButton.StrokeConfig stroke_config;
        FloatingProgressButton.StrokeConfig stroke_config2;
        Container.ContainerSize size;
        Dimension height;
        Container.ContainerSize size2;
        Dimension width;
        Layout.CornerRadius corner_radius;
        t.getClass();
        String stroke_default_color = null;
        if (Intrinsics.e(t, new LiteMedia(stroke_default_color, null, null, null, 15, null))) {
            return null;
        }
        String id = t.getId();
        if (id == null) {
            id = "";
        }
        String str = id;
        LiteMedia.MediaStyle style = t.getStyle();
        CornerRadius cornerRadius = (style == null || (corner_radius = style.getCorner_radius()) == null) ? null : new CornerRadius(corner_radius.getTop_left(), corner_radius.getTop_right(), corner_radius.getBottom_left(), corner_radius.getBottom_right());
        LiteMedia.MediaStyle style2 = t.getStyle();
        in.swiggy.android.tejas.commons.listing.grid.model.Dimension dimensionTransform = (style2 == null || (size2 = style2.getSize()) == null || (width = size2.getWidth()) == null) ? null : this.dimensionTransformer.transform(width);
        LiteMedia.MediaStyle style3 = t.getStyle();
        in.swiggy.android.tejas.commons.listing.grid.model.Dimension dimensionTransform2 = (style3 == null || (size = style3.getSize()) == null || (height = size.getHeight()) == null) ? null : this.dimensionTransformer.transform(height);
        LiteMedia.MediaStyle style4 = t.getStyle();
        Float fValueOf = (style4 == null || (stroke_config2 = style4.getStroke_config()) == null) ? null : Float.valueOf(stroke_config2.getStroke_width());
        LiteMedia.MediaStyle style5 = t.getStyle();
        if (style5 != null && (stroke_config = style5.getStroke_config()) != null) {
            stroke_default_color = stroke_config.getStroke_default_color();
        }
        return new NBALiteMediaData(str, cornerRadius, dimensionTransform, dimensionTransform2, fValueOf, stroke_default_color);
    }
}
