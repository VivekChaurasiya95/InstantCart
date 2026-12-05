package in.swiggy.android.irctc.header;

import in.swiggy.android.tejas.feature.irctc.model.h;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final /* synthetic */ class IrctcHeaderViewModel$setV2Data$2$1 extends FunctionReferenceImpl implements Function1<e, Unit> {
    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Object next;
        e eVar = (e) obj;
        eVar.getClass();
        String str = eVar.f55322a;
        b bVar = (b) this.receiver;
        Iterator it = bVar.N.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!Intrinsics.e(((h) next).getStationId(), str));
        h hVar = (h) next;
        if (hVar != null) {
            bVar.b().d(bVar.b().f(eVar.b, bVar.c(), "station-toggle-item", "-", b.d(hVar)));
        }
        bVar.P.invoke(str);
        return Unit.f87273a;
    }
}
