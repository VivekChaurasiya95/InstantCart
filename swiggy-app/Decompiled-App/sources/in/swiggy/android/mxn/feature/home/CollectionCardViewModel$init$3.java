package in.swiggy.android.mxn.feature.home;

import in.swiggy.android.analytics.gtm.c;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.p0;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final /* synthetic */ class CollectionCardViewModel$init$3 extends FunctionReferenceImpl implements Function0<Unit> {
    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        a aVar = (a) this.receiver;
        c cVarS = aVar.f58945k.s(aVar.f58947m, "click-image-card-item", aVar.f58936a.getCollectionId(), aVar.f58940f, aVar.n, aVar.f58944j);
        in.swiggy.android.analytics.interfaces.a aVar2 = aVar.f58945k;
        aVar2.d(cVarS);
        Map mapK = aVar.f58944j;
        Map map = aVar.t;
        if (!Intrinsics.e(aVar.f58947m, "") && !Intrinsics.e(aVar.n, "")) {
            in.swiggy.android.analytics.interfaces.a aVar3 = aVar.f58945k;
            String str = aVar.f58947m;
            String strF0 = aVar.F0();
            int i2 = aVar.f58940f;
            String str2 = aVar.n;
            if (map != null && !map.isEmpty()) {
                mapK = p0.k(map, mapK);
            }
            aVar2.d(aVar3.s(str, "click-preview-video", strF0, i2, str2, mapK));
        }
        return Unit.f87273a;
    }
}
