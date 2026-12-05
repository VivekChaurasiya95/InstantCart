package in.swiggy.android.tejas.feature.listing;

import com.swiggy.gandalf.widgets.v2.AggregatedBLResponse;
import com.swiggy.gandalf.widgets.v2.BaseResponseWrapper;
import com.swiggy.gandalf.widgets.v2.BlackZone;
import com.swiggy.gandalf.widgets.v2.Card;
import com.swiggy.gandalf.widgets.v2.CardInfo;
import com.swiggy.gandalf.widgets.v2.CardList;
import com.swiggy.gandalf.widgets.v2.Communication;
import com.swiggy.gandalf.widgets.v2.GroupedCard;
import com.swiggy.gandalf.widgets.v2.PageOffset;
import com.swiggy.gandalf.widgets.v2.Response;
import com.swiggy.gandalf.widgets.v2.SuccessResponse;
import com.swiggy.gandalf.widgets.v2.SwiggyNotPresent;
import in.swiggy.android.tejas.commons.feature.listing.ListingCardEntity;
import in.swiggy.android.tejas.commons.feature.listing.metadata.model.RequestContextMetadata;
import j$.time.Instant;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.collections.b0;
import kotlin.collections.f0;
import kotlin.collections.z;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class o implements in.swiggy.android.tejas.commons.transformers.c {

    @NotNull
    public static final n Companion = new n(0);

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
    private final v parallelTransformerHelper;

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c requestMetadataTransformer;

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c resultEntityFactory;

    public o(in.swiggy.android.tejas.commons.transformers.c cVar, k kVar, in.swiggy.android.tejas.feature.listing.pagination.transformer.a aVar, in.swiggy.android.tejas.feature.listing.metadata.transformers.a aVar2, in.swiggy.android.tejas.feature.home.transformers.discovery.configs.b bVar, in.swiggy.android.tejas.feature.listing.clusterwidget.transformer.h hVar, v vVar) {
        cVar.getClass();
        this.resultEntityFactory = cVar;
        this.groupedResultTransformer = kVar;
        this.pageOffsetTransformer = aVar;
        this.requestMetadataTransformer = aVar2;
        this.homeListingConfigFactory = bVar;
        this.cardListTransformer = hVar;
        this.parallelTransformerHelper = vVar;
    }

    public static List a(o oVar, Response response, CardInfo cardInfo) {
        cardInfo.getClass();
        if (cardInfo.getCard() != null) {
            in.swiggy.android.tejas.commons.transformers.c cVar = oVar.resultEntityFactory;
            Card card = cardInfo.getCard();
            card.getClass();
            List list = (List) cVar.transform(card);
            return list != null ? oVar.b(response, list) : EmptyList.f87280a;
        }
        if (cardInfo.getGrouped_card() != null) {
            String request_id = response.getRequest_id();
            GroupedCard grouped_card = cardInfo.getGrouped_card();
            grouped_card.getClass();
            List list2 = (List) oVar.groupedResultTransformer.transform(new c(request_id, response.getSource(), grouped_card));
            return list2 != null ? oVar.b(response, list2) : EmptyList.f87280a;
        }
        if (cardInfo.getCard_list() == null) {
            return EmptyList.f87280a;
        }
        String request_id2 = response.getRequest_id();
        CardList card_list = cardInfo.getCard_list();
        card_list.getClass();
        in.swiggy.android.tejas.feature.listing.clusterwidget.entity.b bVar = (in.swiggy.android.tejas.feature.listing.clusterwidget.entity.b) oVar.cardListTransformer.transform(new in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.e(request_id2, response.getSource(), card_list));
        return bVar != null ? oVar.b(response, z.c(bVar)) : EmptyList.f87280a;
    }

    public final ArrayList b(Response response, List list) {
        response.getClass();
        list.getClass();
        RequestContextMetadata requestContextMetadata = (RequestContextMetadata) this.requestMetadataTransformer.transform(response);
        ArrayList arrayList = new ArrayList();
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
        return arrayList;
    }

    @Override // in.swiggy.android.tejas.commons.transformers.c
    public final Object transform(Object obj) {
        Communication communication;
        BlackZone black_zone;
        String message;
        List arrayList;
        PageOffset pageOffset;
        ListingCardEntity listingCardEntity;
        List<CardInfo> cards;
        BaseResponseWrapper skeleton_response;
        SuccessResponse success;
        List<CardInfo> cards2;
        CardInfo cardInfo;
        Card card;
        List list;
        Map<String, SuccessResponse.PageConfigs> configs;
        Communication communication2;
        SwiggyNotPresent swiggy_not_present;
        BaseResponseWrapper preferred_tab_response;
        Response response = (Response) obj;
        response.getClass();
        SuccessResponse success2 = response.getSuccess();
        if (success2 == null) {
            AggregatedBLResponse aggregated_bl_response = response.getAggregated_bl_response();
            success2 = (aggregated_bl_response == null || (preferred_tab_response = aggregated_bl_response.getPreferred_tab_response()) == null) ? null : preferred_tab_response.getSuccess();
        }
        ArrayList arrayList2 = new ArrayList();
        boolean z = ((success2 == null || (communication2 = success2.getCommunication()) == null || (swiggy_not_present = communication2.getSwiggy_not_present()) == null || !swiggy_not_present.getSwiggy_not_present()) && (success2 == null || (communication = success2.getCommunication()) == null || (black_zone = communication.getBlack_zone()) == null || (message = black_zone.getMessage()) == null || message.length() <= 0)) ? false : true;
        if (success2 == null || (configs = success2.getConfigs()) == null) {
            arrayList = EmptyList.f87280a;
        } else {
            arrayList = new ArrayList();
            Iterator<Map.Entry<String, SuccessResponse.PageConfigs>> it = configs.entrySet().iterator();
            while (it.hasNext()) {
                f0.u(this.homeListingConfigFactory.a(it.next(), response.getRequest_id()), arrayList);
            }
        }
        List list2 = arrayList;
        in.swiggy.android.tejas.commons.transformers.c cVar = this.pageOffsetTransformer;
        if (success2 == null || (pageOffset = success2.getPage_offset()) == null) {
            pageOffset = new PageOffset(null, null, null, null, 15, null);
        }
        in.swiggy.android.tejas.feature.listing.pagination.model.a aVar = (in.swiggy.android.tejas.feature.listing.pagination.model.a) cVar.transform(pageOffset);
        in.swiggy.android.tejas.feature.home.model.m mVar = new in.swiggy.android.tejas.feature.home.model.m(aVar != null, aVar != null ? aVar.getNextOffset() : null, success2 != null ? success2.getNext_fetch() : 0, aVar, (String) null, 48);
        AggregatedBLResponse aggregated_bl_response2 = response.getAggregated_bl_response();
        if (aggregated_bl_response2 == null || (skeleton_response = aggregated_bl_response2.getSkeleton_response()) == null || (success = skeleton_response.getSuccess()) == null || (cards2 = success.getCards()) == null || (cardInfo = (CardInfo) CollectionsKt.firstOrNull(cards2)) == null || (card = cardInfo.getCard()) == null || (list = (List) this.resultEntityFactory.transform(card)) == null || (listingCardEntity = (ListingCardEntity) CollectionsKt.W(0, list)) == null) {
            listingCardEntity = null;
        } else {
            RequestContextMetadata requestContextMetadata = (RequestContextMetadata) this.requestMetadataTransformer.transform(response);
            if (requestContextMetadata != null) {
                listingCardEntity.setContextMetadata(requestContextMetadata);
            }
        }
        List listA = (success2 == null || (cards = success2.getCards()) == null) ? null : p.a(cards, new in.swiggy.android.orderdetails.viewmodel.account.c(21, this, response), this.parallelTransformerHelper.b());
        if (listA != null) {
            arrayList2.addAll(b0.r(listA));
        }
        Integer numValueOf = Integer.valueOf(success2 != null ? success2.getCache_expiry_time() : 0);
        String request_id = response.getRequest_id();
        Instant api_time = response.getApi_time();
        Long lValueOf = Long.valueOf(api_time != null ? api_time.getEpochSecond() : 0L);
        boolean first_offset_request = success2 != null ? success2.getFirst_offset_request() : false;
        String encoded_irctc_info = success2 != null ? success2.getEncoded_irctc_info() : null;
        Boolean boolValueOf = success2 != null ? Boolean.valueOf(success2.getIs_onboarded()) : null;
        in.swiggy.android.tejas.feature.blpathways.model.a aVar2 = listingCardEntity instanceof in.swiggy.android.tejas.feature.blpathways.model.a ? (in.swiggy.android.tejas.feature.blpathways.model.a) listingCardEntity : null;
        AggregatedBLResponse aggregated_bl_response3 = response.getAggregated_bl_response();
        return new l(arrayList2, mVar, list2, numValueOf, request_id, lValueOf, first_offset_request, z, encoded_irctc_info, boolValueOf, aVar2, aggregated_bl_response3 != null ? aggregated_bl_response3.getSelected_tab() : null);
    }
}
