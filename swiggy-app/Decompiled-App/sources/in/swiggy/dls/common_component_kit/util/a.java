package in.swiggy.dls.common_component_kit.util;

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.b1;
import androidx.recyclerview.widget.d1;
import androidx.recyclerview.widget.s1;

/* JADX INFO: loaded from: classes8.dex */
public final class a extends b1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f79762a;
    public int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f79763c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f79764d;

    public a(int i2, int i3) {
        int i4 = (i3 & 2) != 0 ? -1 : 1;
        boolean z = (i3 & 4) != 0;
        boolean z2 = (i3 & 8) != 0;
        this.f79762a = i2;
        this.b = i4;
        this.f79763c = z;
        this.f79764d = z2;
    }

    @Override // androidx.recyclerview.widget.b1
    public final void c(Rect rect, View view, RecyclerView recyclerView, s1 s1Var) {
        int i2;
        rect.getClass();
        view.getClass();
        s1Var.getClass();
        int iP = recyclerView.R(view).p();
        int iB = s1Var.b();
        d1 layoutManager = recyclerView.getLayoutManager();
        if (this.b == -1) {
            if (layoutManager instanceof GridLayoutManager) {
                i2 = 2;
            } else {
                i2 = (layoutManager == null || !layoutManager.p()) ? 1 : 0;
            }
            this.b = i2;
        }
        int i3 = this.b;
        int i4 = this.f79762a;
        if (i3 == 0) {
            if (iP == 0 && this.f79764d) {
                rect.left = i4;
            }
            rect.right = i4;
            return;
        }
        if (i3 == 1) {
            if (this.f79763c || iP != 0) {
                rect.top = i4;
            } else {
                rect.top = 0;
            }
            rect.bottom = 0;
            return;
        }
        if (i3 == 2 && (layoutManager instanceof GridLayoutManager)) {
            int i5 = ((GridLayoutManager) layoutManager).F;
            rect.left = i4;
            rect.top = i4;
            rect.bottom = iP / i5 == (iB / i5) - 1 ? i4 : 0;
        }
    }
}
