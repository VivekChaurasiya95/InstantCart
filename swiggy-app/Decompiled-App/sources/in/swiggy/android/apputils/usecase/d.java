package in.swiggy.android.apputils.usecase;

import in.swiggy.android.deeplinks.processor.CollectionLinkProcessor;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.collections.p0;

/* JADX INFO: loaded from: classes3.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.analytics.newrelic.b f30419a;

    public d(in.swiggy.android.analytics.newrelic.b bVar) {
        bVar.getClass();
        this.f30419a = bVar;
    }

    public final void a(b bVar) {
        this.f30419a.h("dish_offer_visibility_error", p0.e(new Pair(CollectionLinkProcessor.QUERY_PARAM_REST_ID, bVar.f30406a), new Pair("restaurant_name", bVar.b), new Pair(CollectionLinkProcessor.QUERY_PARAM_IS_PROMOTED, Boolean.valueOf(bVar.f30407c)), new Pair("dish_id", bVar.f30408d), new Pair("dish_name", bVar.f30409e), new Pair("mismatched_offers", CollectionsKt.b0(bVar.f30410f, ",", null, null, null, 62)), new Pair("screen_name", bVar.f30411g), new Pair(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.WIDGET_ID, ""), new Pair("class_tag", bVar.f30412h)));
    }

    public final void b(c cVar) {
        Pair pair = new Pair(CollectionLinkProcessor.QUERY_PARAM_REST_ID, cVar.f30413a);
        Pair pair2 = new Pair("restaurant_name", cVar.b);
        Pair pair3 = new Pair(CollectionLinkProcessor.QUERY_PARAM_IS_PROMOTED, Boolean.valueOf(cVar.f30414c));
        Pair pair4 = new Pair("mismatched_offers", CollectionsKt.b0(cVar.f30415d, ",", null, null, null, 62));
        Pair pair5 = new Pair("screen_name", cVar.f30416e);
        String str = cVar.f30417f;
        if (str == null) {
            str = "";
        }
        this.f30419a.h("restaurant_offer_visibility_error", p0.e(pair, pair2, pair3, pair4, pair5, new Pair(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.WIDGET_ID, str), new Pair("class_tag", cVar.f30418g)));
    }
}
