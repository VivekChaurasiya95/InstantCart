package in.swiggy.android.tejas.feature.events.ticketPurchase.transformers;

import com.swiggy.gandalf.widgets.v2.PageHeader;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class f implements in.swiggy.android.tejas.commons.transformers.c {

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c pageHeaderV2Transformer;

    public f(g gVar) {
        this.pageHeaderV2Transformer = gVar;
    }

    @Override // in.swiggy.android.tejas.commons.transformers.c
    public final Object transform(Object obj) {
        PageHeader pageHeader = (PageHeader) obj;
        pageHeader.getClass();
        in.swiggy.android.tejas.feature.events.ticketPurchase.model.h hVar = (in.swiggy.android.tejas.feature.events.ticketPurchase.model.h) this.pageHeaderV2Transformer.transform(pageHeader);
        if (hVar != null) {
            return new in.swiggy.android.tejas.feature.events.ticketPurchase.model.i(hVar);
        }
        return null;
    }
}
