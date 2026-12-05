package in.swiggy.android.feature.search;

import in.swiggy.android.dagger.z2;
import in.swiggy.android.view.SearchRecyclerView;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final /* synthetic */ class SearchItemsActionManager$initRelevance$3 extends FunctionReferenceImpl implements Function0<Unit> {
    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        e0 e0Var = (e0) this.receiver;
        if (e0Var.R2.k2.b) {
            e0Var.E0(e0Var.H().n(in.swiggy.android.commonsui.ui.g.dimen_84dp));
        }
        e0Var.y.f50232i = null;
        z2 z2Var = ((in.swiggy.android.fragmentservices.impl.l) e0Var.f50234a).f51575f;
        SearchRecyclerView searchRecyclerView = z2Var != null ? (SearchRecyclerView) z2Var.f40674a : null;
        SearchRecyclerView searchRecyclerView2 = searchRecyclerView != null ? searchRecyclerView : null;
        if (searchRecyclerView2 != null) {
            searchRecyclerView2.X();
        }
        return Unit.f87273a;
    }
}
