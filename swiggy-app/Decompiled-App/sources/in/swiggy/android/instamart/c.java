package in.swiggy.android.instamart;

import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.b1;
import androidx.recyclerview.widget.s1;
import com.google.android.flexbox.FlexboxLayoutManager;

/* JADX INFO: loaded from: classes6.dex */
public final class c extends b1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f53410a;

    public c(int i2) {
        this.f53410a = i2;
    }

    @Override // androidx.recyclerview.widget.b1
    public final void c(Rect rect, View view, RecyclerView recyclerView, s1 s1Var) {
        int i2;
        rect.getClass();
        view.getClass();
        s1Var.getClass();
        if (RecyclerView.Q(view) < 0) {
            return;
        }
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if ((layoutParams instanceof FlexboxLayoutManager.LayoutParams ? (FlexboxLayoutManager.LayoutParams) layoutParams : null) == null || (i2 = this.f53410a) <= 0) {
            return;
        }
        rect.bottom = i2;
    }
}
