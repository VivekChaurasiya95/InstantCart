package in.swiggy.android.feature.home.bookinghud;

import in.swiggy.android.tejas.commons.listing.grid.model.GridWidgetItem;
import kotlin.collections.builders.MapBuilder;

/* JADX INFO: loaded from: classes6.dex */
public final class e implements in.swiggy.android.gridsectionfactory.interfaces.a {
    @Override // in.swiggy.android.gridsectionfactory.interfaces.a
    public final in.swiggy.android.widget.commons.grid.a a(GridWidgetItem gridWidgetItem, in.swiggy.android.gridsectionfactory.models.a aVar, MapBuilder mapBuilder) {
        gridWidgetItem.getClass();
        b bVar = gridWidgetItem instanceof b ? (b) gridWidgetItem : null;
        if (bVar == null) {
            return null;
        }
        return new com.airbnb.lottie.model.animatable.c(bVar);
    }
}
