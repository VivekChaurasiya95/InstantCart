package in.swiggy.android.tejas.feature.discovery.pageskeleton.transformer;

import com.swiggy.gandalf.widgets.v2.AggregatedBLResponse;
import com.swiggy.gandalf.widgets.v2.AggregatedResponse;
import com.swiggy.gandalf.widgets.v2.BaseResponseWrapper;
import com.swiggy.gandalf.widgets.v2.Card;
import com.swiggy.gandalf.widgets.v2.CardInfo;
import com.swiggy.gandalf.widgets.v2.FailureResponse;
import com.swiggy.gandalf.widgets.v2.GroupedCard;
import com.swiggy.gandalf.widgets.v2.MetaResponse;
import com.swiggy.gandalf.widgets.v2.Response;
import com.swiggy.gandalf.widgets.v2.SkeletonAPISuccessResponse;
import com.swiggy.gandalf.widgets.v2.SuccessResponse;
import in.swiggy.android.tejas.commons.error.q;
import in.swiggy.android.tejas.commons.feature.discovery.pageskeleton.model.GroupedContextualTrigger;
import in.swiggy.android.tejas.commons.feature.home.model.ContextualTrigger;
import in.swiggy.android.tejas.commons.feature.listing.ListingCardEntity;
import in.swiggy.android.tejas.commons.feature.listing.metadata.model.RequestContextMetadata;
import in.swiggy.android.tejas.feature.discovery.pageskeleton.model.DineoutNativeScreenXP;
import in.swiggy.android.tejas.feature.discovery.pageskeleton.model.DineoutScenesXP;
import in.swiggy.android.tejas.feature.discovery.pageskeleton.model.UxVersion;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.o0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.flow.f0;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class a extends in.swiggy.android.tejas.coroutineUtils.d {

    @NotNull
    private final d dineoutNativeXPTransformer;

    @NotNull
    private final e dineoutScenesXPTransformer;

    @NotNull
    private final j groupedResultTransformer;

    @NotNull
    private final g instamartNativeXPTransformer;

    @NotNull
    private final k resultEntityFactory;

    public a(k kVar, j jVar, d dVar, g gVar, e eVar) {
        this.resultEntityFactory = kVar;
        this.groupedResultTransformer = jVar;
        this.dineoutNativeXPTransformer = dVar;
        this.instamartNativeXPTransformer = gVar;
        this.dineoutScenesXPTransformer = eVar;
    }

    public static final in.swiggy.android.tejas.feature.discovery.pageskeleton.model.a c(a aVar, AggregatedResponse aggregatedResponse) {
        in.swiggy.android.tejas.f fVar;
        in.swiggy.android.tejas.feature.discovery.pageskeleton.model.j jVar;
        in.swiggy.android.tejas.f gVar;
        in.swiggy.android.tejas.f gVar2;
        List listTransform;
        GroupedCard grouped_card;
        aVar.getClass();
        MetaResponse meta_fields = aggregatedResponse.getMeta_fields();
        in.swiggy.android.tejas.feature.discovery.pageskeleton.aggregated.a aVar2 = meta_fields != null ? new in.swiggy.android.tejas.feature.discovery.pageskeleton.aggregated.a(meta_fields.getTid(), meta_fields.getSid(), meta_fields.getDevice_id(), Boolean.valueOf(meta_fields.getBcp_mode()), meta_fields.getRequest_id(), meta_fields.getEncoded_location_ctx(), meta_fields.getEncoded_loyalty_ctx(), meta_fields.getFirst_psegment_id()) : null;
        BaseResponseWrapper skeleton_response = aggregatedResponse.getSkeleton_response();
        if (skeleton_response != null) {
            SkeletonAPISuccessResponse skeleton = skeleton_response.getSkeleton();
            if (skeleton != null) {
                String requestId = aVar2 != null ? aVar2.getRequestId() : null;
                ArrayList arrayList = new ArrayList();
                UxVersion uxVersion = UxVersion.UX_VERSION_INVALID;
                for (CardInfo cardInfo : skeleton.getCards()) {
                    if (cardInfo.getCard() != null) {
                        Card card = cardInfo.getCard();
                        if (card != null && (listTransform = aVar.resultEntityFactory.transform(card)) != null) {
                            d(requestId, arrayList, listTransform);
                        }
                    } else if (cardInfo.getGrouped_card() != null && (grouped_card = cardInfo.getGrouped_card()) != null) {
                        d(requestId, arrayList, aVar.groupedResultTransformer.transform(grouped_card));
                    }
                }
                SkeletonAPISuccessResponse.UXVersion version = skeleton.getVersion();
                UxVersion uxVersion2 = (!Intrinsics.e(version, SkeletonAPISuccessResponse.UXVersion.UX_VERSION_UX3.INSTANCE) && Intrinsics.e(version, SkeletonAPISuccessResponse.UXVersion.UX_VERSION_UX4.INSTANCE)) ? UxVersion.UX_VERSION_UX4 : UxVersion.UX_VERSION_UX3;
                UxVersion uxVersion3 = uxVersion2;
                boolean enable_food_prefetch = skeleton.getEnable_food_prefetch();
                String str = requestId == null ? "" : requestId;
                Map<String, Boolean> dineout_rn_stack = skeleton.getDineout_rn_stack();
                LinkedHashMap linkedHashMap = new LinkedHashMap(o0.a(dineout_rn_stack.size()));
                Iterator<T> it = dineout_rn_stack.entrySet().iterator();
                while (it.hasNext()) {
                    Map.Entry entry = (Map.Entry) it.next();
                    d dVar = aVar.dineoutNativeXPTransformer;
                    String str2 = (String) entry.getKey();
                    dVar.getClass();
                    str2.getClass();
                    linkedHashMap.put(str2.equals("home") ? DineoutNativeScreenXP.HOME : str2.equals(d.COLLECTION_PAGE_XP_KEY) ? DineoutNativeScreenXP.COLLECTION : DineoutNativeScreenXP.INVALID, entry.getValue());
                }
                Map<String, Boolean> dineout_scenes = skeleton.getDineout_scenes();
                LinkedHashMap linkedHashMap2 = new LinkedHashMap(o0.a(dineout_scenes.size()));
                Iterator<T> it2 = dineout_scenes.entrySet().iterator();
                while (it2.hasNext()) {
                    Map.Entry entry2 = (Map.Entry) it2.next();
                    e eVar = aVar.dineoutScenesXPTransformer;
                    String str3 = (String) entry2.getKey();
                    eVar.getClass();
                    str3.getClass();
                    linkedHashMap2.put(str3.equals(e.SCENES_REVAMP_ENABLED) ? DineoutScenesXP.SCENES_REVAMP_ENABLED : DineoutScenesXP.INVALID, entry2.getValue());
                }
                Map<String, Boolean> experiment_map = skeleton.getExperiment_map();
                Map<String, Boolean> im_rn_stack = skeleton.getIm_rn_stack();
                LinkedHashMap linkedHashMap3 = new LinkedHashMap(o0.a(im_rn_stack.size()));
                Iterator<T> it3 = im_rn_stack.entrySet().iterator();
                while (it3.hasNext()) {
                    Map.Entry entry3 = (Map.Entry) it3.next();
                    g gVar3 = aVar.instamartNativeXPTransformer;
                    String str4 = (String) entry3.getKey();
                    gVar3.getClass();
                    linkedHashMap3.put(g.a(str4), entry3.getValue());
                }
                Map<String, Boolean> im_rn_l2_stack = skeleton.getIm_rn_l2_stack();
                LinkedHashMap linkedHashMap4 = new LinkedHashMap(o0.a(im_rn_l2_stack.size()));
                Iterator it4 = im_rn_l2_stack.entrySet().iterator();
                while (it4.hasNext()) {
                    Map.Entry entry4 = (Map.Entry) it4.next();
                    Iterator it5 = it4;
                    g gVar4 = aVar.instamartNativeXPTransformer;
                    String str5 = (String) entry4.getKey();
                    gVar4.getClass();
                    linkedHashMap4.put(g.a(str5), entry4.getValue());
                    it4 = it5;
                }
                gVar2 = new in.swiggy.android.tejas.h(6, (Integer) null, new in.swiggy.android.tejas.feature.discovery.pageskeleton.model.i(arrayList, uxVersion3, enable_food_prefetch, str, linkedHashMap, linkedHashMap2, experiment_map, linkedHashMap3, linkedHashMap4, skeleton.getShow_search_bar_on_home_page()));
            } else {
                FailureResponse failure = skeleton_response.getFailure();
                gVar2 = failure != null ? new in.swiggy.android.tejas.g(new q(failure.getError_message(), Integer.valueOf(failure.getError_code()), null, null, null, 28), null, null, 30) : new in.swiggy.android.tejas.g(new q("aggregated-skeleton-wrapper-empty", null, null, null, null, 30), null, null, 30);
            }
            fVar = gVar2;
        } else {
            fVar = null;
        }
        BaseResponseWrapper preferred_bl_response = aggregatedResponse.getPreferred_bl_response();
        if (preferred_bl_response != null) {
            String selected_tab = aggregatedResponse.getSelected_tab();
            SuccessResponse success = preferred_bl_response.getSuccess();
            if (success != null) {
                String requestId2 = aVar2 != null ? aVar2.getRequestId() : null;
                gVar = new in.swiggy.android.tejas.h(6, (Integer) null, new Response(null, null, null, false, requestId2 == null ? "" : requestId2, null, null, success, null, null, null, null, null, null, null, null, null, 130927, null));
            } else {
                AggregatedBLResponse aggregated_bl_response = preferred_bl_response.getAggregated_bl_response();
                if (aggregated_bl_response != null) {
                    String requestId3 = aVar2 != null ? aVar2.getRequestId() : null;
                    gVar = new in.swiggy.android.tejas.h(6, (Integer) null, new Response(null, null, null, false, requestId3 == null ? "" : requestId3, null, null, null, null, null, null, aggregated_bl_response, null, null, null, null, null, 129007, null));
                } else {
                    FailureResponse failure2 = preferred_bl_response.getFailure();
                    in.swiggy.android.tejas.g gVar5 = failure2 != null ? new in.swiggy.android.tejas.g(new q(failure2.getError_message(), 500, null, null, null, 28), 500, failure2.getError_message(), 6) : null;
                    gVar = gVar5 != null ? gVar5 : new in.swiggy.android.tejas.g(new q("aggregated-preferred-bl-wrapper-empty", null, null, null, null, 30), 500, null, 22);
                }
            }
            jVar = new in.swiggy.android.tejas.feature.discovery.pageskeleton.model.j(selected_tab, gVar);
        } else {
            jVar = null;
        }
        return new in.swiggy.android.tejas.feature.discovery.pageskeleton.model.a(fVar, jVar, aVar2, aggregatedResponse.getSelected_tab());
    }

    /* JADX WARN: Code duplicated, block: B:10:0x001b  */
    public static void d(String str, ArrayList arrayList, List list) {
        RequestContextMetadata requestContextMetadata;
        List<ContextualTrigger> contextualTriggers;
        if (str == null) {
            requestContextMetadata = null;
        } else {
            String str2 = !StringsKt.T(str) ? str : null;
            if (str2 != null) {
                requestContextMetadata = new RequestContextMetadata(str2, "", null, null, 12, null);
            } else {
                requestContextMetadata = null;
            }
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            ListingCardEntity listingCardEntity = (ListingCardEntity) it.next();
            if (requestContextMetadata != null) {
                listingCardEntity.setContextMetadata(requestContextMetadata);
                Object data = listingCardEntity.getData();
                GroupedContextualTrigger groupedContextualTrigger = data instanceof GroupedContextualTrigger ? (GroupedContextualTrigger) data : null;
                if (groupedContextualTrigger != null && (contextualTriggers = groupedContextualTrigger.getContextualTriggers()) != null) {
                    Iterator<T> it2 = contextualTriggers.iterator();
                    while (it2.hasNext()) {
                        ((ContextualTrigger) it2.next()).setRequestId(requestContextMetadata.getRequestId());
                    }
                }
            }
            arrayList.add(listingCardEntity);
        }
    }

    @Override // in.swiggy.android.tejas.coroutineUtils.e
    public final kotlinx.coroutines.flow.g a(Object obj) {
        AggregatedResponse aggregatedResponse = (AggregatedResponse) obj;
        aggregatedResponse.getClass();
        return new f0(new AggregatedPageSkeletonTransformer$execute$1(this, aggregatedResponse, null));
    }
}
