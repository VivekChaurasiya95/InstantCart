package in.swiggy.android.commonsui.utils.recyclerview;

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.b1;
import androidx.recyclerview.widget.s1;

/* JADX INFO: loaded from: classes4.dex */
public final class a extends b1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f32667a;
    public int b;

    public a(int i2) {
        this.f32667a = 2;
        this.b = i2;
    }

    @Override // androidx.recyclerview.widget.b1
    public final void c(Rect rect, View view, RecyclerView recyclerView, s1 s1Var) {
        int iQ;
        switch (this.f32667a) {
            case 0:
                int iQ2 = RecyclerView.Q(view);
                int i2 = this.b;
                rect.right = (((iQ2 % 2) + 1) * i2) / 2;
                if (iQ2 < 2) {
                    rect.top = i2;
                }
                rect.bottom = i2;
                break;
            case 1:
                rect.getClass();
                view.getClass();
                s1Var.getClass();
                if (this.b > 0 && (iQ = RecyclerView.Q(view)) != -1 && iQ == s1Var.b() - 1) {
                    rect.bottom = this.b;
                }
                break;
            default:
                rect.getClass();
                view.getClass();
                s1Var.getClass();
                if (RecyclerView.Q(view) != 0) {
                    rect.left = -this.b;
                }
                break;
        }
    }

    public /* synthetic */ a(byte b, int i2) {
        this.f32667a = i2;
    }
}
