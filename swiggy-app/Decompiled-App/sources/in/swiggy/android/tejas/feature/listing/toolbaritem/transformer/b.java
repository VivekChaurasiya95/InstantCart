package in.swiggy.android.tejas.feature.listing.toolbaritem.transformer;

import com.swiggy.presentation.food.v2.ToolBarItemList;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class b implements in.swiggy.android.tejas.commons.transformers.c {

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c toolbarItemListTransformer;

    public b(c cVar) {
        this.toolbarItemListTransformer = cVar;
    }

    @Override // in.swiggy.android.tejas.commons.transformers.c
    public final Object transform(Object obj) {
        ToolBarItemList toolBarItemList = (ToolBarItemList) obj;
        toolBarItemList.getClass();
        in.swiggy.android.tejas.feature.listing.toolbaritem.model.c cVar = (in.swiggy.android.tejas.feature.listing.toolbaritem.model.c) this.toolbarItemListTransformer.transform(toolBarItemList);
        if (cVar != null) {
            return new in.swiggy.android.tejas.feature.listing.toolbaritem.model.d(cVar);
        }
        return null;
    }
}
