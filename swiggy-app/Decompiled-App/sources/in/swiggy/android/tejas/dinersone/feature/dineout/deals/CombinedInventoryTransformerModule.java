package in.swiggy.android.tejas.dinersone.feature.dineout.deals;

import in.swiggy.android.tejas.commons.transformers.c;
import in.swiggy.android.tejas.dinersone.feature.dineout.deals.transformers.CombinedInventoryDatesTransformer;
import in.swiggy.android.tejas.dinersone.feature.dineout.deals.transformers.CombinedInventoryEntityTransformer;
import in.swiggy.android.tejas.dinersone.feature.dineout.deals.transformers.CombinedInventoryOffersTransformer;
import in.swiggy.android.tejas.dinersone.feature.dineout.deals.transformers.CombinedInventoryTransformer;
import in.swiggy.android.tejas.dinersone.feature.dineout.deals.transformers.DateAndGuestWidgetTransformer;
import in.swiggy.android.tejas.dinersone.feature.dineout.deals.transformers.DealNoteTransformer;
import in.swiggy.android.tejas.dinersone.feature.dineout.deals.transformers.DineoutOfferTransformer;
import in.swiggy.android.tejas.dinersone.feature.dineout.deals.transformers.SlotStyleTransformer;
import in.swiggy.android.tejas.dinersone.feature.dineout.deals.transformers.TicketDetailTransformer;
import in.swiggy.android.tejas.dinersone.feature.dineout.deals.transformers.TicketIdCtxTransformer;
import in.swiggy.android.tejas.dinersone.feature.dineout.deals.transformers.TicketListingTransformer;
import kotlin.Metadata;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000Î\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bg\u0018\u00002\u00020\u0001J#\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u00042\u0006\u0010\u0003\u001a\u00020\u0002H'¢\u0006\u0004\b\u0007\u0010\bJ#\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f0\u00042\u0006\u0010\n\u001a\u00020\tH'¢\u0006\u0004\b\r\u0010\u000eJ#\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00110\u00042\u0006\u0010\u0010\u001a\u00020\u000fH'¢\u0006\u0004\b\u0012\u0010\u0013J#\u0010\u0018\u001a\u000e\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u00170\u00042\u0006\u0010\u0015\u001a\u00020\u0014H'¢\u0006\u0004\b\u0018\u0010\u0019J#\u0010\u001e\u001a\u000e\u0012\u0004\u0012\u00020\u001c\u0012\u0004\u0012\u00020\u001d0\u00042\u0006\u0010\u001b\u001a\u00020\u001aH'¢\u0006\u0004\b\u001e\u0010\u001fJ#\u0010$\u001a\u000e\u0012\u0004\u0012\u00020\"\u0012\u0004\u0012\u00020#0\u00042\u0006\u0010!\u001a\u00020 H'¢\u0006\u0004\b$\u0010%J#\u0010*\u001a\u000e\u0012\u0004\u0012\u00020(\u0012\u0004\u0012\u00020)0\u00042\u0006\u0010'\u001a\u00020&H'¢\u0006\u0004\b*\u0010+J#\u00100\u001a\u000e\u0012\u0004\u0012\u00020.\u0012\u0004\u0012\u00020/0\u00042\u0006\u0010-\u001a\u00020,H'¢\u0006\u0004\b0\u00101J#\u00106\u001a\u000e\u0012\u0004\u0012\u000204\u0012\u0004\u0012\u0002050\u00042\u0006\u00103\u001a\u000202H'¢\u0006\u0004\b6\u00107J#\u0010<\u001a\u000e\u0012\u0004\u0012\u00020:\u0012\u0004\u0012\u00020;0\u00042\u0006\u00109\u001a\u000208H'¢\u0006\u0004\b<\u0010=J#\u0010B\u001a\u000e\u0012\u0004\u0012\u00020@\u0012\u0004\u0012\u00020A0\u00042\u0006\u0010?\u001a\u00020>H'¢\u0006\u0004\bB\u0010C¨\u0006DÀ\u0006\u0003"}, d2 = {"Lin/swiggy/android/tejas/dinersone/feature/dineout/deals/CombinedInventoryTransformerModule;", "", "Lin/swiggy/android/tejas/dinersone/feature/dineout/deals/transformers/CombinedInventoryEntityTransformer;", "combinedInventoryEntityTransformer", "Lin/swiggy/android/tejas/commons/transformers/c;", "Lcom/swiggy/presentation/dinersone/v1/DealTimingInfo;", "Lin/swiggy/android/tejas/commons/feature/dineout/deals/model/CombinedInventoryEntity;", "bindsCombinedInventoryEntityTransformer", "(Lin/swiggy/android/tejas/dinersone/feature/dineout/deals/transformers/CombinedInventoryEntityTransformer;)Lin/swiggy/android/tejas/commons/transformers/c;", "Lin/swiggy/android/tejas/dinersone/feature/dineout/deals/transformers/DateAndGuestWidgetTransformer;", "dateAndGuestWidgetTransformer", "Lcom/swiggy/presentation/dinersone/v1/DateAndGuestWidget;", "Lin/swiggy/android/tejas/commons/feature/dineout/deals/model/DateAndGuestData;", "bindsDateAndGuestWidgetTransformer", "(Lin/swiggy/android/tejas/dinersone/feature/dineout/deals/transformers/DateAndGuestWidgetTransformer;)Lin/swiggy/android/tejas/commons/transformers/c;", "Lin/swiggy/android/tejas/dinersone/feature/dineout/deals/transformers/CombinedInventoryTransformer;", "combinedInventoryTransformer", "Lin/swiggy/android/tejas/commons/feature/dineout/deals/model/CombinedInventoryInfo;", "bindsCombinedInventoryTransformer", "(Lin/swiggy/android/tejas/dinersone/feature/dineout/deals/transformers/CombinedInventoryTransformer;)Lin/swiggy/android/tejas/commons/transformers/c;", "Lin/swiggy/android/tejas/dinersone/feature/dineout/deals/transformers/CombinedInventoryOffersTransformer;", "combinedInventoryOffersTransformer", "Lcom/swiggy/presentation/dinersone/v1/CombinedTicketListingInfo;", "Lin/swiggy/android/tejas/commons/feature/dineout/deals/model/CombinedInventoryOffers;", "bindsCombinedInventoryOffersTransformer", "(Lin/swiggy/android/tejas/dinersone/feature/dineout/deals/transformers/CombinedInventoryOffersTransformer;)Lin/swiggy/android/tejas/commons/transformers/c;", "Lin/swiggy/android/tejas/dinersone/feature/dineout/deals/transformers/CombinedInventoryDatesTransformer;", "combinedInventoryDatesTransformer", "Lcom/swiggy/presentation/dinersone/v1/DealDateInfo;", "Lin/swiggy/android/tejas/commons/feature/dineout/deals/model/DealDateInfoInternal;", "bindsCombinedInventoryDatesTransformer", "(Lin/swiggy/android/tejas/dinersone/feature/dineout/deals/transformers/CombinedInventoryDatesTransformer;)Lin/swiggy/android/tejas/commons/transformers/c;", "Lin/swiggy/android/tejas/dinersone/feature/dineout/deals/transformers/TicketListingTransformer;", "ticketListingTransformer", "Lcom/swiggy/presentation/dinersone/v1/TicketListing;", "Lin/swiggy/android/tejas/commons/feature/dineout/deals/model/TicketListings;", "bindsTicketListingTransformer", "(Lin/swiggy/android/tejas/dinersone/feature/dineout/deals/transformers/TicketListingTransformer;)Lin/swiggy/android/tejas/commons/transformers/c;", "Lin/swiggy/android/tejas/dinersone/feature/dineout/deals/transformers/TicketDetailTransformer;", "ticketDetailTransformer", "Lcom/swiggy/presentation/dinersone/v1/TicketDetail;", "Lin/swiggy/android/tejas/commons/feature/dineout/deals/model/TicketDetail;", "bindsTicketDetailTransformer", "(Lin/swiggy/android/tejas/dinersone/feature/dineout/deals/transformers/TicketDetailTransformer;)Lin/swiggy/android/tejas/commons/transformers/c;", "Lin/swiggy/android/tejas/dinersone/feature/dineout/deals/transformers/DineoutOfferTransformer;", "dineoutOfferTransformer", "Lcom/swiggy/presentation/dinersone/v1/DineoutOffer;", "Lin/swiggy/android/tejas/commons/feature/dineout/deals/model/DineoutOffer;", "bindsDineoutOfferTransformer", "(Lin/swiggy/android/tejas/dinersone/feature/dineout/deals/transformers/DineoutOfferTransformer;)Lin/swiggy/android/tejas/commons/transformers/c;", "Lin/swiggy/android/tejas/dinersone/feature/dineout/deals/transformers/DealNoteTransformer;", "dealNoteTransformer", "Lcom/swiggy/presentation/dinersone/v1/DealNote;", "Lin/swiggy/android/tejas/commons/feature/dineout/deals/model/DealNote;", "bindsDealNoteTransformer", "(Lin/swiggy/android/tejas/dinersone/feature/dineout/deals/transformers/DealNoteTransformer;)Lin/swiggy/android/tejas/commons/transformers/c;", "Lin/swiggy/android/tejas/dinersone/feature/dineout/deals/transformers/SlotStyleTransformer;", "slotStyleTransformer", "Lcom/swiggy/presentation/dinersone/v1/Styles;", "Lin/swiggy/android/tejas/commons/feature/dineout/deals/model/SlotStylesData;", "bindsSlotStyleTransformer", "(Lin/swiggy/android/tejas/dinersone/feature/dineout/deals/transformers/SlotStyleTransformer;)Lin/swiggy/android/tejas/commons/transformers/c;", "Lin/swiggy/android/tejas/dinersone/feature/dineout/deals/transformers/TicketIdCtxTransformer;", "ticketIdCtxTransformer", "Lcom/swiggy/presentation/dinersone/v1/SlotInfo;", "Lin/swiggy/android/tejas/commons/feature/dineout/deals/model/TicketIdCtx;", "bindsTicketIdCtxTransformer", "(Lin/swiggy/android/tejas/dinersone/feature/dineout/deals/transformers/TicketIdCtxTransformer;)Lin/swiggy/android/tejas/commons/transformers/c;", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public interface CombinedInventoryTransformerModule {
    @NotNull
    c bindsCombinedInventoryDatesTransformer(@NotNull CombinedInventoryDatesTransformer combinedInventoryDatesTransformer);

    @NotNull
    c bindsCombinedInventoryEntityTransformer(@NotNull CombinedInventoryEntityTransformer combinedInventoryEntityTransformer);

    @NotNull
    c bindsCombinedInventoryOffersTransformer(@NotNull CombinedInventoryOffersTransformer combinedInventoryOffersTransformer);

    @NotNull
    c bindsCombinedInventoryTransformer(@NotNull CombinedInventoryTransformer combinedInventoryTransformer);

    @NotNull
    c bindsDateAndGuestWidgetTransformer(@NotNull DateAndGuestWidgetTransformer dateAndGuestWidgetTransformer);

    @NotNull
    c bindsDealNoteTransformer(@NotNull DealNoteTransformer dealNoteTransformer);

    @NotNull
    c bindsDineoutOfferTransformer(@NotNull DineoutOfferTransformer dineoutOfferTransformer);

    @NotNull
    c bindsSlotStyleTransformer(@NotNull SlotStyleTransformer slotStyleTransformer);

    @NotNull
    c bindsTicketDetailTransformer(@NotNull TicketDetailTransformer ticketDetailTransformer);

    @NotNull
    c bindsTicketIdCtxTransformer(@NotNull TicketIdCtxTransformer ticketIdCtxTransformer);

    @NotNull
    c bindsTicketListingTransformer(@NotNull TicketListingTransformer ticketListingTransformer);
}
