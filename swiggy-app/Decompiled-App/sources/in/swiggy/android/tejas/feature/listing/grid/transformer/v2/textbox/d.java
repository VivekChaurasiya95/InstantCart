package in.swiggy.android.tejas.feature.listing.grid.transformer.v2.textbox;

import in.swiggy.android.tejas.commons.listing.grid.model.GridWidgetItem;
import java.util.ArrayList;
import java.util.List;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class d extends GridWidgetItem {

    @NotNull
    private final List<h> info;

    public d(ArrayList arrayList) {
        this.info = arrayList;
    }

    public final List getInfo() {
        return this.info;
    }

    @Override // in.swiggy.android.tejas.commons.listing.grid.model.GridWidgetItem
    public final int getItemsCount() {
        int i2 = 0;
        for (h hVar : this.info) {
            String text = hVar.a().getText();
            if (text != null && !StringsKt.T(text) && hVar.a().getHeaderStyling() != null) {
                i2++;
            }
        }
        return i2;
    }
}
