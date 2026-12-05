package in.swiggy.android.tejas.commons.listing.grid.model;

import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0000\u001a\u0014\u0010\u0002\u001a\u00020\u00012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00010\u0004\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0005"}, d2 = {"ADAPTIVE_DISH_FIRST_GRID_ID_PREFIX", "", "menuDishFirstAdaptiveGridPlacementKey", "dishIds", "", "tejas"}, k = 2, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class GridDishFirstIdKt {

    @NotNull
    public static final String ADAPTIVE_DISH_FIRST_GRID_ID_PREFIX = "menu-dish-first-grid:";

    @NotNull
    public static final String menuDishFirstAdaptiveGridPlacementKey(@NotNull List<String> list) {
        list.getClass();
        return ADAPTIVE_DISH_FIRST_GRID_ID_PREFIX.concat(CollectionsKt.b0(list, ",", null, null, null, 62));
    }
}
