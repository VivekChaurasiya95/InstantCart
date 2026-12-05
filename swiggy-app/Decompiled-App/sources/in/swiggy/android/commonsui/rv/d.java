package in.swiggy.android.commonsui.rv;

import android.content.res.Resources;
import android.graphics.Rect;
import android.util.TypedValue;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.b1;
import androidx.recyclerview.widget.s1;

/* JADX INFO: loaded from: classes4.dex */
public final class d extends b1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f32345a;
    public final float b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f32346c;

    public d(float f2, float f3, float f4) {
        this.f32345a = f2;
        this.b = f3;
        this.f32346c = f4;
    }

    @Override // androidx.recyclerview.widget.b1
    public final void c(Rect rect, View view, RecyclerView recyclerView, s1 s1Var) {
        rect.getClass();
        view.getClass();
        s1Var.getClass();
        int iQ = RecyclerView.Q(view);
        if (iQ == -1 || s1Var.b() <= 0) {
            return;
        }
        Resources resources = recyclerView.getResources();
        resources.getClass();
        int iB = kotlin.math.c.b(TypedValue.applyDimension(1, this.f32345a, resources.getDisplayMetrics()));
        int iB2 = kotlin.math.c.b(TypedValue.applyDimension(1, this.b, resources.getDisplayMetrics()));
        int iB3 = kotlin.math.c.b(TypedValue.applyDimension(1, this.f32346c, resources.getDisplayMetrics()));
        if (iQ == 0) {
            rect.left = iB;
        }
        if (iQ > 0) {
            rect.left = iB3;
        }
        if (iQ == s1Var.b() - 1) {
            rect.right = iB2;
        }
    }
}
