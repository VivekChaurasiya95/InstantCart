package in.swiggy.android.tejas.feature.listing.grid.transformer.v2.textbox;

import in.swiggy.android.tejas.commons.listing.grid.model.GridWidgetItem;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.collections.a0;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class a extends GridWidgetItem {

    @NotNull
    private final List<f> info;

    public a(ArrayList arrayList) {
        this.info = arrayList;
    }

    public final List getInfo() {
        return this.info;
    }

    @Override // in.swiggy.android.tejas.commons.listing.grid.model.GridWidgetItem
    public final int getItemsCount() {
        List<f> list = this.info;
        int i2 = 0;
        if ((list instanceof Collection) && list.isEmpty()) {
            return 0;
        }
        for (f fVar : list) {
            String title = fVar.getData().getTitle();
            if (title != null && !StringsKt.T(title) && fVar.getData().getHeaderStyling() != null && (i2 = i2 + 1) < 0) {
                a0.o();
                throw null;
            }
        }
        return i2;
    }
}
