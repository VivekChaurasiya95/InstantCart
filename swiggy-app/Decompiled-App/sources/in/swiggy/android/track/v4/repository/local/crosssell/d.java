package in.swiggy.android.track.v4.repository.local.crosssell;

import com.swiggy.gandalf.widgets.v2.CardInfo;
import com.swiggy.gandalf.widgets.v2.CardList;
import com.swiggy.gandalf.widgets.v2.CardListType;
import com.swiggy.gandalf.widgets.v2.SuccessResponse;
import com.swiggy.instamartgateway.discovery.v1.EvaluatePageResponse;
import in.swiggy.android.tejas.commons.error.q;
import in.swiggy.android.tejas.commons.feature.home.model.pageconfig.utils.HomeConfigData;
import in.swiggy.android.tejas.f;
import in.swiggy.android.tejas.im.configs.i;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.f0;
import kotlinx.coroutines.flow.g;

/* JADX INFO: loaded from: classes7.dex */
public final class d extends in.swiggy.android.tejas.coroutineUtils.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.tejas.commons.transformers.c f66995a;

    public d(in.swiggy.android.tejas.commons.transformers.c cVar) {
        cVar.getClass();
        this.f66995a = cVar;
    }

    /* JADX WARN: Code duplicated, block: B:19:0x003d  */
    /* JADX WARN: Code duplicated, block: B:21:0x0040  */
    @Override // in.swiggy.android.tejas.coroutineUtils.e
    public final g a(Object obj) {
        CardList card_list;
        SuccessResponse success;
        Map<String, SuccessResponse.PageConfigs> configs;
        SuccessResponse.PageConfigs pageConfigs;
        in.swiggy.android.tejas.im.configs.d dVar;
        i iVar;
        Object next;
        List<CardInfo> cards;
        EvaluatePageResponse evaluatePageResponse = (EvaluatePageResponse) obj;
        evaluatePageResponse.getClass();
        SuccessResponse success2 = evaluatePageResponse.getSuccess();
        CardInfo cardInfo = (success2 == null || (cards = success2.getCards()) == null) ? null : (CardInfo) CollectionsKt.firstOrNull(cards);
        if ((cardInfo != null ? cardInfo.getCard_list() : null) == null) {
            card_list = null;
        } else {
            CardList card_list2 = cardInfo.getCard_list();
            if (Intrinsics.e(card_list2 != null ? card_list2.getCard_list_type() : null, CardListType.CARD_LIST_TYPE_CLUSTER_WIDGET.INSTANCE)) {
                card_list = cardInfo.getCard_list();
            } else {
                card_list = null;
            }
        }
        if (card_list == null || (success = evaluatePageResponse.getSuccess()) == null || (configs = success.getConfigs()) == null || (pageConfigs = configs.get(in.swiggy.android.tejas.feature.home.transformers.discovery.configs.b.IM_PAGE_CONFIGS)) == null) {
            iVar = null;
        } else {
            List list = (List) this.f66995a.transform(new HomeConfigData(pageConfigs, null, 2, null));
            if (list != null) {
                Iterator it = list.iterator();
                do {
                    if (!it.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it.next();
                } while (!(((in.swiggy.android.tejas.im.configs.d) next) instanceof i));
                dVar = (in.swiggy.android.tejas.im.configs.d) next;
            } else {
                dVar = null;
            }
            if (dVar instanceof i) {
                iVar = (i) dVar;
            } else {
                iVar = null;
            }
        }
        return new f0(new InstamartCrossSellModelTransformer$execute$1((card_list == null || iVar == null) ? f.a.a(f.Companion, new q("Incorrect response format for IM Cross-sell API", null, null, null, null, 30), null, null, 30) : f.a.b(f.Companion, new b(card_list, iVar), null, 6), null));
    }
}
