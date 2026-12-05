package in.swiggy.android.tejas.feature.listing.toolbaritem.transformer;

import com.swiggy.presentation.food.v2.ToolBarItem;
import com.swiggy.presentation.food.v2.ToolBarItemList;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class c implements in.swiggy.android.tejas.commons.transformers.c {

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c toolbarItemTransformer;

    public c(d dVar) {
        this.toolbarItemTransformer = dVar;
    }

    @Override // in.swiggy.android.tejas.commons.transformers.c
    public final Object transform(Object obj) {
        ToolBarItemList toolBarItemList = (ToolBarItemList) obj;
        toolBarItemList.getClass();
        List<ToolBarItem> tool_bar_items = toolBarItemList.getTool_bar_items();
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = tool_bar_items.iterator();
        while (it.hasNext()) {
            in.swiggy.android.tejas.feature.listing.toolbaritem.model.a aVar = (in.swiggy.android.tejas.feature.listing.toolbaritem.model.a) this.toolbarItemTransformer.transform((ToolBarItem) it.next());
            if (aVar != null) {
                arrayList.add(aVar);
            }
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        return new in.swiggy.android.tejas.feature.listing.toolbaritem.model.c(arrayList);
    }
}
