package in.swiggy.android.commonsui.view.smoothlayoutmanager;

import android.content.Context;
import android.util.AttributeSet;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.s1;
import com.google.android.material.datepicker.z;
import in.swiggy.android.commonsui.view.adapters.PreCachingLayoutManager;

/* JADX INFO: loaded from: classes4.dex */
public class SwiggySmoothLinearLayoutManager extends PreCachingLayoutManager {
    public a F;
    public z G;
    public boolean H;
    public int I;
    public int J;

    public SwiggySmoothLinearLayoutManager(Context context, int i2) {
        super(context, i2, false);
        this.E = -1;
        this.H = true;
        this.I = -1;
        this.J = 0;
        A1(context);
    }

    public final void A1(Context context) {
        this.F = new a(context, this.J, this.I);
        this.G = new z(context, 1);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.d1
    public final void N0(RecyclerView recyclerView, s1 s1Var, int i2) {
        if (this.H) {
            a aVar = this.F;
            aVar.f11538a = i2;
            O0(aVar);
        } else {
            z zVar = this.G;
            zVar.f11538a = i2;
            O0(zVar);
        }
    }

    public SwiggySmoothLinearLayoutManager(Context context) {
        super(context);
        this.I = -1;
        this.H = false;
        this.J = 0;
        A1(context);
    }

    public SwiggySmoothLinearLayoutManager(Context context, AttributeSet attributeSet, int i2, int i3) {
        super(context, attributeSet, i2, i3);
        this.H = true;
        this.I = -1;
        this.J = 0;
        A1(context);
    }
}
