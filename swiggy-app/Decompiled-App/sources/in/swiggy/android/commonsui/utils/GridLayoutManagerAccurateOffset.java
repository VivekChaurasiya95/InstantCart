package in.swiggy.android.commonsui.utils;

import android.view.View;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.d1;
import androidx.recyclerview.widget.e1;
import androidx.recyclerview.widget.s1;
import kotlin.Metadata;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lin/swiggy/android/commonsui/utils/GridLayoutManagerAccurateOffset;", "Landroidx/recyclerview/widget/GridLayoutManager;", "commonsui"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class GridLayoutManagerAccurateOffset extends GridLayoutManager {
    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.d1
    public final boolean p() {
        return false;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.d1
    public final boolean q() {
        return false;
    }

    @Override // androidx.recyclerview.widget.GridLayoutManager, androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.d1
    public final void r0(s1 s1Var) {
        super.r0(s1Var);
        int iH = H();
        int i2 = 0;
        for (int i3 = 0; i3 < iH; i3++) {
            View viewG = G(i3);
            if (viewG != null) {
                ((e1) viewG.getLayoutParams()).a();
                this.K.getClass();
                int i4 = this.F;
                int i5 = 1;
                if (1 == i4) {
                    d1.M(viewG);
                    throw null;
                }
                if (i2 != 0 && (i5 = i2 + 1) == i4) {
                    d1.M(viewG);
                    throw null;
                }
                i2 = i5;
            }
        }
    }

    @Override // androidx.recyclerview.widget.GridLayoutManager, androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.d1
    public final int z(s1 s1Var) {
        View viewG;
        s1Var.getClass();
        if (H() == 0 || (viewG = G(0)) == null) {
            return 0;
        }
        int iS = ((e1) viewG.getLayoutParams()).f11439a.s();
        int i2 = -d1.P(viewG);
        if (iS <= 0) {
            return i2;
        }
        throw null;
    }
}
