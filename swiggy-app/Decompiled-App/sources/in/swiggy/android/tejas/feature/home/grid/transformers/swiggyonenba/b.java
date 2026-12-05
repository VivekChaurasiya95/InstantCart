package in.swiggy.android.tejas.feature.home.grid.transformers.swiggyonenba;

import com.swiggy.gandalf.widgets.v2.ItemStyle;
import com.swiggy.gandalf.widgets.v2.MxNSwiggyOneNBAWidget;
import com.swiggy.gandalf.widgets.v2.SwiggyOneNBAWidget;
import in.swiggy.android.tejas.commons.transformers.c;
import in.swiggy.android.tejas.feature.home.grid.transformers.fliptext.d;
import java.util.ArrayList;
import java.util.Iterator;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class b implements c {

    @NotNull
    private final c itemStyleTransformer;

    @NotNull
    private final c swiggyOneNBAItemTransformer;

    public b(a aVar, d dVar) {
        this.swiggyOneNBAItemTransformer = aVar;
        this.itemStyleTransformer = dVar;
    }

    @Override // in.swiggy.android.tejas.commons.transformers.c
    public final Object transform(Object obj) {
        MxNSwiggyOneNBAWidget mxNSwiggyOneNBAWidget = (MxNSwiggyOneNBAWidget) obj;
        mxNSwiggyOneNBAWidget.getClass();
        if (mxNSwiggyOneNBAWidget.equals(new MxNSwiggyOneNBAWidget(null, null, null, 7, null))) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        c cVar = this.itemStyleTransformer;
        ItemStyle style = mxNSwiggyOneNBAWidget.getStyle();
        if (style == null) {
            style = new ItemStyle(null, null, null, 7, null);
        }
        in.swiggy.android.tejas.commons.listing.grid.model.ItemStyle itemStyle = (in.swiggy.android.tejas.commons.listing.grid.model.ItemStyle) cVar.transform(style);
        if (itemStyle == null) {
            return null;
        }
        Iterator<T> it = mxNSwiggyOneNBAWidget.getInfo().iterator();
        while (it.hasNext()) {
            in.swiggy.android.tejas.feature.home.grid.model.swiggyonenba.a aVar = (in.swiggy.android.tejas.feature.home.grid.model.swiggyonenba.a) this.swiggyOneNBAItemTransformer.transform((SwiggyOneNBAWidget) it.next());
            if (aVar != null) {
                arrayList.add(aVar);
            }
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        return new in.swiggy.android.tejas.feature.home.grid.model.swiggyonenba.c(arrayList, itemStyle);
    }
}
