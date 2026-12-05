package in.swiggy.android.tejas.feature.events.grid.transformers;

import com.swiggy.gandalf.widgets.v2.Margin;
import in.swiggy.android.tejas.commons.feature.listing.clusterwidget.datamodel.WidgetMargin;

/* JADX INFO: loaded from: classes7.dex */
public final class d implements in.swiggy.android.tejas.commons.transformers.c {
    @Override // in.swiggy.android.tejas.commons.transformers.c
    public final Object transform(Object obj) {
        Margin margin = (Margin) obj;
        margin.getClass();
        return new WidgetMargin((int) margin.getTop(), (int) margin.getRight(), (int) margin.getBottom(), (int) margin.getLeft());
    }
}
