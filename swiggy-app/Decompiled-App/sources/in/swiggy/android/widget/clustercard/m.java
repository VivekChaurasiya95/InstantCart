package in.swiggy.android.widget.clustercard;

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.b1;
import androidx.recyclerview.widget.s1;

/* JADX INFO: loaded from: classes8.dex */
public final class m extends b1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f69468a;

    public m(int i2) {
        this.f69468a = i2;
    }

    @Override // androidx.recyclerview.widget.b1
    public final void c(Rect rect, View view, RecyclerView recyclerView, s1 s1Var) {
        rect.getClass();
        view.getClass();
        s1Var.getClass();
        int iQ = RecyclerView.Q(view);
        if (iQ == -1) {
            return;
        }
        int i2 = this.f69468a;
        rect.left = iQ == 0 ? 0 : i2 / 2;
        rect.right = i2 / 2;
    }
}
