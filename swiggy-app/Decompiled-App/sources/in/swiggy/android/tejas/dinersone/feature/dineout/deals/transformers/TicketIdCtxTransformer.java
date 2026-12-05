package in.swiggy.android.tejas.dinersone.feature.dineout.deals.transformers;

import com.swiggy.gandalf.widgets.v2.RichText;
import com.swiggy.presentation.dinersone.v1.SlotInfo;
import in.swiggy.android.tejas.commons.feature.dineout.deals.model.TicketIdCtx;
import in.swiggy.android.tejas.commons.transformers.c;
import kotlin.Metadata;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\t\b\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\u0007\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lin/swiggy/android/tejas/dinersone/feature/dineout/deals/transformers/TicketIdCtxTransformer;", "Lin/swiggy/android/tejas/commons/transformers/c;", "Lcom/swiggy/presentation/dinersone/v1/SlotInfo;", "Lin/swiggy/android/tejas/commons/feature/dineout/deals/model/TicketIdCtx;", "<init>", "()V", "t", "transform", "(Lcom/swiggy/presentation/dinersone/v1/SlotInfo;)Lin/swiggy/android/tejas/commons/feature/dineout/deals/model/TicketIdCtx;", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class TicketIdCtxTransformer implements c {
    @Override // in.swiggy.android.tejas.commons.transformers.c
    @NotNull
    public TicketIdCtx transform(@NotNull SlotInfo t) {
        t.getClass();
        int slot_id = t.getSlot_id();
        int available_inventory_count = t.getAvailable_inventory_count();
        String title = t.getTitle();
        Float fValueOf = Float.valueOf(t.getBooking_price());
        Float fValueOf2 = Float.valueOf(t.getFlash_booking_price());
        Float fValueOf3 = Float.valueOf(t.getDiscount_percentage());
        String display_fee = t.getDisplay_fee();
        RichText subtitle = t.getSubtitle();
        String title2 = subtitle != null ? subtitle.getTitle() : null;
        if (title2 == null) {
            title2 = "";
        }
        RichText subtitle2 = t.getSubtitle();
        String title_color = subtitle2 != null ? subtitle2.getTitle_color() : null;
        return new TicketIdCtx(slot_id, available_inventory_count, title, fValueOf, fValueOf2, fValueOf3, display_fee, title2, title_color != null ? title_color : "", t.getShow_inventory());
    }
}
