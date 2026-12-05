package in.swiggy.android.mxn.grid.viewmodels;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final /* synthetic */ class GridCollectionDiscoveryCardSectionViewModel$initData$1$2 extends FunctionReferenceImpl implements Function1<Boolean, Unit> {
    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        h hVar = (h) this.receiver;
        hVar.J = zBooleanValue;
        if (!zBooleanValue || hVar.O) {
            in.swiggy.android.mxn.feature.home.video.f fVar = ((in.swiggy.android.mxn.feature.home.a) hVar.R.get(hVar.M)).A;
            if (fVar != null) {
                fVar.h();
            }
            ((in.swiggy.android.mxn.feature.home.a) hVar.R.get(hVar.M)).K0();
        } else {
            in.swiggy.android.mxn.feature.home.video.f fVar2 = ((in.swiggy.android.mxn.feature.home.a) hVar.R.get(hVar.M)).A;
            if (fVar2 != null) {
                fVar2.i();
            }
        }
        hVar.G = hVar.J;
        return Unit.f87273a;
    }
}
