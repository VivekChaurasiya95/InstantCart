package in.swiggy.android.tejas.dinersone.feature.dineout.deals.transformers;

import com.swiggy.gandalf.widgets.v2.Cta;
import com.swiggy.gandalf.widgets.v2.Media;
import com.swiggy.gandalf.widgets.v2.MediaCard;
import com.swiggy.gandalf.widgets.v2.MenuImages;
import com.swiggy.gandalf.widgets.v2.RichText;
import com.swiggy.presentation.dinersone.v1.DealNote;
import com.swiggy.presentation.dinersone.v1.DineoutOffer;
import com.swiggy.presentation.dinersone.v1.Extremum;
import in.swiggy.android.tejas.commons.feature.dineout.deals.model.InventoryTextInfo;
import in.swiggy.android.tejas.commons.feature.dineout.deals.model.TicketDetail;
import in.swiggy.android.tejas.commons.feature.dineout.widgets.model.MinMaxCover;
import in.swiggy.android.tejas.commons.transformers.c;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.b0;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\b\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ!\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u0019\u0010\u0011\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0010\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0013R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u0014¨\u0006\u0015"}, d2 = {"Lin/swiggy/android/tejas/dinersone/feature/dineout/deals/transformers/TicketDetailTransformer;", "Lin/swiggy/android/tejas/commons/transformers/c;", "Lcom/swiggy/presentation/dinersone/v1/TicketDetail;", "Lin/swiggy/android/tejas/commons/feature/dineout/deals/model/TicketDetail;", "Lin/swiggy/android/tejas/dinersone/feature/dineout/deals/transformers/DineoutOfferTransformer;", "dineoutOfferTransformer", "Lin/swiggy/android/tejas/dinersone/feature/dineout/deals/transformers/DealNoteTransformer;", "dealNoteTransformer", "<init>", "(Lin/swiggy/android/tejas/dinersone/feature/dineout/deals/transformers/DineoutOfferTransformer;Lin/swiggy/android/tejas/dinersone/feature/dineout/deals/transformers/DealNoteTransformer;)V", "Lcom/swiggy/gandalf/widgets/v2/MenuImages;", "menuImages", "", "", "getMenuImages", "(Lcom/swiggy/gandalf/widgets/v2/MenuImages;)Ljava/util/List;", "t", "transform", "(Lcom/swiggy/presentation/dinersone/v1/TicketDetail;)Lin/swiggy/android/tejas/commons/feature/dineout/deals/model/TicketDetail;", "Lin/swiggy/android/tejas/dinersone/feature/dineout/deals/transformers/DineoutOfferTransformer;", "Lin/swiggy/android/tejas/dinersone/feature/dineout/deals/transformers/DealNoteTransformer;", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class TicketDetailTransformer implements c {

    @NotNull
    private final DealNoteTransformer dealNoteTransformer;

    @NotNull
    private final DineoutOfferTransformer dineoutOfferTransformer;

    public TicketDetailTransformer(@NotNull DineoutOfferTransformer dineoutOfferTransformer, @NotNull DealNoteTransformer dealNoteTransformer) {
        dineoutOfferTransformer.getClass();
        dealNoteTransformer.getClass();
        this.dineoutOfferTransformer = dineoutOfferTransformer;
        this.dealNoteTransformer = dealNoteTransformer;
    }

    private final List<String> getMenuImages(MenuImages menuImages) {
        List<MediaCard> media_cards;
        MediaCard mediaCard;
        List<Media> files;
        if (menuImages == null || (media_cards = menuImages.getMedia_cards()) == null || (mediaCard = (MediaCard) CollectionsKt.firstOrNull(media_cards)) == null || (files = mediaCard.getFiles()) == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj : files) {
            if (Intrinsics.e(((Media) obj).getType(), "IMAGE")) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList(b0.q(arrayList, 10));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            arrayList2.add(((Media) it.next()).getUrl());
        }
        return arrayList2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r22v4 */
    /* JADX WARN: Type inference failed for: r22v5, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r22v6 */
    /* JADX WARN: Type inference failed for: r3v0, types: [com.swiggy.gandalf.widgets.v2.RichText] */
    /* JADX WARN: Type inference failed for: r3v1 */
    /* JADX WARN: Type inference failed for: r3v3 */
    /* JADX WARN: Type inference failed for: r3v4 */
    @Override // in.swiggy.android.tejas.commons.transformers.c
    public TicketDetail transform(@NotNull com.swiggy.presentation.dinersone.v1.TicketDetail t) {
        RichText secondary_subtext;
        RichText secondary_subtext2;
        String title;
        Cta cta;
        Cta cta2;
        t.getClass();
        ?? title_color = 0;
        title_color = 0;
        if (Intrinsics.e(t, new com.swiggy.presentation.dinersone.v1.TicketDetail(null, title_color, null, null, false, false, null, 0, null, null, null, 0, false, 0, null, null, null, 0, null, 524287, null))) {
            return null;
        }
        DineoutOfferTransformer dineoutOfferTransformer = this.dineoutOfferTransformer;
        DineoutOffer offer = t.getOffer();
        if (offer == null) {
            offer = new DineoutOffer(null, null, null, null, null, null, null, null, null, null, false, null, null, null, null, null, null, null, null, null, null, null, null, null, 16777215, null);
        }
        in.swiggy.android.tejas.commons.feature.dineout.deals.model.DineoutOffer dineoutOfferTransform = dineoutOfferTransformer.transform(offer);
        DealNoteTransformer dealNoteTransformer = this.dealNoteTransformer;
        DealNote deal_note = t.getDeal_note();
        if (deal_note == null) {
            deal_note = new DealNote(null, null, null, null, null, false, null, null, null, 511, null);
        }
        in.swiggy.android.tejas.commons.feature.dineout.deals.model.DealNote dealNoteTransform = dealNoteTransformer.transform(deal_note);
        DineoutOffer offer2 = t.getOffer();
        String text = (offer2 == null || (cta2 = offer2.getCta()) == null) ? null : cta2.getText();
        String str = text == null ? "" : text;
        DineoutOffer offer3 = t.getOffer();
        String link = (offer3 == null || (cta = offer3.getCta()) == null) ? null : cta.getLink();
        InventoryTextInfo inventoryTextInfo = new InventoryTextInfo(str, link == null ? "" : link, null, null, null, 28, null);
        List<String> menuImages = getMenuImages(t.getMenu_images());
        RichText inventory_details = t.getInventory_details();
        String title2 = inventory_details != null ? inventory_details.getTitle() : null;
        String str2 = title2 == null ? "" : title2;
        RichText inventory_details2 = t.getInventory_details();
        String title_color2 = inventory_details2 != null ? inventory_details2.getTitle_color() : null;
        InventoryTextInfo inventoryTextInfo2 = new InventoryTextInfo(str2, null, null, title_color2 == null ? "" : title_color2, null, 22, null);
        String display_fee = t.getDisplay_fee();
        DealNote reminder_note = t.getReminder_note();
        String title3 = reminder_note != null ? reminder_note.getTitle() : null;
        String str3 = title3 == null ? "" : title3;
        DealNote reminder_note2 = t.getReminder_note();
        String text2 = reminder_note2 != null ? reminder_note2.getText() : null;
        InventoryTextInfo inventoryTextInfo3 = new InventoryTextInfo(str3, null, text2 == null ? "" : text2, null, null, 26, null);
        Extremum min_max_cover = t.getMin_max_cover();
        int min = min_max_cover != null ? min_max_cover.getMin() : 0;
        Extremum min_max_cover2 = t.getMin_max_cover();
        MinMaxCover minMaxCover = new MinMaxCover(min, min_max_cover2 != null ? min_max_cover2.getMax() : 0);
        String deal_category = t.getDeal_category();
        int discount_percentage = t.getDiscount_percentage();
        int ticket_id = t.getTicket_id();
        DineoutOffer offer4 = t.getOffer();
        String str4 = (offer4 == null || (secondary_subtext2 = offer4.getSecondary_subtext()) == null || (title = secondary_subtext2.getTitle()) == null) ? "" : title;
        DineoutOffer offer5 = t.getOffer();
        if (offer5 != null && (secondary_subtext = offer5.getSecondary_subtext()) != null) {
            title_color = secondary_subtext.getTitle_color();
        }
        return new TicketDetail(dineoutOfferTransform, inventoryTextInfo, inventoryTextInfo2, menuImages, display_fee, "", minMaxCover, deal_category, dealNoteTransform, discount_percentage, ticket_id, new InventoryTextInfo(str4, null, null, title_color == 0 ? "" : title_color, null, 22, null), inventoryTextInfo3);
    }
}
