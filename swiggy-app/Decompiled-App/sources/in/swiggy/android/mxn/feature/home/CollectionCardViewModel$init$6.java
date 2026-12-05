package in.swiggy.android.mxn.feature.home;

import in.swiggy.android.tejas.commons.oldapi.models.listing.cards.CTAData;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.p0;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final /* synthetic */ class CollectionCardViewModel$init$6 extends FunctionReferenceImpl implements Function0<Unit> {
    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        a aVar = (a) this.receiver;
        Map map = aVar.t;
        Map map2 = aVar.f58944j;
        Function0 function0 = aVar.r;
        Pair pair = new Pair(CTAData.TYPE_TRANSITION, function0 != null ? (String) function0.invoke() : null);
        Function0 function1 = aVar.s;
        LinkedHashMap linkedHashMapK = p0.k(map2, p0.g(pair, new Pair("direction", String.valueOf(function1 != null ? (String) function1.invoke() : null))));
        if (map != null && !map.isEmpty()) {
            linkedHashMapK = p0.k(linkedHashMapK, map);
        }
        aVar.f58945k.d(aVar.f58945k.s(aVar.f58947m, "click-scroll-video", aVar.F0(), aVar.f58940f, aVar.n, linkedHashMapK));
        return Unit.f87273a;
    }
}
