package in.swiggy.android.mxn_common.utils;

import android.content.Context;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.l1;
import androidx.recyclerview.widget.s1;
import in.swiggy.android.commons.utils.w;
import kotlin.Metadata;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lin/swiggy/android/mxn_common/utils/SwiggyLinearLayoutManager;", "Landroidx/recyclerview/widget/LinearLayoutManager;", "mxn-common"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class SwiggyLinearLayoutManager extends LinearLayoutManager {
    public final b E;
    public boolean F;

    public SwiggyLinearLayoutManager(Context context, b bVar) {
        super(context, bVar.f60173a, false);
        this.E = bVar;
        this.F = true;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager
    public final void Q0(s1 s1Var, int[] iArr) {
        s1Var.getClass();
        iArr.getClass();
        if (this.p == 1) {
            b bVar = this.E;
            if (bVar.b > 0) {
                int paddingTop = ((this.o - getPaddingTop()) - getPaddingBottom()) * bVar.b;
                iArr[0] = paddingTop;
                iArr[1] = paddingTop;
                return;
            }
        }
        super.Q0(s1Var, iArr);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.d1
    public final boolean p() {
        return super.p() && this.F;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.d1
    public final void q0(l1 l1Var, s1 s1Var) {
        try {
            super.q0(l1Var, s1Var);
        } catch (IllegalArgumentException e2) {
            w.l("SwiggyLinearLayoutManager", new Exception("IllegalArgumentException in onLayoutChildren - view hierarchy invalid during layout", e2));
        } catch (IllegalStateException e3) {
            w.l("SwiggyLinearLayoutManager", new Exception("IllegalStateException in onLayoutChildren", e3));
        } catch (IndexOutOfBoundsException e4) {
            w.l("SwiggyLinearLayoutManager", new Exception("IndexOutOfBoundsException in onLayoutChildren", e4));
        }
    }
}
