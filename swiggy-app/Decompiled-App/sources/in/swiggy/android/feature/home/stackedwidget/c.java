package in.swiggy.android.feature.home.stackedwidget;

import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.b1;
import androidx.recyclerview.widget.e1;
import androidx.recyclerview.widget.s1;
import androidx.recyclerview.widget.v0;

/* JADX INFO: loaded from: classes6.dex */
public final class c extends b1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final d f49081a;

    public c(d dVar) {
        this.f49081a = dVar;
    }

    @Override // androidx.recyclerview.widget.b1
    public final void c(Rect rect, View view, RecyclerView recyclerView, s1 s1Var) {
        int iE;
        rect.getClass();
        view.getClass();
        s1Var.getClass();
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        layoutParams.getClass();
        e1 e1Var = (e1) layoutParams;
        v0 adapter = recyclerView.getAdapter();
        if (adapter == null || (iE = adapter.e()) == 0) {
            return;
        }
        int iP = e1Var.f11439a.p() % iE;
        d dVar = this.f49081a;
        rect.left = dVar.i0(iP);
        rect.right = dVar.e1(iP);
        rect.top = dVar.c1(iP);
        rect.bottom = dVar.t1(iP);
    }
}
