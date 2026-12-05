package in.swiggy.android.tejas.feature.tracking.cards;

import in.swiggy.android.tejas.api.ISwiggyApi;
import in.swiggy.android.tejas.commons.feature.tracking.cards.model.CardList;
import in.swiggy.android.tejas.commons.feature.tracking.cards.model.CardRequest;
import in.swiggy.android.tejas.commons.transformers.c;
import io.reactivex.d;
import io.reactivex.internal.operators.flowable.c0;
import io.reactivex.internal.operators.flowable.k0;
import io.reactivex.internal.operators.flowable.z;
import java.util.List;
import org.jetbrains.annotations.NotNull;
import retrofit2.Response;

/* JADX INFO: loaded from: classes7.dex */
public final class a {

    @NotNull
    private final ISwiggyApi cardsAPI;

    @NotNull
    private final c transformer;

    public a(ISwiggyApi iSwiggyApi, c cVar) {
        cVar.getClass();
        this.cardsAPI = iSwiggyApi;
        this.transformer = cVar;
    }

    public static List a(a aVar, in.swiggy.android.tejas.commons.api.models.a aVar2) {
        aVar2.getClass();
        return (List) aVar.transformer.transform(aVar2);
    }

    public final io.reactivex.internal.operators.single.b b(CardRequest cardRequest) {
        d<Response<in.swiggy.android.tejas.commons.api.models.a<CardList>>> trackCardList = this.cardsAPI.getTrackCardList(cardRequest);
        in.swiggy.android.tejas.feature.order.a aVar = new in.swiggy.android.tejas.feature.order.a(25, new in.swiggy.android.tejas.feature.tracking.a(2));
        trackCardList.getClass();
        return new io.reactivex.internal.operators.single.b(new k0(new c0(new z(new c0(trackCardList, aVar, 2), new in.swiggy.android.tejas.feature.order.a(26, new in.swiggy.android.tejas.feature.tracking.a(3))), new in.swiggy.android.tejas.feature.order.a(27, new in.swiggy.android.tejas.feature.tracking.a(4)), 2)), new in.swiggy.android.tejas.feature.order.a(28, new in.swiggy.android.swiggylynx.webchromeclient.a(this, 6)), 2);
    }
}
