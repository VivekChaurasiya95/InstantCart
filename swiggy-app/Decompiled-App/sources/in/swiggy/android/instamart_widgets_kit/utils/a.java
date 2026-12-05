package in.swiggy.android.instamart_widgets_kit.utils;

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.b1;
import androidx.recyclerview.widget.s1;

/* JADX INFO: loaded from: classes6.dex */
public final class a extends b1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final b f55052a;

    public a(b bVar) {
        bVar.getClass();
        this.f55052a = bVar;
    }

    @Override // androidx.recyclerview.widget.b1
    public final void c(Rect rect, View view, RecyclerView recyclerView, s1 s1Var) {
        rect.getClass();
        view.getClass();
        s1Var.getClass();
        int iQ = RecyclerView.Q(view);
        b bVar = this.f55052a;
        if (iQ == 0) {
            Integer num = bVar.f55053a;
            rect.left = view.getResources().getDimensionPixelOffset(bVar.f55053a.intValue());
        } else if (RecyclerView.Q(view) != 0) {
            Integer num2 = bVar.f55054c;
            rect.left = view.getResources().getDimensionPixelOffset(bVar.f55054c.intValue());
        }
        if (RecyclerView.Q(view) == s1Var.b() - 1) {
            Integer num3 = bVar.b;
            rect.right = view.getResources().getDimensionPixelOffset(bVar.b.intValue());
        }
    }
}
