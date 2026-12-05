package androidx.recyclerview.widget;

import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.view.View;
import android.view.ViewPropertyAnimator;
import java.util.ArrayList;
import java.util.List;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes.dex */
public final class m extends z1 {
    public static TimeInterpolator s;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final ArrayList f11512h = new ArrayList();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final ArrayList f11513i = new ArrayList();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final ArrayList f11514j = new ArrayList();

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final ArrayList f11515k = new ArrayList();

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final ArrayList f11516l = new ArrayList();

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final ArrayList f11517m = new ArrayList();
    public final ArrayList n = new ArrayList();
    public final ArrayList o = new ArrayList();
    public final ArrayList p = new ArrayList();
    public final ArrayList q = new ArrayList();
    public final ArrayList r = new ArrayList();

    @Override // androidx.recyclerview.widget.a1
    public final boolean b(w1 w1Var, List list) {
        return !list.isEmpty() || super.b(w1Var, list);
    }

    @Override // androidx.recyclerview.widget.a1
    public final void e(w1 w1Var) {
        View view = w1Var.f11577a;
        view.animate().cancel();
        ArrayList arrayList = this.f11514j;
        int size = arrayList.size();
        while (true) {
            size--;
            if (size < 0) {
                break;
            }
            if (((l) arrayList.get(size)).f11501a == w1Var) {
                view.setTranslationY(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                view.setTranslationX(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                c(w1Var);
                arrayList.remove(size);
            }
        }
        o(this.f11515k, w1Var);
        if (this.f11512h.remove(w1Var)) {
            view.setAlpha(1.0f);
            c(w1Var);
        }
        if (this.f11513i.remove(w1Var)) {
            view.setAlpha(1.0f);
            c(w1Var);
        }
        ArrayList arrayList2 = this.n;
        for (int size2 = arrayList2.size() - 1; size2 >= 0; size2--) {
            ArrayList arrayList3 = (ArrayList) arrayList2.get(size2);
            o(arrayList3, w1Var);
            if (arrayList3.isEmpty()) {
                arrayList2.remove(size2);
            }
        }
        ArrayList arrayList4 = this.f11517m;
        for (int size3 = arrayList4.size() - 1; size3 >= 0; size3--) {
            ArrayList arrayList5 = (ArrayList) arrayList4.get(size3);
            for (int size4 = arrayList5.size() - 1; size4 >= 0; size4--) {
                if (((l) arrayList5.get(size4)).f11501a == w1Var) {
                    view.setTranslationY(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                    view.setTranslationX(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                    c(w1Var);
                    arrayList5.remove(size4);
                    if (!arrayList5.isEmpty()) {
                        break;
                    }
                    arrayList4.remove(size3);
                    break;
                }
            }
        }
        ArrayList arrayList6 = this.f11516l;
        for (int size5 = arrayList6.size() - 1; size5 >= 0; size5--) {
            ArrayList arrayList7 = (ArrayList) arrayList6.get(size5);
            if (arrayList7.remove(w1Var)) {
                view.setAlpha(1.0f);
                c(w1Var);
                if (arrayList7.isEmpty()) {
                    arrayList6.remove(size5);
                }
            }
        }
        this.q.remove(w1Var);
        this.o.remove(w1Var);
        this.r.remove(w1Var);
        this.p.remove(w1Var);
        n();
    }

    @Override // androidx.recyclerview.widget.a1
    public final void f() {
        ArrayList arrayList = this.f11514j;
        int size = arrayList.size();
        while (true) {
            size--;
            if (size < 0) {
                break;
            }
            l lVar = (l) arrayList.get(size);
            View view = lVar.f11501a.f11577a;
            view.setTranslationY(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
            view.setTranslationX(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
            c(lVar.f11501a);
            arrayList.remove(size);
        }
        ArrayList arrayList2 = this.f11512h;
        for (int size2 = arrayList2.size() - 1; size2 >= 0; size2--) {
            c((w1) arrayList2.get(size2));
            arrayList2.remove(size2);
        }
        ArrayList arrayList3 = this.f11513i;
        int size3 = arrayList3.size();
        while (true) {
            size3--;
            if (size3 < 0) {
                break;
            }
            w1 w1Var = (w1) arrayList3.get(size3);
            w1Var.f11577a.setAlpha(1.0f);
            c(w1Var);
            arrayList3.remove(size3);
        }
        ArrayList arrayList4 = this.f11515k;
        for (int size4 = arrayList4.size() - 1; size4 >= 0; size4--) {
            k kVar = (k) arrayList4.get(size4);
            w1 w1Var2 = kVar.f11490a;
            if (w1Var2 != null) {
                p(kVar, w1Var2);
            }
            w1 w1Var3 = kVar.b;
            if (w1Var3 != null) {
                p(kVar, w1Var3);
            }
        }
        arrayList4.clear();
        if (g()) {
            ArrayList arrayList5 = this.f11517m;
            for (int size5 = arrayList5.size() - 1; size5 >= 0; size5--) {
                ArrayList arrayList6 = (ArrayList) arrayList5.get(size5);
                for (int size6 = arrayList6.size() - 1; size6 >= 0; size6--) {
                    l lVar2 = (l) arrayList6.get(size6);
                    View view2 = lVar2.f11501a.f11577a;
                    view2.setTranslationY(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                    view2.setTranslationX(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                    c(lVar2.f11501a);
                    arrayList6.remove(size6);
                    if (arrayList6.isEmpty()) {
                        arrayList5.remove(arrayList6);
                    }
                }
            }
            ArrayList arrayList7 = this.f11516l;
            for (int size7 = arrayList7.size() - 1; size7 >= 0; size7--) {
                ArrayList arrayList8 = (ArrayList) arrayList7.get(size7);
                for (int size8 = arrayList8.size() - 1; size8 >= 0; size8--) {
                    w1 w1Var4 = (w1) arrayList8.get(size8);
                    w1Var4.f11577a.setAlpha(1.0f);
                    c(w1Var4);
                    arrayList8.remove(size8);
                    if (arrayList8.isEmpty()) {
                        arrayList7.remove(arrayList8);
                    }
                }
            }
            ArrayList arrayList9 = this.n;
            for (int size9 = arrayList9.size() - 1; size9 >= 0; size9--) {
                ArrayList arrayList10 = (ArrayList) arrayList9.get(size9);
                for (int size10 = arrayList10.size() - 1; size10 >= 0; size10--) {
                    k kVar2 = (k) arrayList10.get(size10);
                    w1 w1Var5 = kVar2.f11490a;
                    if (w1Var5 != null) {
                        p(kVar2, w1Var5);
                    }
                    w1 w1Var6 = kVar2.b;
                    if (w1Var6 != null) {
                        p(kVar2, w1Var6);
                    }
                    if (arrayList10.isEmpty()) {
                        arrayList9.remove(arrayList10);
                    }
                }
            }
            m(this.q);
            m(this.p);
            m(this.o);
            m(this.r);
            d();
        }
    }

    @Override // androidx.recyclerview.widget.a1
    public final boolean g() {
        return (this.f11513i.isEmpty() && this.f11515k.isEmpty() && this.f11514j.isEmpty() && this.f11512h.isEmpty() && this.p.isEmpty() && this.q.isEmpty() && this.o.isEmpty() && this.r.isEmpty() && this.f11517m.isEmpty() && this.f11516l.isEmpty() && this.n.isEmpty()) ? false : true;
    }

    @Override // androidx.recyclerview.widget.a1
    public final void h() {
        ArrayList<w1> arrayList = this.f11512h;
        boolean zIsEmpty = arrayList.isEmpty();
        ArrayList arrayList2 = this.f11514j;
        boolean zIsEmpty2 = arrayList2.isEmpty();
        ArrayList arrayList3 = this.f11515k;
        boolean zIsEmpty3 = arrayList3.isEmpty();
        ArrayList arrayList4 = this.f11513i;
        boolean zIsEmpty4 = arrayList4.isEmpty();
        if (zIsEmpty && zIsEmpty2 && zIsEmpty4 && zIsEmpty3) {
            return;
        }
        for (w1 w1Var : arrayList) {
            View view = w1Var.f11577a;
            ViewPropertyAnimator viewPropertyAnimatorAnimate = view.animate();
            this.q.add(w1Var);
            viewPropertyAnimatorAnimate.setDuration(this.f11382d).alpha(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO).setListener(new h(this, w1Var, viewPropertyAnimatorAnimate, view)).start();
        }
        arrayList.clear();
        int i2 = 0;
        if (!zIsEmpty2) {
            ArrayList arrayList5 = new ArrayList();
            arrayList5.addAll(arrayList2);
            this.f11517m.add(arrayList5);
            arrayList2.clear();
            g gVar = new g(i2, this, arrayList5);
            if (zIsEmpty) {
                gVar.run();
            } else {
                View view2 = ((l) arrayList5.get(0)).f11501a.f11577a;
                long j2 = this.f11382d;
                WeakHashMap weakHashMap = androidx.core.view.x0.f10008a;
                view2.postOnAnimationDelayed(gVar, j2);
            }
        }
        if (!zIsEmpty3) {
            ArrayList arrayList6 = new ArrayList();
            arrayList6.addAll(arrayList3);
            this.n.add(arrayList6);
            arrayList3.clear();
            g gVar2 = new g(1, this, arrayList6);
            if (zIsEmpty) {
                gVar2.run();
            } else {
                View view3 = ((k) arrayList6.get(0)).f11490a.f11577a;
                long j3 = this.f11382d;
                WeakHashMap weakHashMap2 = androidx.core.view.x0.f10008a;
                view3.postOnAnimationDelayed(gVar2, j3);
            }
        }
        if (zIsEmpty4) {
            return;
        }
        ArrayList arrayList7 = new ArrayList();
        arrayList7.addAll(arrayList4);
        this.f11516l.add(arrayList7);
        arrayList4.clear();
        g gVar3 = new g(2, this, arrayList7);
        if (zIsEmpty && zIsEmpty2 && zIsEmpty3) {
            gVar3.run();
            return;
        }
        long jMax = Math.max(!zIsEmpty2 ? this.f11383e : 0L, zIsEmpty3 ? 0L : this.f11384f) + (!zIsEmpty ? this.f11382d : 0L);
        View view4 = ((w1) arrayList7.get(0)).f11577a;
        WeakHashMap weakHashMap3 = androidx.core.view.x0.f10008a;
        view4.postOnAnimationDelayed(gVar3, jMax);
    }

    @Override // androidx.recyclerview.widget.z1
    public final void i(w1 w1Var) {
        q(w1Var);
        w1Var.f11577a.setAlpha(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
        this.f11513i.add(w1Var);
    }

    @Override // androidx.recyclerview.widget.z1
    public final boolean j(w1 w1Var, w1 w1Var2, int i2, int i3, int i4, int i5) {
        if (w1Var == w1Var2) {
            return k(w1Var, i2, i3, i4, i5);
        }
        View view = w1Var.f11577a;
        float translationX = view.getTranslationX();
        float translationY = view.getTranslationY();
        float alpha = view.getAlpha();
        q(w1Var);
        view.setTranslationX(translationX);
        view.setTranslationY(translationY);
        view.setAlpha(alpha);
        View view2 = w1Var2.f11577a;
        q(w1Var2);
        view2.setTranslationX(-((int) ((i4 - i2) - translationX)));
        view2.setTranslationY(-((int) ((i5 - i3) - translationY)));
        view2.setAlpha(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
        this.f11515k.add(new k(w1Var, w1Var2, i2, i3, i4, i5));
        return true;
    }

    @Override // androidx.recyclerview.widget.z1
    public final boolean k(w1 w1Var, int i2, int i3, int i4, int i5) {
        View view = w1Var.f11577a;
        int translationX = i2 + ((int) view.getTranslationX());
        int translationY = i3 + ((int) w1Var.f11577a.getTranslationY());
        q(w1Var);
        int i6 = i4 - translationX;
        int i7 = i5 - translationY;
        if (i6 == 0 && i7 == 0) {
            c(w1Var);
            return false;
        }
        if (i6 != 0) {
            view.setTranslationX(-i6);
        }
        if (i7 != 0) {
            view.setTranslationY(-i7);
        }
        this.f11514j.add(new l(w1Var, translationX, translationY, i4, i5));
        return true;
    }

    @Override // androidx.recyclerview.widget.z1
    public final void l(w1 w1Var) {
        q(w1Var);
        this.f11512h.add(w1Var);
    }

    public final void m(ArrayList arrayList) {
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            ((w1) arrayList.get(size)).f11577a.animate().cancel();
        }
    }

    public final void n() {
        if (g()) {
            return;
        }
        d();
    }

    public final void o(ArrayList arrayList, w1 w1Var) {
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            k kVar = (k) arrayList.get(size);
            if (p(kVar, w1Var) && kVar.f11490a == null && kVar.b == null) {
                arrayList.remove(kVar);
            }
        }
    }

    public final boolean p(k kVar, w1 w1Var) {
        if (kVar.b == w1Var) {
            kVar.b = null;
        } else {
            if (kVar.f11490a != w1Var) {
                return false;
            }
            kVar.f11490a = null;
        }
        View view = w1Var.f11577a;
        View view2 = w1Var.f11577a;
        view.setAlpha(1.0f);
        view2.setTranslationX(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
        view2.setTranslationY(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
        c(w1Var);
        return true;
    }

    public final void q(w1 w1Var) {
        if (s == null) {
            s = new ValueAnimator().getInterpolator();
        }
        w1Var.f11577a.animate().setInterpolator(s);
        e(w1Var);
    }
}
