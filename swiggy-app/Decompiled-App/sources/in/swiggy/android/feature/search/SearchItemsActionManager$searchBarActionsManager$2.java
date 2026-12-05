package in.swiggy.android.feature.search;

import android.view.View;
import androidx.compose.foundation.lazy.layout.r1;
import in.swiggy.android.dagger.z2;
import in.swiggy.android.searchresults.o0;
import in.swiggy.android.searchutils.SearchEntryPoint;
import java.util.Stack;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final /* synthetic */ class SearchItemsActionManager$searchBarActionsManager$2 extends FunctionReferenceImpl implements Function0<Unit> {
    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() throws CloneNotSupportedException {
        String strL;
        View view;
        e0 e0Var = (e0) this.receiver;
        r1 r1Var = e0Var.q2;
        in.swiggy.android.fragmentservices.impl.l lVar = (in.swiggy.android.fragmentservices.impl.l) e0Var.f50234a;
        z2 z2Var = lVar.f51575f;
        if (z2Var == null || (view = (View) z2Var.f40677e) == null || view.getVisibility() != 0) {
            boolean z = r1Var.p() instanceof o0;
            if (e0Var.Z2 || ((Stack) r1Var.f4070d).size() <= 1 || z) {
                e0Var.u0(null);
                e0Var.Y2.a();
                e0Var.T2.b(false);
                e0Var.A.d();
                in.swiggy.android.searchcommons.s sVarP = r1Var.p();
                if (sVarP != null) {
                    sVarP.R3();
                }
                e0Var.c(z);
                if (z && e0Var.f50236d != SearchEntryPoint.INSTAMART && e0Var.g0() && (strL = e0Var.L().l()) != null && strL.length() != 0) {
                    String strL2 = e0Var.L().l();
                    e0Var.m0(strL2 != null ? strL2 : "", e0Var.L().o());
                } else if (z && in.swiggy.android.widget.list.label.di.a.u(r1Var) != null) {
                    String strL3 = e0Var.L().l();
                    e0Var.m0(strL3 != null ? strL3 : "", e0Var.L().o());
                }
                e0Var.v0();
                e0Var.F0();
                if (z && !(r1Var.p() instanceof o0)) {
                    e0Var.b0(null);
                }
            } else {
                lVar.u = true;
                ((in.swiggy.android.mvvm.services.m) lVar.f12629a).getActivity().onBackPressed();
            }
        } else {
            lVar.M();
        }
        return Unit.f87273a;
    }
}
