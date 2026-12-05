package in.swiggy.android.mxn.instamart.pdp;

import android.graphics.Canvas;
import android.view.View;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.b1;
import androidx.recyclerview.widget.d1;
import androidx.recyclerview.widget.s1;

/* JADX INFO: loaded from: classes6.dex */
public final class b extends b1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f59932a;
    public final float b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f59933c = 0.19999999f;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f59934d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final float f59935e;

    public b(int i2, int i3, boolean z) {
        this.f59932a = i3;
        this.b = i2 / 2.0f;
        this.f59934d = i3 * 6;
        this.f59935e = z ? 32.0f : 8.0f;
    }

    @Override // androidx.recyclerview.widget.b1
    public final void d(Canvas canvas, RecyclerView recyclerView, s1 s1Var) {
        canvas.getClass();
        s1Var.getClass();
        f(recyclerView);
    }

    public final void f(RecyclerView recyclerView) {
        d1 layoutManager = recyclerView.getLayoutManager();
        if ((layoutManager instanceof LinearLayoutManager ? (LinearLayoutManager) layoutManager : null) == null) {
            return;
        }
        int childCount = recyclerView.getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            View childAt = recyclerView.getChildAt(i2);
            if (childAt != null) {
                float width = (childAt.getWidth() / 2.0f) + childAt.getLeft();
                float f2 = this.b;
                float fAbs = Math.abs(width - f2);
                float width2 = recyclerView.getWidth() / 3.0f;
                float f3 = 0.8f;
                if (fAbs <= width2) {
                    float f4 = 1.0f - (1.0f - (fAbs / width2));
                    f3 = 0.8f + (this.f59933c * (1.0f - (f4 * f4)));
                }
                float f5 = this.f59932a;
                float f6 = (1.0f - f3) * f5;
                if (f2 >= width) {
                    f6 = f6 > 25.0f ? -(25.0f - (f6 % 25.0f)) : -f6;
                } else if (f6 > 25.0f) {
                    f6 = 25.0f - (f6 % 25.0f);
                }
                childAt.setTranslationX(f6);
                childAt.setScaleX(f3);
                childAt.setScaleY(f3);
                childAt.setTranslationY(fAbs / this.f59935e);
                childAt.setAlpha(fAbs > f5 ? 1.0f - (fAbs / this.f59934d) : 1.0f);
            }
        }
    }
}
