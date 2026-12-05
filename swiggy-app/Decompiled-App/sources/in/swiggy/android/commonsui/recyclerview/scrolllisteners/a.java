package in.swiggy.android.commonsui.recyclerview.scrolllisteners;

import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.d1;
import androidx.recyclerview.widget.i1;

/* JADX INFO: loaded from: classes4.dex */
public abstract class a extends i1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f32309a;
    public final int b;

    public a(int i2, int i3) {
        this.f32309a = i2;
        this.b = i3;
    }

    @Override // androidx.recyclerview.widget.i1
    public void d(RecyclerView recyclerView, int i2, int i3) {
        int i4;
        int i5 = this.f32309a;
        if (i5 <= 0) {
            return;
        }
        d1 layoutManager = recyclerView.getLayoutManager();
        layoutManager.getClass();
        LinearLayoutManager linearLayoutManager = (LinearLayoutManager) layoutManager;
        int iB1 = linearLayoutManager.b1();
        int i6 = this.b;
        if (iB1 != i6 && iB1 % i5 == i6) {
            linearLayoutManager.D0(i6);
            return;
        }
        if (iB1 != i6 && iB1 > i5 && (i4 = iB1 % i5) > i6) {
            linearLayoutManager.D0(i4);
        } else if (iB1 == 0) {
            linearLayoutManager.t1(i5, -recyclerView.computeHorizontalScrollOffset());
        }
    }
}
