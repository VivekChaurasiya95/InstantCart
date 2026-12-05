package in.swiggy.android.mxn.bindingadapters;

import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import androidx.recyclerview.widget.b1;
import androidx.recyclerview.widget.d1;
import androidx.recyclerview.widget.d2;
import androidx.recyclerview.widget.h2;
import androidx.recyclerview.widget.s1;

/* JADX INFO: loaded from: classes6.dex */
public final class e0 extends b1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f58314a;
    public final int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f58315c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f58316d;

    public e0(int i2, int i3, int i4, int i5) {
        this.f58314a = i4;
        this.b = i5;
        this.f58315c = i2 / 2;
        this.f58316d = i3 / 2;
    }

    @Override // androidx.recyclerview.widget.b1
    public final void c(Rect rect, View view, RecyclerView recyclerView, s1 s1Var) {
        rect.getClass();
        view.getClass();
        s1Var.getClass();
        int iQ = RecyclerView.Q(view);
        d1 layoutManager = recyclerView.getLayoutManager();
        layoutManager.getClass();
        StaggeredGridLayoutManager staggeredGridLayoutManager = (StaggeredGridLayoutManager) layoutManager;
        int i2 = staggeredGridLayoutManager.p;
        int iQ2 = staggeredGridLayoutManager.Q();
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        layoutParams.getClass();
        h2 h2Var = ((d2) layoutParams).f11431e;
        int i3 = h2Var == null ? -1 : h2Var.f11469e;
        int i4 = staggeredGridLayoutManager.t;
        int i5 = this.f58315c;
        int i6 = this.b;
        int i7 = this.f58316d;
        int i8 = this.f58314a;
        if (i4 == 1) {
            if (i3 == 0) {
                rect.left = i8;
                rect.right = i7;
            } else if (i3 == i2 - 1) {
                rect.left = i7;
                rect.right = i8;
            } else {
                rect.left = i7;
                rect.right = i7;
            }
            if (iQ < i2) {
                rect.top = i6;
            } else {
                rect.top = i5;
            }
            if (iQ > (iQ2 - i2) - 1) {
                rect.bottom = i6;
                return;
            } else {
                rect.bottom = i5;
                return;
            }
        }
        if (i3 == 0) {
            rect.top = i6;
            rect.bottom = i5;
        } else if (i3 == i2 - 1) {
            rect.top = i5;
            rect.bottom = i6;
        } else {
            rect.top = i5;
            rect.bottom = i5;
        }
        if (iQ < i2) {
            rect.left = i8;
        } else {
            rect.left = i7;
        }
        if (iQ > (iQ2 - i2) - 1) {
            rect.right = i8;
        } else {
            rect.right = i7;
        }
    }
}
