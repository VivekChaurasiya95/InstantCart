package in.swiggy.android.tejas.feature.listing;

import com.squareup.wire.AnyMessage;
import com.swiggy.gandalf.widgets.v2.Card;
import com.swiggy.gandalf.widgets.v2.Relevance;
import in.swiggy.android.tejas.commons.feature.listing.ListingCardEntity;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.EmptyList;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class h implements in.swiggy.android.tejas.commons.transformers.c {

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c listingEntityFactory;

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c relevanceTransformer;

    public h(in.swiggy.android.tejas.commons.transformers.c cVar, in.swiggy.android.tejas.commons.transformers.c cVar2) {
        cVar.getClass();
        cVar2.getClass();
        this.relevanceTransformer = cVar;
        this.listingEntityFactory = cVar2;
    }

    @Override // in.swiggy.android.tejas.commons.transformers.c
    public final Object transform(Object obj) throws Exception {
        Iterable iterable;
        Card card = (Card) obj;
        card.getClass();
        AnyMessage card2 = card.getCard();
        if (card2 == null) {
            iterable = EmptyList.f87280a;
        } else {
            try {
                iterable = (List) this.listingEntityFactory.transform(card2);
            } catch (Exception e2) {
                if (in.swiggy.android.tejas.network.utils.i.imCardRecoveryEnabled) {
                    in.swiggy.android.tejas.network.utils.j.INSTANCE.getClass();
                    if (in.swiggy.android.tejas.network.utils.j.a(e2)) {
                        in.swiggy.android.tejas.network.utils.j.b(card2.getTypeUrl(), e2);
                        iterable = EmptyList.f87280a;
                    }
                }
                throw e2;
            }
        }
        in.swiggy.android.tejas.commons.transformers.c cVar = this.relevanceTransformer;
        Relevance relevance = card.getRelevance();
        if (relevance == null) {
            relevance = new Relevance(null, null, null, 7, null);
        }
        in.swiggy.android.tejas.commons.feature.listing.relevance.model.Relevance relevance2 = (in.swiggy.android.tejas.commons.feature.listing.relevance.model.Relevance) cVar.transform(relevance);
        if (iterable != null) {
            Iterator it = iterable.iterator();
            while (it.hasNext()) {
                ((ListingCardEntity) it.next()).setRelevance(relevance2);
            }
        }
        return iterable;
    }
}
