package in.swiggy.android.food.feature.offers.bottomsheet.viewmodel;

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.b1;
import androidx.recyclerview.widget.s1;

/* JADX INFO: loaded from: classes6.dex */
public final class a extends b1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f50802a;
    public final int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f50803c;

    public a(int i2, int i3, int i4) {
        this.f50802a = i2;
        this.b = i3;
        this.f50803c = i4;
    }

    @Override // androidx.recyclerview.widget.b1
    public final void c(Rect rect, View view, RecyclerView recyclerView, s1 s1Var) {
        rect.getClass();
        view.getClass();
        s1Var.getClass();
        if (RecyclerView.Q(view) >= this.f50802a) {
            rect.top = this.b;
        } else {
            rect.top = this.f50803c;
        }
    }
}
