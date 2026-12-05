package in.swiggy.android.tejas.feature.events.ticketPurchase.transformers;

import com.swiggy.gandalf.widgets.v2.InventoryDetails;
import com.swiggy.gandalf.widgets.v2.TextInfo;
import in.swiggy.android.tejas.commons.model.TextInfoV2;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class a implements in.swiggy.android.tejas.commons.transformers.c {

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c textInfoTransformer;

    public a(in.swiggy.android.tejas.commons.transformers.c cVar) {
        cVar.getClass();
        this.textInfoTransformer = cVar;
    }

    @Override // in.swiggy.android.tejas.commons.transformers.c
    public final Object transform(Object obj) {
        InventoryDetails inventoryDetails = (InventoryDetails) obj;
        inventoryDetails.getClass();
        if (inventoryDetails.equals(new InventoryDetails(null, null, null, false, null, 0, 0, null, null, 511, null))) {
            return null;
        }
        in.swiggy.android.tejas.commons.transformers.c cVar = this.textInfoTransformer;
        TextInfo title = inventoryDetails.getTitle();
        if (title == null) {
            title = new TextInfo(null, null, null, false, null, null, null, 127, null);
        }
        TextInfoV2 textInfoV2 = (TextInfoV2) cVar.transform(title);
        String display_fee = inventoryDetails.getDisplay_fee();
        String strike_through_fee = inventoryDetails.getStrike_through_fee();
        boolean is_sold_out = inventoryDetails.getIs_sold_out();
        in.swiggy.android.tejas.commons.transformers.c cVar2 = this.textInfoTransformer;
        TextInfo sold_out_text = inventoryDetails.getSold_out_text();
        if (sold_out_text == null) {
            sold_out_text = new TextInfo(null, null, null, false, null, null, null, 127, null);
        }
        return new in.swiggy.android.tejas.feature.events.ticketPurchase.model.c(textInfoV2, display_fee, strike_through_fee, is_sold_out, (TextInfoV2) cVar2.transform(sold_out_text), inventoryDetails.getMin(), inventoryDetails.getMax(), inventoryDetails.getDiscount_text());
    }
}
