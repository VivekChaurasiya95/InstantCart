package in.swiggy.android.tejas.dinersone.feature.dineout.restaurant.transformers;

import com.swiggy.gandalf.widgets.v2.Cta;
import com.swiggy.gandalf.widgets.v2.Footer;
import com.swiggy.gandalf.widgets.v2.Header;
import com.swiggy.presentation.dinersone.v1.DineoutOffer;
import com.swiggy.presentation.dinersone.v1.TicketDetail;
import com.swiggy.presentation.dinersone.v1.TicketListing;
import in.swiggy.android.tejas.commons.feature.dineout.widgets.model.TicketInfo;
import in.swiggy.android.tejas.commons.feature.listing.cta.model.CtaMetaInfo;
import in.swiggy.android.tejas.commons.feature.listing.cta.model.CtaPresentation;
import in.swiggy.android.tejas.commons.listing.cta.model.CTA;
import in.swiggy.android.tejas.commons.listing.grid.model.CornerRadius;
import in.swiggy.android.tejas.commons.listing.grid.model.Dimension;
import in.swiggy.android.tejas.commons.model.LabelFont;
import in.swiggy.android.tejas.commons.reminderWidgetV2.models.PaddingInfo;
import in.swiggy.android.tejas.commons.transformers.c;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.b0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\t\b\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\u0007\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lin/swiggy/android/tejas/dinersone/feature/dineout/restaurant/transformers/TicketInfoTransformer;", "Lin/swiggy/android/tejas/commons/transformers/c;", "Lcom/swiggy/presentation/dinersone/v1/TicketListing;", "Lin/swiggy/android/tejas/commons/feature/dineout/widgets/model/TicketInfo;", "<init>", "()V", "t", "transform", "(Lcom/swiggy/presentation/dinersone/v1/TicketListing;)Lin/swiggy/android/tejas/commons/feature/dineout/widgets/model/TicketInfo;", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class TicketInfoTransformer implements c {
    @Override // in.swiggy.android.tejas.commons.transformers.c
    @NotNull
    public TicketInfo transform(@NotNull TicketListing t) {
        Cta.CtaMeta meta_info;
        String cta_bg_color;
        Cta.CtaMeta meta_info2;
        String cta_text_color;
        Cta.CtaMeta meta_info3;
        Cta.CtaMeta meta_info4;
        String title;
        t.getClass();
        List<TicketDetail> ticket_details = t.getTicket_details();
        ArrayList arrayList = new ArrayList(b0.q(ticket_details, 10));
        Iterator<T> it = ticket_details.iterator();
        while (true) {
            String str = "";
            if (!it.hasNext()) {
                break;
            }
            DineoutOffer offer = ((TicketDetail) it.next()).getOffer();
            if (offer != null && (title = offer.getTitle()) != null) {
                str = title;
            }
            arrayList.add(str);
        }
        Cta cta = t.getCta();
        String cta_bg_color2 = (cta == null || (meta_info4 = cta.getMeta_info()) == null) ? null : meta_info4.getCta_bg_color();
        if (cta_bg_color2 == null) {
            cta_bg_color2 = "";
        }
        Cta cta2 = t.getCta();
        String text = cta2 != null ? cta2.getText() : null;
        if (text == null) {
            text = "";
        }
        Header header_ = t.getHeader_();
        String title2 = header_ != null ? header_.getTitle() : null;
        if (title2 == null) {
            title2 = "";
        }
        Footer footer = t.getFooter();
        String text2 = footer != null ? footer.getText() : null;
        if (text2 == null) {
            text2 = "";
        }
        String background_color = t.getBackground_color();
        Cta cta3 = t.getCta();
        String link = cta3 != null ? cta3.getLink() : null;
        String str2 = link == null ? "" : link;
        Cta cta4 = t.getCta();
        boolean is_floating = (cta4 == null || (meta_info3 = cta4.getMeta_info()) == null) ? false : meta_info3.getIs_floating();
        Cta cta5 = t.getCta();
        String str3 = (cta5 == null || (meta_info2 = cta5.getMeta_info()) == null || (cta_text_color = meta_info2.getCta_text_color()) == null) ? "" : cta_text_color;
        Cta cta6 = t.getCta();
        return new TicketInfo(arrayList, cta_bg_color2, text, title2, text2, background_color, new CTA(str2, "", "deeplink", null, new CtaMetaInfo(Boolean.valueOf(is_floating), false, (cta6 == null || (meta_info = cta6.getMeta_info()) == null || (cta_bg_color = meta_info.getCta_bg_color()) == null) ? "" : cta_bg_color, (String) null, str3, (String) null, (String) null, (String) null, (Long) null, (String) null, (PaddingInfo) null, (Float) null, (List) null, (List) null, (LabelFont) null, (CornerRadius) null, (Dimension) null, (List) null, (CtaPresentation) null, 524266, (DefaultConstructorMarker) null), null, null, null, null, null, null, null, 4072, null));
    }
}
