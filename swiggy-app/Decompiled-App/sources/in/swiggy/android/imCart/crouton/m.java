package in.swiggy.android.imCart.crouton;

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.b1;
import androidx.recyclerview.widget.s1;

/* JADX INFO: loaded from: classes6.dex */
public final class m extends b1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f52157a;
    public final boolean b;

    public m(int i2, boolean z) {
        this.f52157a = i2;
        this.b = z;
    }

    @Override // androidx.recyclerview.widget.b1
    public final void c(Rect rect, View view, RecyclerView recyclerView, s1 s1Var) {
        rect.getClass();
        view.getClass();
        s1Var.getClass();
        if (RecyclerView.Q(view) != 0) {
            boolean z = this.b;
            int i2 = this.f52157a;
            if (z) {
                rect.top = i2;
            } else {
                rect.left = i2;
            }
        }
    }
}
