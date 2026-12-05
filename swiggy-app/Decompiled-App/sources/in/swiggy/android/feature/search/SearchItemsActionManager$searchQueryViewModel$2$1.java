package in.swiggy.android.feature.search;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final /* synthetic */ class SearchItemsActionManager$searchQueryViewModel$2$1 extends FunctionReferenceImpl implements Function0<Unit> {
    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() throws CloneNotSupportedException {
        e0 e0Var = (e0) this.receiver;
        String strL = e0Var.L().l();
        if (strL == null) {
            strL = "";
        }
        e0Var.m0(strL, e0Var.L().L);
        return Unit.f87273a;
    }
}
