package in.swiggy.android.tejas.feature.events.ticketPurchase.transformers;

import com.swiggy.gandalf.widgets.v2.ImageStyle;
import com.swiggy.gandalf.widgets.v2.OfferDetails;
import com.swiggy.gandalf.widgets.v2.TextInfo;
import in.swiggy.android.tejas.commons.model.TextInfoV2;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class c implements in.swiggy.android.tejas.commons.transformers.c {

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c textInfoTransformer;

    public c(in.swiggy.android.tejas.commons.transformers.c cVar) {
        cVar.getClass();
        this.textInfoTransformer = cVar;
    }

    @Override // in.swiggy.android.tejas.commons.transformers.c
    public final Object transform(Object obj) {
        OfferDetails offerDetails = (OfferDetails) obj;
        offerDetails.getClass();
        if (offerDetails.equals(new OfferDetails(null, null, null, null, null, 31, null))) {
            return null;
        }
        in.swiggy.android.tejas.commons.transformers.c cVar = this.textInfoTransformer;
        TextInfo title = offerDetails.getTitle();
        if (title == null) {
            title = new TextInfo(null, null, null, false, null, null, null, 127, null);
        }
        TextInfoV2 textInfoV2 = (TextInfoV2) cVar.transform(title);
        String image_id = offerDetails.getImage_id();
        ImageStyle image_style = offerDetails.getImage_style();
        int width = image_style != null ? image_style.getWidth() : 0;
        ImageStyle image_style2 = offerDetails.getImage_style();
        in.swiggy.android.tejas.feature.events.ticketPurchase.model.a aVar = new in.swiggy.android.tejas.feature.events.ticketPurchase.model.a(width, image_style2 != null ? image_style2.getHeight() : 0);
        in.swiggy.android.tejas.commons.transformers.c cVar2 = this.textInfoTransformer;
        TextInfo subtitle = offerDetails.getSubtitle();
        if (subtitle == null) {
            subtitle = new TextInfo(null, null, null, false, null, null, null, 127, null);
        }
        return new in.swiggy.android.tejas.feature.events.ticketPurchase.model.e(textInfoV2, image_id, aVar, (TextInfoV2) cVar2.transform(subtitle));
    }
}
