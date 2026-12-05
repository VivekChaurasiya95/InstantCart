package in.swiggy.android.feature.collection;

import android.view.View;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.d1;
import in.swiggy.android.commonsui.view.SwiggyCommonRecyclerView;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final /* synthetic */ class CollectionFloatingCtaCoordinator$bind$1 extends FunctionReferenceImpl implements Function2<Integer, Integer, Unit> {
    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        View viewC;
        int iIntValue = ((Number) obj).intValue();
        int iIntValue2 = ((Number) obj2).intValue();
        k kVar = (k) this.receiver;
        SwiggyCommonRecyclerView swiggyCommonRecyclerView = kVar.f48063a.g1;
        swiggyCommonRecyclerView.getClass();
        d1 layoutManager = swiggyCommonRecyclerView.getLayoutManager();
        LinearLayoutManager linearLayoutManager = layoutManager instanceof LinearLayoutManager ? (LinearLayoutManager) layoutManager : null;
        if (linearLayoutManager != null && iIntValue >= 0 && iIntValue < linearLayoutManager.Q()) {
            int iB1 = linearLayoutManager.b1();
            int iD1 = linearLayoutManager.d1();
            if (iB1 > iIntValue || iIntValue > iD1 || (viewC = linearLayoutManager.C(iIntValue)) == null || Math.abs(viewC.getTop() - iIntValue2) >= 8) {
                if (Math.abs(iIntValue - iB1) > (iD1 - iB1) * 2) {
                    linearLayoutManager.t1(iIntValue, iIntValue > iB1 ? swiggyCommonRecyclerView.getHeight() : -swiggyCommonRecyclerView.getHeight());
                    i iVar = kVar.f48068g;
                    if (iVar != null) {
                        swiggyCommonRecyclerView.removeCallbacks(iVar);
                    }
                    i iVar2 = new i(kVar, swiggyCommonRecyclerView, linearLayoutManager, iIntValue, 0);
                    swiggyCommonRecyclerView.postDelayed(iVar2, 100L);
                    kVar.f48068g = iVar2;
                } else {
                    k.f(linearLayoutManager, iIntValue, iIntValue2, swiggyCommonRecyclerView);
                }
            }
        }
        return Unit.f87273a;
    }
}
