package in.swiggy.android.tejas.feature.discovery.pageskeleton.transformer;

import com.swiggy.gandalf.widgets.v2.Card;
import com.swiggy.gandalf.widgets.v2.CardInfo;
import com.swiggy.gandalf.widgets.v2.GroupedCard;
import com.swiggy.gandalf.widgets.v2.GroupedCardInfo;
import in.swiggy.android.tejas.commons.feature.listing.ListingCardEntity;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class j implements in.swiggy.android.tejas.commons.transformers.c {

    @NotNull
    private final k resultEntityTransformer;

    public j(k kVar) {
        this.resultEntityTransformer = kVar;
    }

    @Override // in.swiggy.android.tejas.commons.transformers.c
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final ArrayList transform(GroupedCard groupedCard) {
        List listTransform;
        ListingCardEntity listingCardEntity;
        in.swiggy.android.tejas.feature.listing.navigation.model.d dVar;
        GroupedCard grouped_card;
        groupedCard.getClass();
        ArrayList arrayList = new ArrayList();
        Iterator<Map.Entry<String, GroupedCardInfo>> it = groupedCard.getCard_group_map().entrySet().iterator();
        ListingCardEntity listingCardEntity2 = null;
        while (it.hasNext()) {
            for (CardInfo cardInfo : it.next().getValue().getCards()) {
                if (cardInfo.getCard() != null) {
                    Card card = cardInfo.getCard();
                    if (card != null && (listTransform = this.resultEntityTransformer.transform(card)) != null && (listingCardEntity = (ListingCardEntity) CollectionsKt.firstOrNull(listTransform)) != null) {
                        if (listingCardEntity instanceof in.swiggy.android.tejas.feature.listing.navigation.model.d) {
                            listingCardEntity2 = listingCardEntity;
                        } else {
                            arrayList.addAll(listTransform);
                        }
                    }
                } else if (cardInfo.getGrouped_card() != null && (dVar = (in.swiggy.android.tejas.feature.listing.navigation.model.d) listingCardEntity2) != null && (grouped_card = cardInfo.getGrouped_card()) != null) {
                    arrayList.add(new in.swiggy.android.tejas.feature.listing.navigation.model.f(new in.swiggy.android.tejas.feature.listing.navigation.model.e(dVar, transform(grouped_card))));
                    listingCardEntity2 = null;
                }
            }
        }
        return arrayList;
    }
}
