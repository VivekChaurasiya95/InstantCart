package in.swiggy.android.tejas.feature.events.ticketPurchase.transformers;

import com.swiggy.gandalf.widgets.v2.OfferTermsAndConditions;
import com.swiggy.gandalf.widgets.v2.TextInfo;
import in.swiggy.android.tejas.commons.model.TextInfoV2;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class e implements in.swiggy.android.tejas.commons.transformers.c {

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c textInfoTransformer;

    public e(in.swiggy.android.tejas.commons.transformers.c cVar) {
        cVar.getClass();
        this.textInfoTransformer = cVar;
    }

    @Override // in.swiggy.android.tejas.commons.transformers.c
    public final Object transform(Object obj) {
        OfferTermsAndConditions offerTermsAndConditions = (OfferTermsAndConditions) obj;
        offerTermsAndConditions.getClass();
        in.swiggy.android.tejas.commons.transformers.c cVar = this.textInfoTransformer;
        TextInfo title = offerTermsAndConditions.getTitle();
        if (title == null) {
            title = new TextInfo(null, null, null, false, null, null, null, 127, null);
        }
        TextInfoV2 textInfoV2 = (TextInfoV2) cVar.transform(title);
        List<TextInfo> texts = offerTermsAndConditions.getTexts();
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = texts.iterator();
        while (it.hasNext()) {
            TextInfoV2 textInfoV3 = (TextInfoV2) this.textInfoTransformer.transform((TextInfo) it.next());
            if (textInfoV3 != null) {
                arrayList.add(textInfoV3);
            }
        }
        return new in.swiggy.android.tejas.feature.events.ticketPurchase.model.g(textInfoV2, arrayList, offerTermsAndConditions.getDescription(), offerTermsAndConditions.getImg_url());
    }
}
