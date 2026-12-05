package in.swiggy.dls.componentkit.overflow.viewholders;

import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import androidx.recyclerview.widget.w1;
import androidx.work.impl.model.p;
import in.swiggy.android.dls.textview.TextStyle;
import in.swiggy.android.dls.theme.ThemeColorMode;
import in.swiggy.android.widget.rig.compose.q0;
import in.swiggy.dls.componentkit.databinding.q;
import in.swiggy.dls.componentkit.e;
import in.swiggy.dls.componentkit.overflow.datamodels.OverflowSize;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes8.dex */
public final class b extends w1 {
    public final TextStyle A;
    public final q u;
    public final ThemeColorMode v;
    public final OverflowSize w;
    public final Function1 x;
    public final ObservableBoolean y;
    public final ObservableField z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(q qVar, ThemeColorMode themeColorMode, OverflowSize overflowSize, q0 q0Var) {
        TextStyle textStyle;
        super(qVar.f10142e);
        overflowSize.getClass();
        q0Var.getClass();
        this.u = qVar;
        this.v = themeColorMode;
        this.w = overflowSize;
        this.x = q0Var;
        this.y = new ObservableBoolean(true);
        this.z = new ObservableField();
        int i2 = a.b[overflowSize.ordinal()];
        if (i2 == 1) {
            textStyle = TextStyle.BODY1_REGULAR;
        } else {
            if (i2 != 2) {
                p.j();
                throw null;
            }
            textStyle = TextStyle.BODY2_REGULAR;
        }
        this.A = textStyle;
    }

    public final int Q(boolean z) {
        q qVar = this.u;
        return z ? qVar.f10142e.getContext().getResources().getDimensionPixelSize(e.dls_ck_dimen_20dp) : qVar.f10142e.getContext().getResources().getDimensionPixelSize(e.dls_ck_dimen_16dp);
    }
}
