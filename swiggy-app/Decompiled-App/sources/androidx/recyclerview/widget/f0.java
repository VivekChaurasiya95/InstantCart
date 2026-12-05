package androidx.recyclerview.widget;

import android.view.View;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class f0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f11443a;
    public int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f11444c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f11445d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f11446e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f11447f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f11448g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f11449h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f11450i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f11451j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public List f11452k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f11453l;

    public final void a(View view) {
        int iA;
        int size = this.f11452k.size();
        View view2 = null;
        int i2 = Integer.MAX_VALUE;
        for (int i3 = 0; i3 < size; i3++) {
            View view3 = ((w1) this.f11452k.get(i3)).f11577a;
            e1 e1Var = (e1) view3.getLayoutParams();
            if (view3 != view && !e1Var.c() && (iA = (e1Var.a() - this.f11445d) * this.f11446e) >= 0 && iA < i2) {
                view2 = view3;
                if (iA == 0) {
                    break;
                } else {
                    i2 = iA;
                }
            }
        }
        if (view2 == null) {
            this.f11445d = -1;
        } else {
            this.f11445d = ((e1) view2.getLayoutParams()).a();
        }
    }

    public final View b(l1 l1Var) {
        List list = this.f11452k;
        if (list == null) {
            View viewD = l1Var.d(this.f11445d);
            this.f11445d += this.f11446e;
            return viewD;
        }
        int size = list.size();
        for (int i2 = 0; i2 < size; i2++) {
            View view = ((w1) this.f11452k.get(i2)).f11577a;
            e1 e1Var = (e1) view.getLayoutParams();
            if (!e1Var.c() && this.f11445d == e1Var.a()) {
                a(view);
                return view;
            }
        }
        return null;
    }
}
