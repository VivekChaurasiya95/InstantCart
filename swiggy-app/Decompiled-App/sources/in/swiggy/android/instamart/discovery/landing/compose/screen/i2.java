package in.swiggy.android.instamart.discovery.landing.compose.screen;

import android.view.View;
import in.swiggy.android.mndutils.datamodel.ToolTipType;

/* JADX INFO: loaded from: classes6.dex */
public final class i2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public in.swiggy.android.widget.compose.kit.c2 f53757a;
    public final ToolTipType b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public in.swiggy.android.widget.compose.kit.w f53758c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final View f53759d;

    public i2(in.swiggy.android.widget.compose.kit.c2 c2Var, ToolTipType toolTipType, in.swiggy.android.widget.compose.kit.w wVar, View view) {
        c2Var.getClass();
        toolTipType.getClass();
        wVar.getClass();
        view.getClass();
        this.f53757a = c2Var;
        this.b = toolTipType;
        this.f53758c = wVar;
        this.f53759d = view;
    }

    public final androidx.compose.ui.geometry.c a() {
        int i2 = h2.f53741a[this.b.ordinal()];
        if (i2 == 1 || i2 == 2) {
            in.swiggy.android.widget.compose.kit.w wVar = this.f53758c;
            androidx.compose.ui.geometry.c cVar = wVar.b;
            return cVar == null ? wVar.f69978a : cVar;
        }
        in.swiggy.android.widget.compose.kit.w wVar2 = this.f53758c;
        if (i2 != 3) {
            return wVar2.f69978a;
        }
        androidx.compose.ui.geometry.c cVar2 = wVar2.f69979c;
        return cVar2 == null ? wVar2.f69978a : cVar2;
    }
}
