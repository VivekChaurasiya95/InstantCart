package in.swiggy.android.feature.listing.decorations;

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.b1;
import androidx.recyclerview.widget.d1;
import androidx.recyclerview.widget.s1;
import androidx.recyclerview.widget.v0;
import in.swiggy.android.mvvm.services.k;

/* JADX INFO: loaded from: classes6.dex */
public final class a extends b1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f49482a;
    public final int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f49483c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f49484d;

    public a(k kVar, int i2, int i3, int i4) {
        this.f49482a = 0;
        kVar.getClass();
        this.b = kVar.n(i2);
        this.f49483c = kVar.n(i3);
        this.f49484d = kVar.n(i4);
    }

    @Override // androidx.recyclerview.widget.b1
    public final void c(Rect rect, View view, RecyclerView recyclerView, s1 s1Var) {
        int i2 = this.f49482a;
        int i3 = this.f49484d;
        int i4 = this.f49483c;
        int i5 = this.b;
        rect.getClass();
        view.getClass();
        s1Var.getClass();
        switch (i2) {
            case 0:
                if (RecyclerView.Q(view) != 0) {
                    int iQ = RecyclerView.Q(view);
                    v0 adapter = recyclerView.getAdapter();
                    if (iQ != (adapter != null ? adapter.e() : 0) - 1) {
                        int i6 = i3 / 2;
                        rect.left = i6;
                        rect.right = i6;
                    } else {
                        rect.left = i3 / 2;
                        rect.right = i4;
                    }
                } else {
                    rect.left = i5;
                    rect.right = i3 / 2;
                }
                break;
            case 1:
                int iQ2 = RecyclerView.Q(view);
                d1 layoutManager = recyclerView.getLayoutManager();
                if (layoutManager instanceof GridLayoutManager) {
                    int i7 = ((GridLayoutManager) layoutManager).F;
                    int i8 = iQ2 % (i7 * 3);
                    int i9 = i8 % i7;
                    if (i8 == 0 || i8 == 1) {
                        rect.left = i5 * 2;
                        int i10 = i3 / 2;
                        rect.top = i10;
                        rect.bottom = i10;
                    } else if (i8 == 2 || i8 == 3) {
                        rect.right = i3;
                        rect.left = i3;
                        int i11 = i3 / 2;
                        rect.top = i11;
                        rect.bottom = i11;
                    } else if (i8 == 4 || i8 == 5) {
                        rect.right = i4;
                        int i12 = i3 / 2;
                        rect.top = i12;
                        rect.bottom = i12;
                    }
                    break;
                }
                break;
            default:
                int iQ3 = RecyclerView.Q(view);
                if (iQ3 != -1) {
                    if (iQ3 == 0) {
                        i4 = i5;
                    }
                    if (iQ3 != s1Var.b() - 1) {
                        i3 = 0;
                    }
                    rect.set(i4, 0, i3, 0);
                    break;
                }
                break;
        }
    }

    public /* synthetic */ a(int i2, int i3, int i4, int i5) {
        this.f49482a = i5;
        this.b = i2;
        this.f49483c = i3;
        this.f49484d = i4;
    }
}
