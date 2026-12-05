package in.swiggy.android.tejas.dinersone.feature.dineout.deals.transformers;

import com.swiggy.gandalf.widgets.v2.Footer;
import com.swiggy.gandalf.widgets.v2.Header;
import com.swiggy.presentation.dinersone.v1.CombinedTicketListingInfo;
import com.swiggy.presentation.dinersone.v1.TicketListing;
import in.swiggy.android.tejas.commons.feature.dineout.deals.model.CombinedInventoryOffers;
import in.swiggy.android.tejas.commons.feature.dineout.deals.model.InventoryTextInfo;
import in.swiggy.android.tejas.commons.feature.dineout.deals.model.TicketListings;
import in.swiggy.android.tejas.commons.transformers.c;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0019\u0010\t\u001a\u0004\u0018\u00010\u00032\u0006\u0010\b\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u000b¨\u0006\f"}, d2 = {"Lin/swiggy/android/tejas/dinersone/feature/dineout/deals/transformers/CombinedInventoryOffersTransformer;", "Lin/swiggy/android/tejas/commons/transformers/c;", "Lcom/swiggy/presentation/dinersone/v1/CombinedTicketListingInfo;", "Lin/swiggy/android/tejas/commons/feature/dineout/deals/model/CombinedInventoryOffers;", "Lin/swiggy/android/tejas/dinersone/feature/dineout/deals/transformers/TicketListingTransformer;", "ticketListingTransformer", "<init>", "(Lin/swiggy/android/tejas/dinersone/feature/dineout/deals/transformers/TicketListingTransformer;)V", "t", "transform", "(Lcom/swiggy/presentation/dinersone/v1/CombinedTicketListingInfo;)Lin/swiggy/android/tejas/commons/feature/dineout/deals/model/CombinedInventoryOffers;", "Lin/swiggy/android/tejas/dinersone/feature/dineout/deals/transformers/TicketListingTransformer;", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class CombinedInventoryOffersTransformer implements c {

    @NotNull
    private final TicketListingTransformer ticketListingTransformer;

    public CombinedInventoryOffersTransformer(@NotNull TicketListingTransformer ticketListingTransformer) {
        ticketListingTransformer.getClass();
        this.ticketListingTransformer = ticketListingTransformer;
    }

    @Override // in.swiggy.android.tejas.commons.transformers.c
    public CombinedInventoryOffers transform(@NotNull CombinedTicketListingInfo t) {
        Footer.FooterStyle footer_styling;
        String text;
        Header.HeaderStyle header_styling;
        t.getClass();
        String text_color = null;
        if (Intrinsics.e(t, new CombinedTicketListingInfo(null, null, null, null, 15, null))) {
            return null;
        }
        List<TicketListing> ticket_listings = t.getTicket_listings();
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = ticket_listings.iterator();
        while (it.hasNext()) {
            TicketListings ticketListingsTransform = this.ticketListingTransformer.transform((TicketListing) it.next());
            if (ticketListingsTransform != null) {
                arrayList.add(ticketListingsTransform);
            }
        }
        Header header_ = t.getHeader_();
        String title = header_ != null ? header_.getTitle() : null;
        if (title == null) {
            title = "";
        }
        Header header_2 = t.getHeader_();
        String title_color = (header_2 == null || (header_styling = header_2.getHeader_styling()) == null) ? null : header_styling.getTitle_color();
        InventoryTextInfo inventoryTextInfo = new InventoryTextInfo(title, null, null, title_color == null ? "" : title_color, null, 22, null);
        Footer footer = t.getFooter();
        String str = (footer == null || (text = footer.getText()) == null) ? "" : text;
        Footer footer2 = t.getFooter();
        if (footer2 != null && (footer_styling = footer2.getFooter_styling()) != null) {
            text_color = footer_styling.getText_color();
        }
        return new CombinedInventoryOffers(inventoryTextInfo, new InventoryTextInfo(str, null, null, text_color == null ? "" : text_color, null, 22, null), arrayList);
    }
}
