package in.swiggy.android.feature.collection;

import android.view.View;
import android.widget.LinearLayout;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.d1;
import in.swiggy.android.commonapp.databinding.r1;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final /* synthetic */ class CollectionFloatingCtaCoordinator$bind$3 extends FunctionReferenceImpl implements Function1<Integer, Integer> {
    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int iD1;
        int iIntValue = ((Number) obj).intValue();
        r1 r1Var = ((k) this.receiver).f48063a;
        d1 layoutManager = r1Var.g1.getLayoutManager();
        LinearLayoutManager linearLayoutManager = layoutManager instanceof LinearLayoutManager ? (LinearLayoutManager) layoutManager : null;
        if (linearLayoutManager != null) {
            LinearLayout linearLayout = r1Var.g2;
            linearLayout.getClass();
            LinearLayout linearLayout2 = linearLayout.getVisibility() == 0 ? linearLayout : null;
            int bottom = linearLayout2 != null ? linearLayout2.getBottom() : 0;
            if (bottom != 0 && iIntValue <= (iD1 = linearLayoutManager.d1())) {
                int i2 = iIntValue;
                while (true) {
                    View viewC = linearLayoutManager.C(i2);
                    if (viewC == null || viewC.getBottom() <= bottom) {
                        if (i2 == iD1) {
                            break;
                        }
                        i2++;
                    } else {
                        iIntValue = i2;
                        break;
                    }
                }
            }
        }
        return Integer.valueOf(iIntValue);
    }
}
