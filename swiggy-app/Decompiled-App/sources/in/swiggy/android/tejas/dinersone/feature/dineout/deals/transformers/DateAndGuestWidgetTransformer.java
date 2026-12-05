package in.swiggy.android.tejas.dinersone.feature.dineout.deals.transformers;

import com.swiggy.presentation.dinersone.v1.DateAndGuestWidget;
import com.swiggy.presentation.dinersone.v1.DealTimingInfo;
import com.swiggy.presentation.dinersone.v1.TicketDetail;
import in.swiggy.android.tejas.commons.feature.dineout.deals.model.CombinedInventoryEntity;
import in.swiggy.android.tejas.commons.feature.dineout.deals.model.DateAndGuestData;
import in.swiggy.android.tejas.commons.transformers.c;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0019\u0010\u000b\u001a\u0004\u0018\u00010\u00032\u0006\u0010\n\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000b\u0010\fR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\rR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u000e¨\u0006\u000f"}, d2 = {"Lin/swiggy/android/tejas/dinersone/feature/dineout/deals/transformers/DateAndGuestWidgetTransformer;", "Lin/swiggy/android/tejas/commons/transformers/c;", "Lcom/swiggy/presentation/dinersone/v1/DateAndGuestWidget;", "Lin/swiggy/android/tejas/commons/feature/dineout/deals/model/DateAndGuestData;", "Lin/swiggy/android/tejas/dinersone/feature/dineout/widgets/transformers/TicketDetailTransformer;", "ticketDetailTransformer", "Lin/swiggy/android/tejas/dinersone/feature/dineout/deals/transformers/CombinedInventoryEntityTransformer;", "combinedInventoryTransformer", "<init>", "(Lin/swiggy/android/tejas/dinersone/feature/dineout/widgets/transformers/TicketDetailTransformer;Lin/swiggy/android/tejas/dinersone/feature/dineout/deals/transformers/CombinedInventoryEntityTransformer;)V", "t", "transform", "(Lcom/swiggy/presentation/dinersone/v1/DateAndGuestWidget;)Lin/swiggy/android/tejas/commons/feature/dineout/deals/model/DateAndGuestData;", "Lin/swiggy/android/tejas/dinersone/feature/dineout/widgets/transformers/TicketDetailTransformer;", "Lin/swiggy/android/tejas/dinersone/feature/dineout/deals/transformers/CombinedInventoryEntityTransformer;", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class DateAndGuestWidgetTransformer implements c {

    @NotNull
    private final CombinedInventoryEntityTransformer combinedInventoryTransformer;

    @NotNull
    private final in.swiggy.android.tejas.dinersone.feature.dineout.widgets.transformers.TicketDetailTransformer ticketDetailTransformer;

    public DateAndGuestWidgetTransformer(@NotNull in.swiggy.android.tejas.dinersone.feature.dineout.widgets.transformers.TicketDetailTransformer ticketDetailTransformer, @NotNull CombinedInventoryEntityTransformer combinedInventoryEntityTransformer) {
        ticketDetailTransformer.getClass();
        combinedInventoryEntityTransformer.getClass();
        this.ticketDetailTransformer = ticketDetailTransformer;
        this.combinedInventoryTransformer = combinedInventoryEntityTransformer;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // in.swiggy.android.tejas.commons.transformers.c
    public DateAndGuestData transform(@NotNull DateAndGuestWidget t) {
        t.getClass();
        DateAndGuestData dateAndGuestData = null;
        ByteString byteString = null;
        if (Intrinsics.e(t, new DateAndGuestWidget(null, 0 == true ? 1 : 0, byteString, 7, null))) {
            return null;
        }
        CombinedInventoryEntityTransformer combinedInventoryEntityTransformer = this.combinedInventoryTransformer;
        DealTimingInfo deal_timing_info = t.getDeal_timing_info();
        if (deal_timing_info == null) {
            deal_timing_info = new DealTimingInfo(null, null, null, null, false, null, false, null, null, 511, null);
        }
        CombinedInventoryEntity combinedInventoryEntityTransform = combinedInventoryEntityTransformer.transform(deal_timing_info);
        if (combinedInventoryEntityTransform != null) {
            in.swiggy.android.tejas.dinersone.feature.dineout.widgets.transformers.TicketDetailTransformer ticketDetailTransformer = this.ticketDetailTransformer;
            TicketDetail ticket_detail = t.getTicket_detail();
            if (ticket_detail == null) {
                ticket_detail = new TicketDetail(null, null, null, null, false, false, null, 0, null, null, null, 0, false, 0, null, null, null, 0, null, 524287, null);
            }
            dateAndGuestData = new DateAndGuestData(ticketDetailTransformer.transform(ticket_detail), combinedInventoryEntityTransform);
        }
        return dateAndGuestData;
    }
}
