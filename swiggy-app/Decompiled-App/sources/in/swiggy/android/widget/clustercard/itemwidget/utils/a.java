package in.swiggy.android.widget.clustercard.itemwidget.utils;

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.b1;
import androidx.recyclerview.widget.d1;
import androidx.recyclerview.widget.s1;
import in.swiggy.dls.im.componentkit.b;

/* JADX INFO: loaded from: classes8.dex */
public final class a extends b1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f69424a = -1;
    public final Integer b;

    public a(Integer num) {
        this.b = num;
    }

    @Override // androidx.recyclerview.widget.b1
    public final void c(Rect rect, View view, RecyclerView recyclerView, s1 s1Var) {
        int dimensionPixelSize;
        int i2;
        rect.getClass();
        view.getClass();
        s1Var.getClass();
        int iP = recyclerView.R(view).p();
        int iB = s1Var.b();
        d1 layoutManager = recyclerView.getLayoutManager();
        int i3 = view.getResources().getConfiguration().smallestScreenWidthDp;
        Integer num = this.b;
        if (num != null) {
            dimensionPixelSize = num.intValue();
        } else {
            dimensionPixelSize = (iB >= 4 && i3 < 390) ? view.getResources().getDimensionPixelSize(b.im_ck_dimen_10dp) : view.getResources().getDimensionPixelSize(b.im_ck_dimen_12dp);
        }
        if (this.f69424a == -1) {
            if (layoutManager instanceof GridLayoutManager) {
                i2 = 2;
            } else {
                i2 = (layoutManager == null || !layoutManager.p()) ? 1 : 0;
            }
            this.f69424a = i2;
        }
        int i4 = this.f69424a;
        if (i4 == 0) {
            rect.right = dimensionPixelSize;
            return;
        }
        if (i4 == 1) {
            if (iP == 0) {
                rect.top = 0;
            } else {
                rect.top = dimensionPixelSize;
            }
            rect.bottom = 0;
            return;
        }
        if (i4 == 2 && (layoutManager instanceof GridLayoutManager)) {
            int i5 = ((GridLayoutManager) layoutManager).F;
            rect.left = dimensionPixelSize;
            rect.top = dimensionPixelSize;
            if (iP / i5 != (iB / i5) - 1) {
                dimensionPixelSize = 0;
            }
            rect.bottom = dimensionPixelSize;
        }
    }
}
