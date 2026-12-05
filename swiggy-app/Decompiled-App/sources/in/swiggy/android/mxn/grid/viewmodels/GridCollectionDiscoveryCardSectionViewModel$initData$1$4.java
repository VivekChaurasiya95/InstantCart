package in.swiggy.android.mxn.grid.viewmodels;

import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final /* synthetic */ class GridCollectionDiscoveryCardSectionViewModel$initData$1$4 extends FunctionReferenceImpl implements Function0<Integer> {
    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        h hVar = (h) this.receiver;
        return Integer.valueOf(hVar.O ? hVar.R.size() : hVar.M);
    }
}
