package in.swiggy.dls.componentkit.util;

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.b1;
import androidx.recyclerview.widget.s1;

/* JADX INFO: loaded from: classes8.dex */
public final class d extends b1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final e f82238a;

    public d(e eVar) {
        this.f82238a = eVar;
    }

    @Override // androidx.recyclerview.widget.b1
    public final void c(Rect rect, View view, RecyclerView recyclerView, s1 s1Var) {
        rect.getClass();
        view.getClass();
        s1Var.getClass();
        int iQ = RecyclerView.Q(view);
        e eVar = this.f82238a;
        if (iQ == 0) {
            rect.left = view.getResources().getDimensionPixelOffset(eVar.f82239a.intValue());
        } else if (iQ != 0) {
            rect.left = view.getResources().getDimensionPixelOffset(eVar.f82240c.intValue());
        }
        if (iQ == s1Var.b() - 1) {
            rect.right = view.getResources().getDimensionPixelOffset(eVar.b.intValue());
        }
    }
}
