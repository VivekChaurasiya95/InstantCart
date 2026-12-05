package in.swiggy.android.feature.search;

import androidx.databinding.ObservableBoolean;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final /* synthetic */ class SearchItemsActionManager$searchLandingViewModel$2 extends FunctionReferenceImpl implements Function1<String, Unit> {
    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        String str = (String) obj;
        str.getClass();
        e0 e0Var = (e0) this.receiver;
        e0Var.getClass();
        if (!e0Var.f0() || !in.swiggy.android.mndutils.litemode.a.b) {
            in.swiggy.android.searchpagecommons.o oVarL = e0Var.L();
            oVarL.X.f(false);
            oVarL.T.f(false);
            oVarL.s = false;
            oVarL.V.f(str);
            ObservableBoolean observableBoolean = oVarL.W;
            observableBoolean.f(true);
            observableBoolean.b();
            e0.b(e0Var, str, null, null, "STORED_SEARCH", null, null, false, null, null, null, null, null, null, null, null, false, null, false, false, 1048566);
        }
        return Unit.f87273a;
    }
}
