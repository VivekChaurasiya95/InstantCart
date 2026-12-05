package androidx.compose.ui.viewinterop;

import android.view.View;
import androidx.compose.ui.focus.q;
import androidx.compose.ui.p;

/* JADX INFO: loaded from: classes3.dex */
public final class o extends p implements q {
    @Override // androidx.compose.ui.focus.q
    public final void e0(androidx.compose.ui.focus.o oVar) {
        View viewI = in.swiggy.android.widget.list.label.di.a.i(this);
        oVar.a(this.f7911a.n && in.swiggy.android.widget.list.label.di.a.i(this).hasFocusable());
        View viewFindFocus = viewI.findFocus();
        if (viewFindFocus != null) {
            oVar.e(androidx.compose.ui.focus.g.a(viewFindFocus, viewI));
        }
    }
}
