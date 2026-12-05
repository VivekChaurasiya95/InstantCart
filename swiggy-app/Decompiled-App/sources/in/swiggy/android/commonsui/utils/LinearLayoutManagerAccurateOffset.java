package in.swiggy.android.commonsui.utils;

import android.content.Context;
import android.view.View;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.d1;
import androidx.recyclerview.widget.e1;
import androidx.recyclerview.widget.s1;
import kotlin.Metadata;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lin/swiggy/android/commonsui/utils/LinearLayoutManagerAccurateOffset;", "Landroidx/recyclerview/widget/LinearLayoutManager;", "commonsui"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class LinearLayoutManagerAccurateOffset extends LinearLayoutManager {
    public final a E;
    public final boolean F;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LinearLayoutManagerAccurateOffset(Context context, a aVar) {
        super(context, 1, false);
        context.getClass();
        aVar.getClass();
        this.E = aVar;
        this.F = true;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.d1
    public final boolean p() {
        return super.p() && this.F;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.d1
    public final boolean q() {
        return super.q() && this.F;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.d1
    public final void r0(s1 s1Var) {
        super.r0(s1Var);
        int iH = H();
        for (int i2 = 0; i2 < iH; i2++) {
            View viewG = G(i2);
            if (viewG != null) {
                this.E.b.put(Integer.valueOf(((e1) viewG.getLayoutParams()).f11439a.s()), Integer.valueOf(d1.M(viewG)));
            }
        }
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.d1
    public final int z(s1 s1Var) {
        View viewG;
        s1Var.getClass();
        if (H() == 0 || (viewG = G(0)) == null) {
            return 0;
        }
        int iS = ((e1) viewG.getLayoutParams()).f11439a.s();
        int iIntValue = -d1.P(viewG);
        for (int i2 = 0; i2 < iS; i2++) {
            Integer num = (Integer) this.E.b.get(Integer.valueOf(i2));
            iIntValue += num != null ? num.intValue() : 0;
        }
        return iIntValue;
    }
}
