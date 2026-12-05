package in.swiggy.android.tejas.im.pdp.transformer;

import com.swiggy.im.v1.OfferPanel;
import com.swiggy.im.v1.OffersCard;
import in.swiggy.android.instamart_base.product.transformers.ImItemTransformer;
import in.swiggy.android.tejas.commons.transformers.c;
import in.swiggy.android.tejas.im.pdp.data.ImOffersEntity;
import in.swiggy.android.tejas.im.pdp.data.b;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.b0;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\t\b\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0006\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lin/swiggy/android/tejas/im/pdp/transformer/ImOfferTransformer;", "Lin/swiggy/android/tejas/commons/transformers/c;", "Lcom/swiggy/im/v1/OffersCard;", "Lin/swiggy/android/tejas/im/pdp/data/ImOffersEntity;", "<init>", "()V", "t", "transform", "(Lcom/swiggy/im/v1/OffersCard;)Lin/swiggy/android/tejas/im/pdp/data/ImOffersEntity;", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class ImOfferTransformer implements c {
    /* JADX WARN: Multi-variable type inference failed */
    @Override // in.swiggy.android.tejas.commons.transformers.c
    public ImOffersEntity transform(@NotNull OffersCard t) {
        t.getClass();
        String str = null;
        Object[] objArr = 0;
        if (t.equals(new OffersCard(null, null, 3, null))) {
            return null;
        }
        List<OfferPanel> offer_panels = t.getOffer_panels();
        ArrayList arrayList = new ArrayList(b0.q(offer_panels, 10));
        Iterator<T> it = offer_panels.iterator();
        while (it.hasNext()) {
            arrayList.add(ImItemTransformer.INSTANCE.transformOfferPanel((OfferPanel) it.next()));
        }
        return new ImOffersEntity(str, new b(arrayList), 1, objArr == true ? 1 : 0);
    }
}
