package in.swiggy.android.food.pageviewmodels;

import com.swiggy.gandalf.widgets.v2.RequestMode;
import in.swiggy.android.discovery.models.ApiSource;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final /* synthetic */ class FoodDiscoveryFragmentViewModel$blPathwaysUseCase$2$2 extends FunctionReferenceImpl implements Function0<Unit> {
    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        in.swiggy.koordinates.core.e eVar;
        y yVar = (y) this.receiver;
        if (!yVar.Y3 && (eVar = yVar.X3) != null) {
            in.swiggy.android.blpathways.e eVarQ4 = yVar.q4();
            in.swiggy.android.blpathways.cache.d dVarD = eVarQ4.d();
            in.swiggy.android.blpathways.viewmodel.c cVar = eVarQ4.x;
            if (cVar == null) {
                dVarD.f30541f = false;
            } else {
                dVarD.getClass();
                cVar.r = false;
            }
            yVar.Z5(eVar, ApiSource.Others, null, RequestMode.REQUEST_MODE_INVALID.INSTANCE);
        }
        return Unit.f87273a;
    }
}
