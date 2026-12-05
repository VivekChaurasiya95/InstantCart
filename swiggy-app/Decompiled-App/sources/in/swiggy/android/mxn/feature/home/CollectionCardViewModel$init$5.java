package in.swiggy.android.mxn.feature.home;

import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.o0;
import kotlin.collections.p0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final /* synthetic */ class CollectionCardViewModel$init$5 extends FunctionReferenceImpl implements Function1<Long, Unit> {
    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        long jLongValue = ((Number) obj).longValue();
        a aVar = (a) this.receiver;
        LinkedHashMap linkedHashMapK = p0.k(aVar.f58944j, o0.b(new Pair("video_duration", String.valueOf(jLongValue))));
        Map map = aVar.t;
        if (map != null && !map.isEmpty()) {
            linkedHashMapK = p0.k(linkedHashMapK, map);
        }
        aVar.f58945k.a(aVar.f58945k.s(aVar.f58947m, "impression-duration-video", aVar.F0(), aVar.f58940f, aVar.n, linkedHashMapK));
        return Unit.f87273a;
    }
}
