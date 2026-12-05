package in.swiggy.dls.componentkit.combinedinventory.paymodal.adapter;

import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.b1;
import androidx.recyclerview.widget.s1;
import java.util.List;

/* JADX INFO: loaded from: classes8.dex */
public final class f extends b1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List f80264a;
    public final Rect b;

    public f(List list) {
        list.getClass();
        this.f80264a = list;
        this.b = new Rect();
    }

    @Override // androidx.recyclerview.widget.b1
    public final void e(Canvas canvas, RecyclerView recyclerView, s1 s1Var) {
        canvas.getClass();
        s1Var.getClass();
        int childCount = recyclerView.getChildCount();
        for (int i2 = 1; i2 < childCount; i2++) {
            View childAt = recyclerView.getChildAt(i2);
            Rect rect = this.b;
            RecyclerView.T(rect, childAt);
            for (Drawable drawable : this.f80264a) {
                if (drawable != null) {
                    int height = (childAt.getHeight() - drawable.getIntrinsicHeight()) / 2;
                    int intrinsicHeight = drawable.getIntrinsicHeight() + height;
                    int intrinsicWidth = rect.left - (drawable.getIntrinsicWidth() / 2);
                    drawable.setBounds(intrinsicWidth, height, drawable.getIntrinsicWidth() + intrinsicWidth, intrinsicHeight);
                    drawable.draw(canvas);
                }
            }
        }
    }
}
