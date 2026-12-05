package in.swiggy.android.tejas.dinersone.feature.dineout.restaurant.detail.transformers;

import com.swiggy.gandalf.widgets.v2.Layout;
import com.swiggy.gandalf.widgets.v2.Style;
import com.swiggy.presentation.dinersone.v1.EntityShortInfo;
import in.swiggy.android.tejas.commons.feature.dineout.restaurant.detail.model.EntityShortInfoStyle;
import in.swiggy.android.tejas.commons.listing.grid.model.CornerRadius;
import in.swiggy.android.tejas.commons.listing.grid.model.FavouriteItemStyle;
import in.swiggy.android.tejas.commons.transformers.c;
import in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b;
import kotlin.Metadata;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u001d\b\u0007\u0012\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\n\u001a\u00020\u00032\u0006\u0010\t\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\n\u0010\u000bR \u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\f¨\u0006\r"}, d2 = {"Lin/swiggy/android/tejas/dinersone/feature/dineout/restaurant/detail/transformers/RestaurantShortInfoStyleTransformer;", "Lin/swiggy/android/tejas/commons/transformers/c;", "Lcom/swiggy/presentation/dinersone/v1/EntityShortInfo$EntityInfoStyle;", "Lin/swiggy/android/tejas/commons/feature/dineout/restaurant/detail/model/EntityShortInfoStyle;", "Lcom/swiggy/gandalf/widgets/v2/Style;", "Lin/swiggy/android/tejas/commons/listing/grid/model/FavouriteItemStyle;", "widgetV2StyleTransformer", "<init>", "(Lin/swiggy/android/tejas/commons/transformers/c;)V", "t", "transform", "(Lcom/swiggy/presentation/dinersone/v1/EntityShortInfo$EntityInfoStyle;)Lin/swiggy/android/tejas/commons/feature/dineout/restaurant/detail/model/EntityShortInfoStyle;", "Lin/swiggy/android/tejas/commons/transformers/c;", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class RestaurantShortInfoStyleTransformer implements c {

    @NotNull
    private final c widgetV2StyleTransformer;

    public RestaurantShortInfoStyleTransformer(@NotNull c cVar) {
        cVar.getClass();
        this.widgetV2StyleTransformer = cVar;
    }

    @Override // in.swiggy.android.tejas.commons.transformers.c
    @NotNull
    public EntityShortInfoStyle transform(@NotNull EntityShortInfo.EntityInfoStyle t) {
        t.getClass();
        Layout.CornerRadius corner_radius = t.getCorner_radius();
        float bottom_right = b.DEFAULT_ASPECT_RATIO;
        float top_left = corner_radius != null ? corner_radius.getTop_left() : 0.0f;
        float top_right = corner_radius != null ? corner_radius.getTop_right() : 0.0f;
        float bottom_left = corner_radius != null ? corner_radius.getBottom_left() : 0.0f;
        if (corner_radius != null) {
            bottom_right = corner_radius.getBottom_right();
        }
        CornerRadius cornerRadius = new CornerRadius(top_left, top_right, bottom_left, bottom_right);
        String background_colour = t.getBackground_colour();
        c cVar = this.widgetV2StyleTransformer;
        Style dimension = t.getDimension();
        if (dimension == null) {
            dimension = new Style(null, null, null, null, null, 31, null);
        }
        return new EntityShortInfoStyle(background_colour, cornerRadius, (FavouriteItemStyle) cVar.transform(dimension));
    }
}
