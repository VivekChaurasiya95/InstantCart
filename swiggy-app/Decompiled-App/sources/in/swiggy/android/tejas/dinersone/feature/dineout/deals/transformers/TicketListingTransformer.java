package in.swiggy.android.tejas.dinersone.feature.dineout.deals.transformers;

import com.swiggy.gandalf.widgets.v2.Cta;
import com.swiggy.gandalf.widgets.v2.Footer;
import com.swiggy.gandalf.widgets.v2.Header;
import com.swiggy.presentation.dinersone.v1.Styles;
import com.swiggy.presentation.dinersone.v1.TicketDetail;
import com.swiggy.presentation.dinersone.v1.TicketListing;
import in.swiggy.android.tejas.commons.feature.dineout.deals.model.InventoryTextInfo;
import in.swiggy.android.tejas.commons.feature.dineout.deals.model.SlotStylesData;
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
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0019\u0010\u000b\u001a\u0004\u0018\u00010\u00032\u0006\u0010\n\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000b\u0010\fR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\rR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u000e¨\u0006\u000f"}, d2 = {"Lin/swiggy/android/tejas/dinersone/feature/dineout/deals/transformers/TicketListingTransformer;", "Lin/swiggy/android/tejas/commons/transformers/c;", "Lcom/swiggy/presentation/dinersone/v1/TicketListing;", "Lin/swiggy/android/tejas/commons/feature/dineout/deals/model/TicketListings;", "Lin/swiggy/android/tejas/dinersone/feature/dineout/deals/transformers/TicketDetailTransformer;", "ticketDetailTransformer", "Lin/swiggy/android/tejas/dinersone/feature/dineout/deals/transformers/SlotStyleTransformer;", "slotStyleTransformer", "<init>", "(Lin/swiggy/android/tejas/dinersone/feature/dineout/deals/transformers/TicketDetailTransformer;Lin/swiggy/android/tejas/dinersone/feature/dineout/deals/transformers/SlotStyleTransformer;)V", "t", "transform", "(Lcom/swiggy/presentation/dinersone/v1/TicketListing;)Lin/swiggy/android/tejas/commons/feature/dineout/deals/model/TicketListings;", "Lin/swiggy/android/tejas/dinersone/feature/dineout/deals/transformers/TicketDetailTransformer;", "Lin/swiggy/android/tejas/dinersone/feature/dineout/deals/transformers/SlotStyleTransformer;", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class TicketListingTransformer implements c {

    @NotNull
    private final SlotStyleTransformer slotStyleTransformer;

    @NotNull
    private final TicketDetailTransformer ticketDetailTransformer;

    public TicketListingTransformer(@NotNull TicketDetailTransformer ticketDetailTransformer, @NotNull SlotStyleTransformer slotStyleTransformer) {
        ticketDetailTransformer.getClass();
        slotStyleTransformer.getClass();
        this.ticketDetailTransformer = ticketDetailTransformer;
        this.slotStyleTransformer = slotStyleTransformer;
    }

    @Override // in.swiggy.android.tejas.commons.transformers.c
    public TicketListings transform(@NotNull TicketListing t) {
        Cta cta;
        Footer.FooterStyle footer_styling;
        Header.HeaderStyle header_styling;
        Header.HeaderStyle header_styling2;
        t.getClass();
        String link = null;
        if (Intrinsics.e(t, new TicketListing(null, null, null, null, null, null, null, null, 255, null))) {
            return null;
        }
        List<TicketDetail> ticket_details = t.getTicket_details();
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = ticket_details.iterator();
        while (it.hasNext()) {
            in.swiggy.android.tejas.commons.feature.dineout.deals.model.TicketDetail ticketDetailTransform = this.ticketDetailTransformer.transform((TicketDetail) it.next());
            if (ticketDetailTransform != null) {
                arrayList.add(ticketDetailTransform);
            }
        }
        SlotStyleTransformer slotStyleTransformer = this.slotStyleTransformer;
        Styles slot_styles = t.getSlot_styles();
        if (slot_styles == null) {
            slot_styles = new Styles(null, null, null, null, 15, null);
        }
        SlotStylesData slotStylesDataTransform = slotStyleTransformer.transform(slot_styles);
        Header disabled_header = t.getDisabled_header();
        String title = disabled_header != null ? disabled_header.getTitle() : null;
        String str = title == null ? "" : title;
        Header disabled_header2 = t.getDisabled_header();
        String image_id = disabled_header2 != null ? disabled_header2.getImage_id() : null;
        String str2 = image_id == null ? "" : image_id;
        Header disabled_header3 = t.getDisabled_header();
        String title_color = (disabled_header3 == null || (header_styling2 = disabled_header3.getHeader_styling()) == null) ? null : header_styling2.getTitle_color();
        InventoryTextInfo inventoryTextInfo = new InventoryTextInfo(str, null, null, title_color == null ? "" : title_color, str2, 6, null);
        Header header_ = t.getHeader_();
        String title2 = header_ != null ? header_.getTitle() : null;
        String str3 = title2 == null ? "" : title2;
        Header header_2 = t.getHeader_();
        String image_id2 = header_2 != null ? header_2.getImage_id() : null;
        String str4 = image_id2 == null ? "" : image_id2;
        Header header_3 = t.getHeader_();
        String title_color2 = (header_3 == null || (header_styling = header_3.getHeader_styling()) == null) ? null : header_styling.getTitle_color();
        InventoryTextInfo inventoryTextInfo2 = new InventoryTextInfo(str3, null, null, title_color2 == null ? "" : title_color2, str4, 6, null);
        Footer footer = t.getFooter();
        String text = footer != null ? footer.getText() : null;
        String str5 = text == null ? "" : text;
        Footer footer2 = t.getFooter();
        String text_color = (footer2 == null || (footer_styling = footer2.getFooter_styling()) == null) ? null : footer_styling.getText_color();
        String str6 = text_color == null ? "" : text_color;
        Footer footer3 = t.getFooter();
        if (footer3 != null && (cta = footer3.getCta()) != null) {
            link = cta.getLink();
        }
        return new TicketListings(inventoryTextInfo, inventoryTextInfo2, new InventoryTextInfo(str5, link == null ? "" : link, null, str6, null, 20, null), t.getBackground_color(), arrayList, slotStylesDataTransform);
    }
}
