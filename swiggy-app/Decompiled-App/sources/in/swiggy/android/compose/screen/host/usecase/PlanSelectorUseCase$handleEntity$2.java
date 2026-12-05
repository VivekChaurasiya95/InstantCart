package in.swiggy.android.compose.screen.host.usecase;

import in.swiggy.android.tejas.feature.restaurant.model.o;
import in.swiggy.android.tejas.superV2.collection.g;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final /* synthetic */ class PlanSelectorUseCase$handleEntity$2 extends FunctionReferenceImpl implements Function0<Unit> {
    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        ArrayList arrayListI;
        c cVar = (c) this.receiver;
        in.swiggy.android.compose.screen.host.model.b bVar = (in.swiggy.android.compose.screen.host.model.b) cVar.f35754k.getValue();
        if (bVar != null) {
            if (bVar.f35288g) {
                g gVar = cVar.n;
                if (gVar != null) {
                    cVar.a(gVar);
                } else {
                    cVar.d();
                }
            } else {
                o oVar = cVar.f35756m;
                if (((oVar == null || (arrayListI = oVar.i()) == null) ? 0 : arrayListI.size()) == 1) {
                    o oVar2 = cVar.f35756m;
                    g gVar2 = oVar2 != null ? (g) oVar2.i().get(0) : null;
                    cVar.n = gVar2;
                    if (gVar2 != null) {
                        cVar.a(gVar2);
                    }
                } else {
                    cVar.f35753j = false;
                    cVar.f();
                    cVar.b();
                }
            }
        }
        return Unit.f87273a;
    }
}
