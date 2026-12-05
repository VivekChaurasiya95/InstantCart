package in.swiggy.dls.componentkit.util;

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.b1;
import androidx.recyclerview.widget.d1;
import androidx.recyclerview.widget.s1;

/* JADX INFO: loaded from: classes8.dex */
public final class c extends b1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f82236a;
    public int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f82237c;

    public c(int i2, byte b, int i3) {
        this.f82236a = i3;
        switch (i3) {
            case 2:
                this.b = -1;
                this.f82237c = i2;
                break;
            default:
                this.b = i2;
                this.f82237c = 1;
                break;
        }
    }

    @Override // androidx.recyclerview.widget.b1
    public final void c(Rect rect, View view, RecyclerView recyclerView, s1 s1Var) {
        switch (this.f82236a) {
            case 0:
                int i2 = this.b;
                rect.getClass();
                view.getClass();
                s1Var.getClass();
                d1 layoutManager = recyclerView.getLayoutManager();
                GridLayoutManager gridLayoutManager = layoutManager instanceof GridLayoutManager ? (GridLayoutManager) layoutManager : null;
                Integer numValueOf = gridLayoutManager != null ? Integer.valueOf(gridLayoutManager.F) : null;
                int iQ = RecyclerView.Q(view);
                int iIntValue = iQ % (numValueOf != null ? numValueOf.intValue() : 2);
                rect.left = (iIntValue * i2) / (numValueOf != null ? numValueOf.intValue() : 2);
                rect.right = i2 - (((iIntValue + 1) * i2) / (numValueOf != null ? numValueOf.intValue() : 2));
                if (iQ > 1) {
                    rect.top = this.f82237c;
                }
                break;
            case 1:
                rect.getClass();
                view.getClass();
                s1Var.getClass();
                int iP = recyclerView.R(view).p();
                int iB = s1Var.b();
                d1 layoutManager2 = recyclerView.getLayoutManager();
                int i3 = this.b;
                if (this.f82237c == -1) {
                    this.f82237c = layoutManager2 instanceof GridLayoutManager ? 2 : (layoutManager2 == null || !layoutManager2.p()) ? 1 : 0;
                }
                int i4 = this.f82237c;
                if (i4 == 0) {
                    if (iP == 0) {
                        rect.left = i3;
                    }
                    rect.right = i3;
                } else if (i4 == 1) {
                    rect.top = i3;
                    rect.bottom = 0;
                } else if (i4 == 2 && (layoutManager2 instanceof GridLayoutManager)) {
                    int i5 = ((GridLayoutManager) layoutManager2).F;
                    rect.left = i3;
                    rect.top = i3;
                    rect.bottom = iP / i5 == (iB / i5) - 1 ? i3 : 0;
                }
                break;
            default:
                rect.getClass();
                view.getClass();
                s1Var.getClass();
                int iP2 = recyclerView.R(view).p();
                int iB2 = s1Var.b();
                d1 layoutManager3 = recyclerView.getLayoutManager();
                if (this.b == -1) {
                    this.b = layoutManager3 instanceof GridLayoutManager ? 2 : (layoutManager3 == null || !layoutManager3.p()) ? 1 : 0;
                }
                int i6 = this.b;
                if (i6 == 0) {
                    if (iP2 == 0) {
                        rect.left = 1;
                    }
                    rect.right = 1;
                } else if (i6 == 1) {
                    rect.top = 1;
                    rect.bottom = iP2 == iB2 - 1 ? this.f82237c : 0;
                } else if (i6 == 2 && (layoutManager3 instanceof GridLayoutManager)) {
                    int i7 = ((GridLayoutManager) layoutManager3).F;
                    rect.left = 1;
                    rect.top = 1;
                    rect.bottom = iP2 / i7 == (iB2 / i7) - 1 ? 1 : 0;
                }
                break;
        }
    }

    public c(int i2, int i3) {
        this.f82236a = 0;
        this.b = i2;
        this.f82237c = i3;
    }
}
