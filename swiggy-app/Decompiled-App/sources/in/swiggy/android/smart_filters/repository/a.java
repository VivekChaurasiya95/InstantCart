package in.swiggy.android.smart_filters.repository;

import com.squareup.wire.AnyMessage;
import com.squareup.wire.ProtoAdapter;
import com.swiggy.gandalf.widgets.v2.Card;
import com.swiggy.gandalf.widgets.v2.CardInfo;
import com.swiggy.gandalf.widgets.v2.InlineViewFilterSortWidget;
import com.swiggy.gandalf.widgets.v2.SuccessResponse;
import in.swiggy.android.mvvm.services.k;
import in.swiggy.android.smart_filters.e;
import in.swiggy.android.tejas.commons.error.q;
import in.swiggy.android.tejas.commons.transformers.c;
import in.swiggy.android.tejas.f;
import in.swiggy.android.tejas.g;
import in.swiggy.android.tejas.h;
import in.swiggy.android.tejas.r;
import in.swiggy.koordinates.compass.core.b;
import java.util.List;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlinx.coroutines.n;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.scheduling.d;
import retrofit2.Response;

/* JADX INFO: loaded from: classes7.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.smart_filters.api.a f64498a;
    public final b b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final c f64499c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final in.swiggy.android.commons.utils.a f64500d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final k f64501e;

    public a(in.swiggy.android.smart_filters.api.a aVar, b bVar, c cVar, in.swiggy.android.commons.utils.a aVar2, k kVar) {
        bVar.getClass();
        cVar.getClass();
        aVar2.getClass();
        kVar.getClass();
        this.f64498a = aVar;
        this.b = bVar;
        this.f64499c = cVar;
        this.f64500d = aVar2;
        this.f64501e = kVar;
    }

    /* JADX WARN: Code duplicated, block: B:24:0x0079  */
    /* JADX WARN: Code duplicated, block: B:38:0x00a5  */
    /* JADX WARN: Code duplicated, block: B:40:0x00ac  */
    public static final f a(a aVar, Response response) {
        in.swiggy.android.tejas.feature.listing.facets.model.b bVar;
        Card card;
        AnyMessage card2;
        k kVar = aVar.f64501e;
        if (!response.isSuccessful()) {
            return new g(new q(kVar.getString(e.api_failed), Integer.valueOf(response.code()), null, null, null, 28), null, null, 30);
        }
        Integer numValueOf = Integer.valueOf(r.ERROR_CODE_INTERNAL);
        com.swiggy.gandalf.widgets.v2.Response response2 = (com.swiggy.gandalf.widgets.v2.Response) response.body();
        if (response2 == null) {
            return new g(new in.swiggy.android.tejas.commons.error.g(1, numValueOf, null, kVar.getString(e.response_body_null)), null, null, 30);
        }
        SuccessResponse success = response2.getSuccess();
        List<CardInfo> cards = success != null ? success.getCards() : null;
        List<CardInfo> list = cards;
        if (list == null || list.isEmpty()) {
            return new g(new in.swiggy.android.tejas.commons.error.g(1, numValueOf, null, kVar.getString(e.response_body_null)), null, null, 30);
        }
        for (CardInfo cardInfo : cards) {
            if (cardInfo.getCard() == null || (card = cardInfo.getCard()) == null || (card2 = card.getCard()) == null) {
                bVar = null;
            } else {
                ProtoAdapter<InlineViewFilterSortWidget> protoAdapter = InlineViewFilterSortWidget.ADAPTER;
                if (card2.unpackOrNull(protoAdapter) == null) {
                    bVar = null;
                } else {
                    bVar = (in.swiggy.android.tejas.feature.listing.facets.model.b) aVar.f64499c.transform((InlineViewFilterSortWidget) card2.unpack(protoAdapter));
                }
            }
            if (bVar != null) {
                return bVar != null ? new h(6, (Integer) null, bVar) : new g(new in.swiggy.android.tejas.commons.error.g(1, numValueOf, null, kVar.getString(e.unknown_error)), null, null, 30);
            }
        }
        bVar = null;
        if (bVar != null) {
        }
    }

    public final Object b(Object obj, String str, ContinuationImpl continuationImpl) {
        kotlinx.coroutines.scheduling.e eVar = o0.f88175a;
        return n.D(d.f88225a, new SmartFiltersRepository$getSmartFilters$2(this, str, obj, null), continuationImpl);
    }
}
