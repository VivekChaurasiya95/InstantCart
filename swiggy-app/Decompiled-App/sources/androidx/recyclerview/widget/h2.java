package androidx.recyclerview.widget;

import android.view.View;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes3.dex */
public final class h2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayList f11466a = new ArrayList();
    public int b = Integer.MIN_VALUE;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f11467c = Integer.MIN_VALUE;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f11468d = 0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f11469e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ StaggeredGridLayoutManager f11470f;

    public h2(StaggeredGridLayoutManager staggeredGridLayoutManager, int i2) {
        this.f11470f = staggeredGridLayoutManager;
        this.f11469e = i2;
    }

    public final void a() {
        View view = (View) androidx.camera.camera2.internal.l.g(1, this.f11466a);
        d2 d2Var = (d2) view.getLayoutParams();
        this.f11467c = this.f11470f.r.d(view);
        d2Var.getClass();
    }

    public final void b() {
        this.f11466a.clear();
        this.b = Integer.MIN_VALUE;
        this.f11467c = Integer.MIN_VALUE;
        this.f11468d = 0;
    }

    public final int c() {
        boolean z = this.f11470f.w;
        ArrayList arrayList = this.f11466a;
        return z ? e(arrayList.size() - 1, -1) : e(0, arrayList.size());
    }

    public final int d() {
        boolean z = this.f11470f.w;
        ArrayList arrayList = this.f11466a;
        return z ? e(0, arrayList.size()) : e(arrayList.size() - 1, -1);
    }

    public final int e(int i2, int i3) {
        StaggeredGridLayoutManager staggeredGridLayoutManager = this.f11470f;
        int iM = staggeredGridLayoutManager.r.m();
        int i4 = staggeredGridLayoutManager.r.i();
        int i5 = i3 > i2 ? 1 : -1;
        while (i2 != i3) {
            View view = (View) this.f11466a.get(i2);
            int iG = staggeredGridLayoutManager.r.g(view);
            int iD = staggeredGridLayoutManager.r.d(view);
            boolean z = iG <= i4;
            boolean z2 = iD >= iM;
            if (z && z2 && (iG < iM || iD > i4)) {
                return ((e1) view.getLayoutParams()).a();
            }
            i2 += i5;
        }
        return -1;
    }

    public final int f(int i2) {
        int i3 = this.f11467c;
        if (i3 != Integer.MIN_VALUE) {
            return i3;
        }
        if (this.f11466a.size() == 0) {
            return i2;
        }
        a();
        return this.f11467c;
    }

    public final View g(int i2, int i3) {
        StaggeredGridLayoutManager staggeredGridLayoutManager = this.f11470f;
        View view = null;
        ArrayList arrayList = this.f11466a;
        if (i3 != -1) {
            int size = arrayList.size() - 1;
            while (size >= 0) {
                View view2 = (View) arrayList.get(size);
                if ((staggeredGridLayoutManager.w && d1.S(view2) >= i2) || ((!staggeredGridLayoutManager.w && d1.S(view2) <= i2) || !view2.hasFocusable())) {
                    break;
                }
                size--;
                view = view2;
            }
            return view;
        }
        int size2 = arrayList.size();
        int i4 = 0;
        while (i4 < size2) {
            View view3 = (View) arrayList.get(i4);
            if ((staggeredGridLayoutManager.w && d1.S(view3) <= i2) || ((!staggeredGridLayoutManager.w && d1.S(view3) >= i2) || !view3.hasFocusable())) {
                break;
            }
            i4++;
            view = view3;
        }
        return view;
    }

    public final int h(int i2) {
        int i3 = this.b;
        if (i3 != Integer.MIN_VALUE) {
            return i3;
        }
        ArrayList arrayList = this.f11466a;
        if (arrayList.size() == 0) {
            return i2;
        }
        View view = (View) arrayList.get(0);
        d2 d2Var = (d2) view.getLayoutParams();
        this.b = this.f11470f.r.g(view);
        d2Var.getClass();
        return this.b;
    }
}
