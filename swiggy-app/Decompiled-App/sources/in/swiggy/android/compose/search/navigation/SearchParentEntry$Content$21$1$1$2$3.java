package in.swiggy.android.compose.search.navigation;

import in.swiggy.android.compose.search.core.f1;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final /* synthetic */ class SearchParentEntry$Content$21$1$1$2$3 extends FunctionReferenceImpl implements Function0<Unit> {
    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() throws Throwable {
        in.swiggy.android.compose.search.result.b0 b0Var;
        in.swiggy.android.compose.search.state.l lVar = (in.swiggy.android.compose.search.state.l) this.receiver;
        if (!lVar.x && lVar.C) {
            in.swiggy.android.compose.search.result.m mVar = lVar.p0;
            f1 f1Var = (f1) mVar.b.getValue();
            if (f1Var.f36101g == null || mVar.E.length() == 0) {
                lVar.b4();
            } else {
                String str = mVar.E;
                in.swiggy.android.compose.search.result.f0 f0Var = f1Var.f36101g;
                in.swiggy.android.compose.search.result.h hVarL = mVar.l(str, (f0Var == null || (b0Var = f0Var.f36592c) == null) ? null : b0Var.D);
                if (hVarL != null) {
                    mVar.U = hVarL.f36871d;
                    mVar.V = hVarL.f36875h;
                    mVar.R(f1Var, hVarL, str);
                }
            }
        }
        return Unit.f87273a;
    }
}
