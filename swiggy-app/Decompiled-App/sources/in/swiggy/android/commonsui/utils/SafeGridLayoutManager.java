package in.swiggy.android.commonsui.utils;

import android.content.Context;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.l1;
import androidx.recyclerview.widget.s1;
import kotlin.Metadata;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0016\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lin/swiggy/android/commonsui/utils/SafeGridLayoutManager;", "Landroidx/recyclerview/widget/GridLayoutManager;", "commonsui"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public class SafeGridLayoutManager extends GridLayoutManager {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SafeGridLayoutManager(Context context, int i2, int i3) {
        super(context, i2, i3, false);
        context.getClass();
    }

    @Override // androidx.recyclerview.widget.GridLayoutManager, androidx.recyclerview.widget.d1
    public final int J(l1 l1Var, s1 s1Var) {
        l1Var.getClass();
        s1Var.getClass();
        if (this.p == 1) {
            return super.J(l1Var, s1Var);
        }
        int iB = s1Var.b();
        if (iB < 1) {
            return 0;
        }
        int i2 = this.F;
        int i3 = ((iB + i2) - 1) / i2;
        if (i3 > 10000) {
            return 10000;
        }
        return i3;
    }
}
