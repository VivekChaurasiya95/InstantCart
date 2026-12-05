package in.swiggy.android.commonsui.view.adapters;

import android.content.Context;
import android.util.AttributeSet;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.l1;
import androidx.recyclerview.widget.s1;
import in.swiggy.android.commons.utils.w;

/* JADX INFO: loaded from: classes4.dex */
public class PreCachingLayoutManager extends LinearLayoutManager implements a {
    public int E;

    public PreCachingLayoutManager(Context context) {
        super(context);
        this.E = -1;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager
    public final int l1(s1 s1Var) {
        int i2 = this.E;
        if (i2 > 0) {
            return i2;
        }
        return 0;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.d1
    public final void q0(l1 l1Var, s1 s1Var) {
        try {
            super.q0(l1Var, s1Var);
        } catch (IllegalStateException e2) {
            w.l("PreCachingLayoutManager", new Exception("IllegalStateException in onLayoutChildren", e2));
        } catch (IndexOutOfBoundsException e3) {
            w.l("PreCachingLayoutManager", new Exception("IndexOutOfBoundsException in onLayoutChildren", e3));
        }
    }

    public final void z1(int i2) {
        this.E = i2;
    }

    public PreCachingLayoutManager(Context context, AttributeSet attributeSet, int i2, int i3) {
        super(context, attributeSet, i2, i3);
        this.E = -1;
    }
}
