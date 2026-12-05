package in.swiggy.android.tejas.feature.listing;

import com.swiggy.gandalf.widgets.v2.BlackZone;
import com.swiggy.gandalf.widgets.v2.Card;
import com.swiggy.gandalf.widgets.v2.CardInfo;
import com.swiggy.gandalf.widgets.v2.CardList;
import com.swiggy.gandalf.widgets.v2.Communication;
import com.swiggy.gandalf.widgets.v2.GroupedCard;
import com.swiggy.gandalf.widgets.v2.PageOffset;
import com.swiggy.gandalf.widgets.v2.SuccessResponse;
import com.swiggy.gandalf.widgets.v2.SwiggyNotPresent;
import com.swiggy.instamartgateway.discovery.v1.EvaluatePageResponse;
import in.swiggy.android.tejas.commons.feature.listing.ListingCardEntity;
import in.swiggy.android.tejas.commons.feature.listing.metadata.model.RequestContextMetadata;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.collections.f0;
import kotlin.collections.z;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class e implements in.swiggy.android.tejas.commons.transformers.c {

    @NotNull
    public static final d Companion = new d(0);

    @NotNull
    public static final String KEY_GROUPED_CARD = "GROUPED_CARD_KEY";

    @NotNull
    private static final String REQUEST_SOURCE = "";

    @NotNull
    public static final String TAG = "ListingTransformer";

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c cardListTransformer;

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c groupedResultTransformer;

    @NotNull
    private final in.swiggy.android.tejas.feature.home.transformers.discovery.configs.b homeListingConfigFactory;

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c pageOffsetTransformer;

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c resultEntityFactory;

    public e(in.swiggy.android.tejas.commons.transformers.c cVar, k kVar, in.swiggy.android.tejas.feature.listing.pagination.transformer.a aVar, in.swiggy.android.tejas.feature.home.transformers.discovery.configs.b bVar, in.swiggy.android.tejas.feature.listing.clusterwidget.transformer.h hVar) {
        cVar.getClass();
        this.resultEntityFactory = cVar;
        this.groupedResultTransformer = kVar;
        this.pageOffsetTransformer = aVar;
        this.homeListingConfigFactory = bVar;
        this.cardListTransformer = hVar;
    }

    public final void a(EvaluatePageResponse evaluatePageResponse, List list, ArrayList arrayList, String str) {
        Map<String, String> metaData;
        evaluatePageResponse.getClass();
        list.getClass();
        RequestContextMetadata requestContextMetadata = !StringsKt.T(evaluatePageResponse.getRequest_id()) ? new RequestContextMetadata(evaluatePageResponse.getRequest_id(), "", null, null, 12, null) : null;
        if (str != null && requestContextMetadata != null && (metaData = requestContextMetadata.getMetaData()) != null) {
            metaData.put("GROUPED_CARD_KEY", str);
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            ListingCardEntity listingCardEntity = (ListingCardEntity) it.next();
            if (requestContextMetadata != null) {
                listingCardEntity.setContextMetadata(requestContextMetadata);
            }
            if (!(listingCardEntity instanceof in.swiggy.android.tejas.feature.listing.clusterwidget.entity.a)) {
                arrayList.add(listingCardEntity);
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:82:0x0176  */
    @Override // in.swiggy.android.tejas.commons.transformers.c
    public final Object transform(Object obj) {
        Object objFirstOrNull;
        PageOffset pageOffset;
        boolean z;
        List listK0;
        Map<String, SuccessResponse.PageConfigs> configs;
        Communication communication;
        BlackZone black_zone;
        Communication communication2;
        SwiggyNotPresent swiggy_not_present;
        List<CardInfo> cards;
        EvaluatePageResponse evaluatePageResponse = (EvaluatePageResponse) obj;
        evaluatePageResponse.getClass();
        ArrayList arrayList = new ArrayList();
        SuccessResponse success = evaluatePageResponse.getSuccess();
        if (success == null || (cards = success.getCards()) == null) {
            objFirstOrNull = null;
        } else {
            objFirstOrNull = null;
            for (CardInfo cardInfo : cards) {
                if (cardInfo.getCard() != null) {
                    in.swiggy.android.tejas.commons.transformers.c cVar = this.resultEntityFactory;
                    Card card = cardInfo.getCard();
                    card.getClass();
                    List list = (List) cVar.transform(card);
                    if (list != null) {
                        List list2 = list;
                        ArrayList arrayList2 = new ArrayList();
                        for (Object obj2 : list2) {
                            if (obj2 instanceof in.swiggy.android.tejas.feature.home.model.pageconfig.matchhour.b) {
                                arrayList2.add(obj2);
                            }
                        }
                        if (objFirstOrNull == null) {
                            objFirstOrNull = CollectionsKt.firstOrNull(arrayList2);
                        }
                        a(evaluatePageResponse, CollectionsKt.i0(list2, arrayList2), arrayList, null);
                    }
                } else if (cardInfo.getGrouped_card() != null) {
                    String request_id = evaluatePageResponse.getRequest_id();
                    GroupedCard grouped_card = cardInfo.getGrouped_card();
                    grouped_card.getClass();
                    c cVar2 = new c(request_id, "", grouped_card);
                    GroupedCard grouped_card2 = cardInfo.getGrouped_card();
                    grouped_card2.getClass();
                    String str = (String) CollectionsKt.V(grouped_card2.getCard_group_map().keySet());
                    List list3 = (List) this.groupedResultTransformer.transform(cVar2);
                    if (list3 != null) {
                        a(evaluatePageResponse, list3, arrayList, str);
                    }
                } else if (cardInfo.getCard_list() != null) {
                    String request_id2 = evaluatePageResponse.getRequest_id();
                    CardList card_list = cardInfo.getCard_list();
                    card_list.getClass();
                    in.swiggy.android.tejas.feature.listing.clusterwidget.entity.b bVar = (in.swiggy.android.tejas.feature.listing.clusterwidget.entity.b) this.cardListTransformer.transform(new in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.e(request_id2, "", card_list));
                    if (bVar != null) {
                        a(evaluatePageResponse, z.c(bVar), arrayList, null);
                    }
                }
            }
        }
        in.swiggy.android.tejas.commons.transformers.c cVar3 = this.pageOffsetTransformer;
        SuccessResponse success2 = evaluatePageResponse.getSuccess();
        if (success2 == null || (pageOffset = success2.getPage_offset()) == null) {
            pageOffset = new PageOffset(null, null, null, null, 15, null);
        }
        in.swiggy.android.tejas.feature.listing.pagination.model.a aVar = (in.swiggy.android.tejas.feature.listing.pagination.model.a) cVar3.transform(pageOffset);
        boolean z2 = aVar != null;
        String nextOffset = aVar != null ? aVar.getNextOffset() : null;
        SuccessResponse success3 = evaluatePageResponse.getSuccess();
        int next_fetch = success3 != null ? success3.getNext_fetch() : 0;
        String nextEndPoint = aVar != null ? aVar.getNextEndPoint() : null;
        SuccessResponse success4 = evaluatePageResponse.getSuccess();
        in.swiggy.android.tejas.feature.home.model.m mVar = new in.swiggy.android.tejas.feature.home.model.m(z2, nextOffset, next_fetch, aVar, nextEndPoint, Long.valueOf(success4 != null ? success4.getSearch_results_offset() : 0L));
        SuccessResponse success5 = evaluatePageResponse.getSuccess();
        if ((success5 == null || (communication2 = success5.getCommunication()) == null || (swiggy_not_present = communication2.getSwiggy_not_present()) == null) ? false : swiggy_not_present.getSwiggy_not_present()) {
            z = true;
        } else {
            SuccessResponse success6 = evaluatePageResponse.getSuccess();
            String message = (success6 == null || (communication = success6.getCommunication()) == null || (black_zone = communication.getBlack_zone()) == null) ? null : black_zone.getMessage();
            if (message == null) {
                message = "";
            }
            if (message.length() > 0) {
                z = true;
            } else {
                z = false;
            }
        }
        in.swiggy.android.tejas.feature.home.model.pageconfig.matchhour.b bVar2 = (in.swiggy.android.tejas.feature.home.model.pageconfig.matchhour.b) objFirstOrNull;
        SuccessResponse success7 = evaluatePageResponse.getSuccess();
        if (success7 == null || (configs = success7.getConfigs()) == null) {
            listK0 = EmptyList.f87280a;
        } else {
            listK0 = new ArrayList();
            Iterator<Map.Entry<String, SuccessResponse.PageConfigs>> it = configs.entrySet().iterator();
            while (it.hasNext()) {
                f0.u(this.homeListingConfigFactory.a(it.next(), evaluatePageResponse.getRequest_id()), listK0);
            }
        }
        if (bVar2 != null) {
            listK0 = CollectionsKt.k0(bVar2.a(), listK0);
        }
        SuccessResponse success8 = evaluatePageResponse.getSuccess();
        Integer numValueOf = Integer.valueOf(success8 != null ? success8.getCache_expiry_time() : 0);
        String request_id3 = evaluatePageResponse.getRequest_id();
        SuccessResponse success9 = evaluatePageResponse.getSuccess();
        boolean first_offset_request = success9 != null ? success9.getFirst_offset_request() : false;
        SuccessResponse success10 = evaluatePageResponse.getSuccess();
        String encoded_irctc_info = success10 != null ? success10.getEncoded_irctc_info() : null;
        return new l(arrayList, mVar, listK0, numValueOf, request_id3, null, first_offset_request, z, encoded_irctc_info == null ? "" : encoded_irctc_info, 3584);
    }
}
