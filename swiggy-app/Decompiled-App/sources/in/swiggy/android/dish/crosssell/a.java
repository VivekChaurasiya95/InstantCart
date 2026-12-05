package in.swiggy.android.dish.crosssell;

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.b1;
import androidx.recyclerview.widget.s1;

/* JADX INFO: loaded from: classes6.dex */
public final class a extends b1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f43353a;
    public final int b;

    public a(int i2, int i3) {
        this.f43353a = i2;
        this.b = i3;
    }

    @Override // androidx.recyclerview.widget.b1
    public final void c(Rect rect, View view, RecyclerView recyclerView, s1 s1Var) {
        rect.getClass();
        view.getClass();
        s1Var.getClass();
        int iQ = RecyclerView.Q(view);
        if (iQ == -1) {
            return;
        }
        int i2 = this.f43353a;
        rect.left = i2;
        rect.bottom = this.b;
        if (iQ != s1Var.b() - 1) {
            i2 = 0;
        }
        rect.right = i2;
    }
}
