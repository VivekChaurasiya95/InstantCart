package in.swiggy.android.tejas.feature.listing;

import com.squareup.wire.AnyMessage;
import com.swiggy.gandalf.widgets.v2.Card;
import com.swiggy.gandalf.widgets.v2.CardInfo;
import com.swiggy.gandalf.widgets.v2.CardList;
import com.swiggy.gandalf.widgets.v2.GroupedCardInfo;
import com.swiggy.gandalf.widgets.v2.Navigation;
import in.swiggy.android.tejas.commons.feature.listing.ListingCardEntity;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.collections.b0;
import kotlin.collections.z;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$ObjectRef;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class k implements in.swiggy.android.tejas.commons.transformers.c {

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c cardListTransformer;

    @NotNull
    private final v parallelTransformerHelper;

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c resultEntityFactory;

    public k(in.swiggy.android.tejas.commons.transformers.c cVar, in.swiggy.android.tejas.feature.listing.clusterwidget.transformer.h hVar, v vVar) {
        cVar.getClass();
        this.resultEntityFactory = cVar;
        this.cardListTransformer = hVar;
        this.parallelTransformerHelper = vVar;
    }

    public static List a(Ref$ObjectRef ref$ObjectRef, k kVar, c cVar, CardInfo cardInfo) {
        List list;
        ListingCardEntity listingCardEntity;
        cardInfo.getClass();
        if (cardInfo.getCard() != null) {
            Card card = cardInfo.getCard();
            if (card != null && (list = (List) kVar.resultEntityFactory.transform(card)) != null && (listingCardEntity = (ListingCardEntity) CollectionsKt.firstOrNull(list)) != null) {
                if (!(listingCardEntity instanceof in.swiggy.android.tejas.feature.listing.navigation.model.d)) {
                    return list;
                }
                ref$ObjectRef.f87429a = listingCardEntity;
            }
            return EmptyList.f87280a;
        }
        if (cardInfo.getGrouped_card() != null) {
            in.swiggy.android.tejas.feature.listing.navigation.model.d dVar = (in.swiggy.android.tejas.feature.listing.navigation.model.d) ref$ObjectRef.f87429a;
            if (dVar == null) {
                return EmptyList.f87280a;
            }
            ArrayList arrayListTransform = kVar.transform(new c(cVar.b(), cVar.c(), cVar.a()));
            ref$ObjectRef.f87429a = null;
            return z.c(new in.swiggy.android.tejas.feature.listing.navigation.model.f(new in.swiggy.android.tejas.feature.listing.navigation.model.e(dVar, arrayListTransform)));
        }
        if (cardInfo.getCard_list() == null) {
            return EmptyList.f87280a;
        }
        CardList card_list = cardInfo.getCard_list();
        if (card_list != null) {
            in.swiggy.android.tejas.feature.listing.clusterwidget.entity.b bVar = (in.swiggy.android.tejas.feature.listing.clusterwidget.entity.b) kVar.cardListTransformer.transform(new in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.e(cVar.b(), cVar.c(), card_list));
            if (bVar != null) {
                return z.c(bVar);
            }
        }
        return EmptyList.f87280a;
    }

    @Override // in.swiggy.android.tejas.commons.transformers.c
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public final ArrayList transform(c cVar) {
        boolean z;
        AnyMessage card;
        cVar.getClass();
        ArrayList arrayList = new ArrayList();
        Ref$ObjectRef ref$ObjectRef = new Ref$ObjectRef();
        Map<String, GroupedCardInfo> card_group_map = cVar.a().getCard_group_map();
        ArrayList arrayList2 = new ArrayList(card_group_map.size());
        Iterator<Map.Entry<String, GroupedCardInfo>> it = card_group_map.entrySet().iterator();
        while (it.hasNext()) {
            arrayList2.add(it.next().getValue().getCards());
        }
        ArrayList arrayListR = b0.r(arrayList2);
        if (!arrayListR.isEmpty()) {
            Iterator it2 = arrayListR.iterator();
            while (true) {
                if (!it2.hasNext()) {
                    z = false;
                    break;
                }
                Card card2 = ((CardInfo) it2.next()).getCard();
                if (Intrinsics.e((card2 == null || (card = card2.getCard()) == null) ? null : card.getTypeUrl(), Navigation.ADAPTER.getTypeUrl())) {
                    z = true;
                    break;
                }
            }
        } else {
            z = false;
            break;
        }
        arrayList.addAll(b0.r(p.a(arrayListR, new in.swiggy.android.dls.compose.filterchip.dropdown.a(23, ref$ObjectRef, this, cVar), this.parallelTransformerHelper.b() && !z)));
        return arrayList;
    }
}
