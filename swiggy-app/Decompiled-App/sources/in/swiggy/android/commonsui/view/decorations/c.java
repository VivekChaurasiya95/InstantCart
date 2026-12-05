package in.swiggy.android.commonsui.view.decorations;

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.b1;
import androidx.recyclerview.widget.s1;
import androidx.recyclerview.widget.v0;
import androidx.work.impl.model.p;
import in.swiggy.android.commonsui.ui.g;
import in.swiggy.android.mvvm.services.k;

/* JADX INFO: loaded from: classes4.dex */
public final class c extends b1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final HorizontalListMarginDecoration$MarginStrategy f32785a;
    public final int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f32786c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f32787d;

    public c(k kVar, HorizontalListMarginDecoration$MarginStrategy horizontalListMarginDecoration$MarginStrategy, int i2) {
        int i3 = g.dimen_0dp;
        kVar.getClass();
        horizontalListMarginDecoration$MarginStrategy.getClass();
        this.f32785a = horizontalListMarginDecoration$MarginStrategy;
        this.b = kVar.n(i3);
        this.f32786c = kVar.n(i3);
        this.f32787d = kVar.n(i2);
    }

    @Override // androidx.recyclerview.widget.b1
    public final void c(Rect rect, View view, RecyclerView recyclerView, s1 s1Var) {
        rect.getClass();
        view.getClass();
        s1Var.getClass();
        int i2 = b.f32784a[this.f32785a.ordinal()];
        if (i2 == 1) {
            int iQ = RecyclerView.Q(view);
            v0 adapter = recyclerView.getAdapter();
            int iE = (adapter != null ? adapter.e() : 0) - 1;
            int i3 = this.b;
            if (iQ == iE) {
                rect.left = i3;
                rect.right = this.f32786c;
                return;
            } else {
                rect.left = i3;
                rect.right = 0;
                return;
            }
        }
        if (i2 != 2) {
            p.j();
            return;
        }
        int iQ2 = RecyclerView.Q(view);
        v0 adapter2 = recyclerView.getAdapter();
        int iE2 = (adapter2 != null ? adapter2.e() : 0) - 1;
        int i4 = this.f32787d;
        if (iQ2 == iE2) {
            rect.left = i4 / 2;
            rect.right = 0;
        } else if (RecyclerView.Q(view) == 0) {
            rect.left = 0;
            rect.right = i4 / 2;
        } else {
            int i5 = i4 / 2;
            rect.left = i5;
            rect.right = i5;
        }
    }
}
