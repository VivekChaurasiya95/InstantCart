package in.swiggy.android.tejas.feature.relevance;

import in.swiggy.android.tejas.commons.error.q;
import in.swiggy.android.tejas.commons.error.s;
import in.swiggy.android.tejas.commons.feature.listing.relevance.model.Relevance;
import in.swiggy.android.tejas.e;
import in.swiggy.android.tejas.f;
import in.swiggy.android.tejas.g;
import in.swiggy.android.tejas.r;
import io.reactivex.t;
import org.jetbrains.annotations.NotNull;
import retrofit2.Response;

/* JADX INFO: loaded from: classes7.dex */
public final class b {

    @NotNull
    private final IRelevanceResultsAPI api;

    @NotNull
    private final in.swiggy.android.tejas.api.c errorCheckerLanding;

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c errorTransformerLanding;

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c exceptionTransformer;

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c landingTransformer;

    public b(c cVar, in.swiggy.android.tejas.commons.transformers.c cVar2, e eVar, in.swiggy.android.tejas.api.c cVar3, in.swiggy.android.tejas.commons.transformers.c cVar4) {
        cVar2.getClass();
        cVar3.getClass();
        cVar4.getClass();
        this.api = cVar;
        this.landingTransformer = cVar2;
        this.exceptionTransformer = eVar;
        this.errorCheckerLanding = cVar3;
        this.errorTransformerLanding = cVar4;
    }

    public static f a(b bVar, Response response) {
        response.getClass();
        return r.INSTANCE.b(response, bVar.errorCheckerLanding, bVar.landingTransformer, bVar.errorTransformerLanding);
    }

    public static io.reactivex.internal.operators.maybe.e b(b bVar, Throwable th) {
        th.getClass();
        s qVar = (s) bVar.exceptionTransformer.transform(th);
        if (qVar == null) {
            qVar = new q(r.MESSAGE_UNSUCCESSFUL_RESPONSE, null, null, null, null, 30);
        }
        return t.b(new g(qVar, null, null, 30));
    }

    public final io.reactivex.internal.operators.single.b c(Relevance relevance, double d2, double d3, Object obj) {
        String sectionId;
        IRelevanceResultsAPI iRelevanceResultsAPI = this.api;
        if (relevance == null || (sectionId = relevance.getSectionId()) == null) {
            sectionId = "";
        }
        t<Response<com.swiggy.gandalf.widgets.v2.Response>> relevantItems = iRelevanceResultsAPI.getRelevantItems(sectionId, d2, d3, obj);
        in.swiggy.android.tejas.feature.order.a aVar = new in.swiggy.android.tejas.feature.order.a(9, new a(this, 0));
        relevantItems.getClass();
        io.reactivex.internal.operators.single.b bVar = new io.reactivex.internal.operators.single.b(relevantItems, aVar, 2);
        int i2 = 1;
        return new io.reactivex.internal.operators.single.b(bVar, new in.swiggy.android.tejas.feature.order.a(10, new a(this, i2)), i2);
    }
}
