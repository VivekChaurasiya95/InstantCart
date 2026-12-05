package in.swiggy.android.mxn.grid.viewmodels;

import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final /* synthetic */ class GridStoryDiscoveryCardSectionViewModel$initData$1$storyCardViewModel$1 extends FunctionReferenceImpl implements Function1<Boolean, Unit> {
    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        t tVar = (t) this.receiver;
        tVar.D = zBooleanValue;
        List list = tVar.K;
        int i2 = tVar.G;
        if (zBooleanValue) {
            in.swiggy.android.mxn.feature.home.video.f fVar = ((in.swiggy.android.mxn.feature.home.b) list.get(i2)).x;
            if (fVar != null) {
                fVar.i();
            }
        } else {
            in.swiggy.android.mxn.feature.home.video.f fVar2 = ((in.swiggy.android.mxn.feature.home.b) list.get(i2)).x;
            if (fVar2 != null) {
                fVar2.h();
            }
        }
        tVar.A = tVar.D;
        return Unit.f87273a;
    }
}
