package in.swiggy.android.discovery.usecases;

import in.swiggy.android.instamart_base.store.StoreType;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final /* synthetic */ class InstamartWrapperUseCase$trackCroutonViewModel$2$3 extends FunctionReferenceImpl implements Function1<in.swiggy.android.overlays.trackCrouton.dataSource.a, Unit> {
    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        in.swiggy.android.overlays.trackCrouton.dataSource.a aVar = (in.swiggy.android.overlays.trackCrouton.dataSource.a) obj;
        aVar.getClass();
        h1 h1Var = (h1) this.receiver;
        h1Var.getClass();
        Pair pair = new Pair("bl", "IM");
        Pair pair2 = new Pair("storeId", h1Var.f42836h.f(StoreType.PRIMARY));
        Pair pair3 = new Pair("subtext", aVar.f61459c);
        Pair pair4 = new Pair("shipmentID", aVar.f61458a);
        in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a aVar2 = in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.INSTANCE;
        in.swiggy.android.feature.search.n nVar = h1Var.E;
        ArrayList arrayList = nVar != null ? nVar.b.w3 : null;
        aVar2.getClass();
        h1Var.f42835g.d(h1Var.f42835g.v(9999, "Instamart", "click-tracking-hud", "-", kotlin.collections.p0.i(pair, pair2, pair3, pair4, new Pair(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.PARAM_PARENT_DATA_KEY, in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.n(arrayList)))));
        h1Var.y.setValue(aVar);
        return Unit.f87273a;
    }
}
