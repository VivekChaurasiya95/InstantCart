package in.swiggy.android.tejas.feature.listing.toolbaritem.transformer;

import com.swiggy.presentation.food.v2.ToolBarItem;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class a implements in.swiggy.android.tejas.commons.transformers.c {

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c toolbarItem;

    public a(d dVar) {
        this.toolbarItem = dVar;
    }

    @Override // in.swiggy.android.tejas.commons.transformers.c
    public final Object transform(Object obj) {
        ToolBarItem toolBarItem = (ToolBarItem) obj;
        toolBarItem.getClass();
        in.swiggy.android.tejas.feature.listing.toolbaritem.model.a aVar = (in.swiggy.android.tejas.feature.listing.toolbaritem.model.a) this.toolbarItem.transform(toolBarItem);
        if (aVar != null) {
            return new in.swiggy.android.tejas.feature.listing.toolbaritem.model.b(aVar);
        }
        return null;
    }
}
