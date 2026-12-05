package in.swiggy.android.tejas.dinersone.feature.dineout.widgets.transformers;

import com.swiggy.gandalf.widgets.v2.Layout;
import com.swiggy.gandalf.widgets.v2.Style;
import com.swiggy.gandalf.widgets.v2.TextInfo;
import com.swiggy.presentation.dinersone.v1.RestaurantHighlights;
import in.swiggy.android.tejas.commons.feature.dineout.widgets.model.RestaurantHighlightsData;
import in.swiggy.android.tejas.commons.feature.dineout.widgets.model.RestaurantHighlightsType;
import in.swiggy.android.tejas.commons.feature.dineout.widgets.model.TextIconData;
import in.swiggy.android.tejas.commons.listing.grid.model.FavouriteItemStyle;
import in.swiggy.android.tejas.commons.listing.grid.model.GridLayout;
import in.swiggy.android.tejas.commons.model.TextInfoV2;
import in.swiggy.android.tejas.commons.transformers.c;
import in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.b0;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001BY\b\u0007\u0012\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0001\u0012\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0001\u0012\u0012\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\u0001\u0012\u0012\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000e0\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0013\u001a\u00020\u00032\u0006\u0010\u0012\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0013\u0010\u0014R \u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0015R \u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0015R \u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\u0015R \u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000e0\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0015¨\u0006\u0016"}, d2 = {"Lin/swiggy/android/tejas/dinersone/feature/dineout/widgets/transformers/RestaurantHighlightsTransformer;", "Lin/swiggy/android/tejas/commons/transformers/c;", "Lcom/swiggy/presentation/dinersone/v1/RestaurantHighlights;", "Lin/swiggy/android/tejas/commons/feature/dineout/widgets/model/RestaurantHighlightsData;", "Lcom/swiggy/gandalf/widgets/v2/TextInfo;", "Lin/swiggy/android/tejas/commons/model/TextInfoV2;", "textInfoV2Transformer", "Lcom/swiggy/gandalf/widgets/v2/Style;", "Lin/swiggy/android/tejas/commons/listing/grid/model/FavouriteItemStyle;", "widgetV2StyleTransformer", "Lcom/swiggy/gandalf/widgets/v2/Layout;", "Lin/swiggy/android/tejas/commons/listing/grid/model/GridLayout;", "gridLayoutTransformer", "Lcom/swiggy/presentation/dinersone/v1/RestaurantHighlights$RestaurantHighlightsType;", "Lin/swiggy/android/tejas/commons/feature/dineout/widgets/model/RestaurantHighlightsType;", "restaurantHighlightsTypeTransformer", "<init>", "(Lin/swiggy/android/tejas/commons/transformers/c;Lin/swiggy/android/tejas/commons/transformers/c;Lin/swiggy/android/tejas/commons/transformers/c;Lin/swiggy/android/tejas/commons/transformers/c;)V", "t", "transform", "(Lcom/swiggy/presentation/dinersone/v1/RestaurantHighlights;)Lin/swiggy/android/tejas/commons/feature/dineout/widgets/model/RestaurantHighlightsData;", "Lin/swiggy/android/tejas/commons/transformers/c;", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class RestaurantHighlightsTransformer implements c {

    @NotNull
    private final c gridLayoutTransformer;

    @NotNull
    private final c restaurantHighlightsTypeTransformer;

    @NotNull
    private final c textInfoV2Transformer;

    @NotNull
    private final c widgetV2StyleTransformer;

    public RestaurantHighlightsTransformer(@NotNull c cVar, @NotNull c cVar2, @NotNull c cVar3, @NotNull c cVar4) {
        cVar.getClass();
        cVar2.getClass();
        cVar3.getClass();
        cVar4.getClass();
        this.textInfoV2Transformer = cVar;
        this.widgetV2StyleTransformer = cVar2;
        this.gridLayoutTransformer = cVar3;
        this.restaurantHighlightsTypeTransformer = cVar4;
    }

    @Override // in.swiggy.android.tejas.commons.transformers.c
    @NotNull
    public RestaurantHighlightsData transform(@NotNull RestaurantHighlights t) {
        t.getClass();
        String title = t.getTitle();
        int row_count = t.getRow_count();
        int col_count = t.getCol_count();
        List<RestaurantHighlights.TextIcon> content = t.getContent();
        ArrayList arrayList = new ArrayList(b0.q(content, 10));
        for (RestaurantHighlights.TextIcon textIcon : content) {
            String info = textIcon.getInfo();
            String icon = textIcon.getIcon();
            c cVar = this.textInfoV2Transformer;
            TextInfo title2 = textIcon.getTitle();
            if (title2 == null) {
                title2 = new TextInfo(null, null, null, false, null, null, null, 127, null);
            }
            TextInfoV2 textInfoV2 = (TextInfoV2) cVar.transform(title2);
            c cVar2 = this.textInfoV2Transformer;
            TextInfo subtitle = textIcon.getSubtitle();
            if (subtitle == null) {
                subtitle = new TextInfo(null, null, null, false, null, null, null, 127, null);
            }
            TextInfoV2 textInfoV3 = (TextInfoV2) cVar2.transform(subtitle);
            c cVar3 = this.widgetV2StyleTransformer;
            Style icon_dimension = textIcon.getIcon_dimension();
            if (icon_dimension == null) {
                icon_dimension = new Style(null, null, null, null, null, 31, null);
            }
            arrayList.add(new TextIconData(info, icon, textInfoV2, textInfoV3, (FavouriteItemStyle) cVar3.transform(icon_dimension)));
        }
        List<String> element = t.getElement();
        c cVar4 = this.gridLayoutTransformer;
        Layout layout = t.getLayout();
        if (layout == null) {
            layout = new Layout(0, 0, false, false, b.DEFAULT_ASPECT_RATIO, b.DEFAULT_ASPECT_RATIO, null, null, b.DEFAULT_ASPECT_RATIO, null, null, null, null, null, null, null, null, null, null, null, null, null, false, null, null, null, false, null, 268435455, null);
        }
        return new RestaurantHighlightsData(title, arrayList, row_count, col_count, element, (GridLayout) cVar4.transform(layout), (RestaurantHighlightsType) this.restaurantHighlightsTypeTransformer.transform(t.getType()));
    }
}
