package in.swiggy.android.feature.search;

import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.d1;
import androidx.recyclerview.widget.v0;
import in.swiggy.android.dagger.z2;
import in.swiggy.android.view.SearchRecyclerView;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final /* synthetic */ class SearchItemsActionManager$searchLandingViewModel$3 extends FunctionReferenceImpl implements Function0<Boolean> {
    /* JADX WARN: Code duplicated, block: B:26:0x0045  */
    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        boolean z;
        z2 z2Var = ((in.swiggy.android.fragmentservices.impl.l) ((e0) this.receiver).f50234a).f51575f;
        SearchRecyclerView searchRecyclerView = z2Var != null ? (SearchRecyclerView) z2Var.f40674a : null;
        if (searchRecyclerView == null) {
            searchRecyclerView = null;
        }
        d1 layoutManager = searchRecyclerView != null ? searchRecyclerView.getLayoutManager() : null;
        LinearLayoutManager linearLayoutManager = layoutManager instanceof LinearLayoutManager ? (LinearLayoutManager) layoutManager : null;
        v0 adapter = searchRecyclerView != null ? searchRecyclerView.getAdapter() : null;
        if (linearLayoutManager != null && adapter != null && adapter.e() > 0) {
            z = linearLayoutManager.c1() < adapter.e() - 1;
        }
        return Boolean.valueOf(z);
    }
}
