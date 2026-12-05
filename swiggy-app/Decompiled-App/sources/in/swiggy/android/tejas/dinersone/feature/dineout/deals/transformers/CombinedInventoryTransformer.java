package in.swiggy.android.tejas.dinersone.feature.dineout.deals.transformers;

import com.swiggy.gandalf.widgets.v2.RichText;
import com.swiggy.presentation.dinersone.v1.CombinedTicketListingInfo;
import com.swiggy.presentation.dinersone.v1.DealDateInfo;
import com.swiggy.presentation.dinersone.v1.DealTimingInfo;
import com.swiggy.presentation.dinersone.v1.Styles;
import in.swiggy.android.tejas.commons.feature.dineout.deals.model.CombinedInventoryInfo;
import in.swiggy.android.tejas.commons.feature.dineout.deals.model.CombinedInventoryOffers;
import in.swiggy.android.tejas.commons.feature.dineout.deals.model.DealDateInfoInternal;
import in.swiggy.android.tejas.commons.feature.dineout.deals.model.InventoryTextInfo;
import in.swiggy.android.tejas.commons.feature.dineout.deals.model.SlotStylesData;
import in.swiggy.android.tejas.commons.transformers.c;
import in.swiggy.android.tejas.dinersone.feature.dineout.widgets.transformers.DateDisplayTypeTransformer;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B1\b\u0007\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0011\u001a\u00020\u00032\u0006\u0010\u0010\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0013R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u0014R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0015R\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0016R\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u0017¨\u0006\u0018"}, d2 = {"Lin/swiggy/android/tejas/dinersone/feature/dineout/deals/transformers/CombinedInventoryTransformer;", "Lin/swiggy/android/tejas/commons/transformers/c;", "Lcom/swiggy/presentation/dinersone/v1/DealTimingInfo;", "Lin/swiggy/android/tejas/commons/feature/dineout/deals/model/CombinedInventoryInfo;", "Lin/swiggy/android/tejas/dinersone/feature/dineout/deals/transformers/CombinedInventoryOffersTransformer;", "combinedInventoryOffersTransformer", "Lin/swiggy/android/tejas/dinersone/feature/dineout/deals/transformers/CombinedInventoryDatesTransformer;", "combinedInventoryDatesTransformer", "Lin/swiggy/android/tejas/dinersone/feature/dineout/deals/transformers/SlotStyleTransformer;", "slotStyleTransformer", "Lin/swiggy/android/tejas/dinersone/feature/dineout/widgets/transformers/DateDisplayTypeTransformer;", "dateDisplayTypeTransformer", "Lin/swiggy/android/tejas/dinersone/feature/dineout/deals/transformers/SlotGroupHeaderTransformer;", "slotGroupHeaderTransformer", "<init>", "(Lin/swiggy/android/tejas/dinersone/feature/dineout/deals/transformers/CombinedInventoryOffersTransformer;Lin/swiggy/android/tejas/dinersone/feature/dineout/deals/transformers/CombinedInventoryDatesTransformer;Lin/swiggy/android/tejas/dinersone/feature/dineout/deals/transformers/SlotStyleTransformer;Lin/swiggy/android/tejas/dinersone/feature/dineout/widgets/transformers/DateDisplayTypeTransformer;Lin/swiggy/android/tejas/dinersone/feature/dineout/deals/transformers/SlotGroupHeaderTransformer;)V", "t", "transform", "(Lcom/swiggy/presentation/dinersone/v1/DealTimingInfo;)Lin/swiggy/android/tejas/commons/feature/dineout/deals/model/CombinedInventoryInfo;", "Lin/swiggy/android/tejas/dinersone/feature/dineout/deals/transformers/CombinedInventoryOffersTransformer;", "Lin/swiggy/android/tejas/dinersone/feature/dineout/deals/transformers/CombinedInventoryDatesTransformer;", "Lin/swiggy/android/tejas/dinersone/feature/dineout/deals/transformers/SlotStyleTransformer;", "Lin/swiggy/android/tejas/dinersone/feature/dineout/widgets/transformers/DateDisplayTypeTransformer;", "Lin/swiggy/android/tejas/dinersone/feature/dineout/deals/transformers/SlotGroupHeaderTransformer;", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class CombinedInventoryTransformer implements c {

    @NotNull
    private final CombinedInventoryDatesTransformer combinedInventoryDatesTransformer;

    @NotNull
    private final CombinedInventoryOffersTransformer combinedInventoryOffersTransformer;

    @NotNull
    private final DateDisplayTypeTransformer dateDisplayTypeTransformer;

    @NotNull
    private final SlotGroupHeaderTransformer slotGroupHeaderTransformer;

    @NotNull
    private final SlotStyleTransformer slotStyleTransformer;

    public CombinedInventoryTransformer(@NotNull CombinedInventoryOffersTransformer combinedInventoryOffersTransformer, @NotNull CombinedInventoryDatesTransformer combinedInventoryDatesTransformer, @NotNull SlotStyleTransformer slotStyleTransformer, @NotNull DateDisplayTypeTransformer dateDisplayTypeTransformer, @NotNull SlotGroupHeaderTransformer slotGroupHeaderTransformer) {
        combinedInventoryOffersTransformer.getClass();
        combinedInventoryDatesTransformer.getClass();
        slotStyleTransformer.getClass();
        dateDisplayTypeTransformer.getClass();
        slotGroupHeaderTransformer.getClass();
        this.combinedInventoryOffersTransformer = combinedInventoryOffersTransformer;
        this.combinedInventoryDatesTransformer = combinedInventoryDatesTransformer;
        this.slotStyleTransformer = slotStyleTransformer;
        this.dateDisplayTypeTransformer = dateDisplayTypeTransformer;
        this.slotGroupHeaderTransformer = slotGroupHeaderTransformer;
    }

    @Override // in.swiggy.android.tejas.commons.transformers.c
    @NotNull
    public CombinedInventoryInfo transform(@NotNull DealTimingInfo t) {
        t.getClass();
        SlotStyleTransformer slotStyleTransformer = this.slotStyleTransformer;
        Styles slot_styles = t.getSlot_styles();
        if (slot_styles == null) {
            slot_styles = new Styles(null, null, null, null, 15, null);
        }
        SlotStylesData slotStylesDataTransform = slotStyleTransformer.transform(slot_styles);
        CombinedInventoryOffersTransformer combinedInventoryOffersTransformer = this.combinedInventoryOffersTransformer;
        CombinedTicketListingInfo offers = t.getOffers();
        if (offers == null) {
            offers = new CombinedTicketListingInfo(null, null, null, null, 15, null);
        }
        CombinedInventoryOffers combinedInventoryOffersTransform = combinedInventoryOffersTransformer.transform(offers);
        List<DealDateInfo> dates = t.getDates();
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = dates.iterator();
        while (it.hasNext()) {
            DealDateInfoInternal dealDateInfoInternalTransform = this.combinedInventoryDatesTransformer.transform((DealDateInfo) it.next());
            if (dealDateInfoInternalTransform != null) {
                dealDateInfoInternalTransform.setDateStyles(slotStylesDataTransform);
            }
            if (dealDateInfoInternalTransform != null) {
                arrayList.add(dealDateInfoInternalTransform);
            }
        }
        RichText header_ = t.getHeader_();
        String title = header_ != null ? header_.getTitle() : null;
        String str = title == null ? "" : title;
        RichText header_2 = t.getHeader_();
        String subtitle = header_2 != null ? header_2.getSubtitle() : null;
        String str2 = subtitle == null ? "" : subtitle;
        RichText header_3 = t.getHeader_();
        String title_color = header_3 != null ? header_3.getTitle_color() : null;
        return new CombinedInventoryInfo(new InventoryTextInfo(str, null, str2, title_color == null ? "" : title_color, null, 18, null), combinedInventoryOffersTransform, arrayList, t.getIs_slot_sold_out_enabled(), t.getIs_offer_default_selection_enabled(), this.dateDisplayTypeTransformer.transform(t.getDisplay_type()), this.slotGroupHeaderTransformer.transform(t.getSlot_group_header()));
    }
}
