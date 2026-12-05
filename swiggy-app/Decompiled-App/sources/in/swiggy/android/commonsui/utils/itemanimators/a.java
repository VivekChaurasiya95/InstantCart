package in.swiggy.android.commonsui.utils.itemanimators;

import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.view.View;
import androidx.core.view.f1;
import androidx.core.view.x0;
import androidx.recyclerview.widget.w1;
import androidx.recyclerview.widget.z1;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes4.dex */
public final class a extends z1 {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final ArrayList f32612h = new ArrayList();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final ArrayList f32613i = new ArrayList();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final ArrayList f32614j = new ArrayList();

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final ArrayList f32615k = new ArrayList();

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final ArrayList f32616l = new ArrayList();

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final ArrayList f32617m = new ArrayList();
    public final ArrayList n = new ArrayList();
    public final ArrayList o = new ArrayList();
    public final ArrayList p = new ArrayList();
    public final ArrayList q = new ArrayList();
    public final ArrayList r = new ArrayList();
    public TimeInterpolator s;
    public final /* synthetic */ int t;

    public a(int i2) {
        this.t = i2;
    }

    @Override // androidx.recyclerview.widget.a1
    public final void e(w1 w1Var) {
        View view = w1Var.f11577a;
        x0.c(view).b();
        ArrayList arrayList = this.f32614j;
        int size = arrayList.size();
        while (true) {
            size--;
            if (size < 0) {
                break;
            }
            if (((i) arrayList.get(size)).f32645a == w1Var) {
                view.setTranslationY(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                view.setTranslationX(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                c(w1Var);
                arrayList.remove(size);
            }
        }
        q(this.f32615k, w1Var);
        if (this.f32612h.remove(w1Var)) {
            s(w1Var);
            c(w1Var);
        }
        if (this.f32613i.remove(w1Var)) {
            m(w1Var);
            c(w1Var);
        }
        ArrayList arrayList2 = this.n;
        for (int size2 = arrayList2.size() - 1; size2 >= 0; size2--) {
            ArrayList arrayList3 = (ArrayList) arrayList2.get(size2);
            q(arrayList3, w1Var);
            if (arrayList3.isEmpty()) {
                arrayList2.remove(size2);
            }
        }
        ArrayList arrayList4 = this.f32617m;
        for (int size3 = arrayList4.size() - 1; size3 >= 0; size3--) {
            ArrayList arrayList5 = (ArrayList) arrayList4.get(size3);
            for (int size4 = arrayList5.size() - 1; size4 >= 0; size4--) {
                if (((i) arrayList5.get(size4)).f32645a == w1Var) {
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
        ArrayList arrayList6 = this.f32616l;
        for (int size5 = arrayList6.size() - 1; size5 >= 0; size5--) {
            ArrayList arrayList7 = (ArrayList) arrayList6.get(size5);
            if (arrayList7.remove(w1Var)) {
                m(w1Var);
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
        p();
    }

    @Override // androidx.recyclerview.widget.a1
    public final void f() {
        ArrayList arrayList = this.f32614j;
        int size = arrayList.size();
        while (true) {
            size--;
            if (size < 0) {
                break;
            }
            i iVar = (i) arrayList.get(size);
            View view = iVar.f32645a.f11577a;
            WeakHashMap weakHashMap = x0.f10008a;
            view.setTranslationY(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
            view.setTranslationX(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
            c(iVar.f32645a);
            arrayList.remove(size);
        }
        ArrayList arrayList2 = this.f32612h;
        for (int size2 = arrayList2.size() - 1; size2 >= 0; size2--) {
            c((w1) arrayList2.get(size2));
            arrayList2.remove(size2);
        }
        ArrayList arrayList3 = this.f32613i;
        for (int size3 = arrayList3.size() - 1; size3 >= 0; size3--) {
            w1 w1Var = (w1) arrayList3.get(size3);
            m(w1Var);
            c(w1Var);
            arrayList3.remove(size3);
        }
        ArrayList arrayList4 = this.f32615k;
        for (int size4 = arrayList4.size() - 1; size4 >= 0; size4--) {
            h hVar = (h) arrayList4.get(size4);
            w1 w1Var2 = hVar.f32640a;
            if (w1Var2 != null) {
                r(hVar, w1Var2);
            }
            w1 w1Var3 = hVar.b;
            if (w1Var3 != null) {
                r(hVar, w1Var3);
            }
        }
        arrayList4.clear();
        if (g()) {
            ArrayList arrayList5 = this.f32617m;
            for (int size5 = arrayList5.size() - 1; size5 >= 0; size5--) {
                ArrayList arrayList6 = (ArrayList) arrayList5.get(size5);
                for (int size6 = arrayList6.size() - 1; size6 >= 0; size6--) {
                    i iVar2 = (i) arrayList6.get(size6);
                    View view2 = iVar2.f32645a.f11577a;
                    WeakHashMap weakHashMap2 = x0.f10008a;
                    view2.setTranslationY(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                    view2.setTranslationX(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                    c(iVar2.f32645a);
                    arrayList6.remove(size6);
                    if (arrayList6.isEmpty()) {
                        arrayList5.remove(arrayList6);
                    }
                }
            }
            ArrayList arrayList7 = this.f32616l;
            for (int size7 = arrayList7.size() - 1; size7 >= 0; size7--) {
                ArrayList arrayList8 = (ArrayList) arrayList7.get(size7);
                for (int size8 = arrayList8.size() - 1; size8 >= 0; size8--) {
                    w1 w1Var4 = (w1) arrayList8.get(size8);
                    m(w1Var4);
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
                    h hVar2 = (h) arrayList10.get(size10);
                    w1 w1Var5 = hVar2.f32640a;
                    if (w1Var5 != null) {
                        r(hVar2, w1Var5);
                    }
                    w1 w1Var6 = hVar2.b;
                    if (w1Var6 != null) {
                        r(hVar2, w1Var6);
                    }
                    if (arrayList10.isEmpty()) {
                        arrayList9.remove(arrayList10);
                    }
                }
            }
            n(this.q);
            n(this.p);
            n(this.o);
            n(this.r);
            d();
        }
    }

    @Override // androidx.recyclerview.widget.a1
    public final boolean g() {
        return (this.f32613i.isEmpty() && this.f32615k.isEmpty() && this.f32614j.isEmpty() && this.f32612h.isEmpty() && this.p.isEmpty() && this.q.isEmpty() && this.o.isEmpty() && this.r.isEmpty() && this.f32617m.isEmpty() && this.f32616l.isEmpty() && this.n.isEmpty()) ? false : true;
    }

    @Override // androidx.recyclerview.widget.a1
    public final void h() {
        f1 f1VarC;
        ArrayList arrayList = this.f32612h;
        boolean zIsEmpty = arrayList.isEmpty();
        ArrayList arrayList2 = this.f32614j;
        boolean zIsEmpty2 = arrayList2.isEmpty();
        ArrayList arrayList3 = this.f32615k;
        boolean zIsEmpty3 = arrayList3.isEmpty();
        ArrayList arrayList4 = this.f32613i;
        boolean zIsEmpty4 = arrayList4.isEmpty();
        if (zIsEmpty && zIsEmpty2 && zIsEmpty4 && zIsEmpty3) {
            return;
        }
        Iterator it = arrayList.iterator();
        while (true) {
            int i2 = 0;
            if (!it.hasNext()) {
                boolean z = zIsEmpty;
                arrayList.clear();
                if (!zIsEmpty2) {
                    ArrayList arrayList5 = new ArrayList();
                    arrayList5.addAll(arrayList2);
                    this.f32617m.add(arrayList5);
                    arrayList2.clear();
                    b bVar = new b(this, arrayList5, i2);
                    if (z) {
                        bVar.run();
                    } else {
                        View view = ((i) arrayList5.get(0)).f32645a.f11577a;
                        WeakHashMap weakHashMap = x0.f10008a;
                        view.postOnAnimationDelayed(bVar, 0L);
                    }
                }
                if (!zIsEmpty3) {
                    ArrayList arrayList6 = new ArrayList();
                    arrayList6.addAll(arrayList3);
                    this.n.add(arrayList6);
                    arrayList3.clear();
                    c cVar = new c(0, this, arrayList6);
                    if (z) {
                        cVar.run();
                    } else {
                        w1 w1Var = ((h) arrayList6.get(0)).f32640a;
                        long j2 = !zIsEmpty2 ? this.f11383e : 0L;
                        View view2 = w1Var.f11577a;
                        long jMax = Math.max(j2, this.f11384f) + this.f11382d;
                        WeakHashMap weakHashMap2 = x0.f10008a;
                        view2.postOnAnimationDelayed(cVar, jMax);
                    }
                }
                if (zIsEmpty4) {
                    return;
                }
                ArrayList arrayList7 = new ArrayList();
                arrayList7.addAll(arrayList4);
                this.f32616l.add(arrayList7);
                arrayList4.clear();
                b bVar2 = new b(this, arrayList7, 1);
                if (z && zIsEmpty2 && zIsEmpty3) {
                    bVar2.run();
                    return;
                }
                long j3 = !z ? this.f11382d : 0L;
                long j4 = !zIsEmpty2 ? this.f11383e : 0L;
                long j5 = zIsEmpty3 ? 0L : this.f11384f;
                View view3 = ((w1) arrayList7.get(0)).f11577a;
                long jMax2 = Math.max(j4, j5) + j3;
                WeakHashMap weakHashMap3 = x0.f10008a;
                view3.postOnAnimationDelayed(bVar2, jMax2);
                return;
            }
            w1 w1Var2 = (w1) it.next();
            switch (this.t) {
                case 0:
                    f1VarC = x0.c(w1Var2.f11577a);
                    f1VarC.c(this.f11382d);
                    f1VarC.a(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                    f1VarC.d(null);
                    break;
                default:
                    f1VarC = x0.c(w1Var2.f11577a);
                    f1VarC.c(this.f11382d);
                    f1VarC.a(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                    f1VarC.d(null);
                    break;
            }
            this.q.add(w1Var2);
            f1VarC.e(new d(this, w1Var2, f1VarC, 0));
            f1VarC.f();
            arrayList = arrayList;
            zIsEmpty = zIsEmpty;
        }
    }

    @Override // androidx.recyclerview.widget.z1
    public final void i(w1 w1Var) {
        t(w1Var);
        switch (this.t) {
            case 0:
                View view = w1Var.f11577a;
                WeakHashMap weakHashMap = x0.f10008a;
                view.setAlpha(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                break;
            default:
                View view2 = w1Var.f11577a;
                WeakHashMap weakHashMap2 = x0.f10008a;
                view2.setAlpha(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                break;
        }
        this.f32613i.add(w1Var);
    }

    @Override // androidx.recyclerview.widget.z1
    public final boolean j(w1 w1Var, w1 w1Var2, int i2, int i3, int i4, int i5) {
        View view = w1Var.f11577a;
        if (w1Var == w1Var2) {
            return k(w1Var, i2, i3, i4, i5);
        }
        WeakHashMap weakHashMap = x0.f10008a;
        float translationX = view.getTranslationX();
        float translationY = view.getTranslationY();
        float alpha = view.getAlpha();
        t(w1Var);
        int i6 = (int) ((i4 - i2) - translationX);
        view.setTranslationX(translationX);
        view.setTranslationY(translationY);
        view.setAlpha(alpha);
        View view2 = w1Var2.f11577a;
        t(w1Var2);
        view2.setTranslationX(-i6);
        view2.setTranslationY(-((int) ((i5 - i3) - translationY)));
        view2.setAlpha(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
        h hVar = new h();
        hVar.f32640a = w1Var;
        hVar.b = w1Var2;
        hVar.f32641c = i2;
        hVar.f32642d = i3;
        hVar.f32643e = i4;
        hVar.f32644f = i5;
        this.f32615k.add(hVar);
        return true;
    }

    @Override // androidx.recyclerview.widget.z1
    public final boolean k(w1 w1Var, int i2, int i3, int i4, int i5) {
        View view = w1Var.f11577a;
        WeakHashMap weakHashMap = x0.f10008a;
        int translationX = (int) (view.getTranslationX() + i2);
        int translationY = (int) (w1Var.f11577a.getTranslationY() + i3);
        t(w1Var);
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
        i iVar = new i();
        iVar.f32645a = w1Var;
        iVar.b = translationX;
        iVar.f32646c = translationY;
        iVar.f32647d = i4;
        iVar.f32648e = i5;
        this.f32614j.add(iVar);
        return true;
    }

    @Override // androidx.recyclerview.widget.z1
    public final void l(w1 w1Var) {
        t(w1Var);
        this.f32612h.add(w1Var);
    }

    public final void m(w1 w1Var) {
        switch (this.t) {
            case 0:
                View view = w1Var.f11577a;
                WeakHashMap weakHashMap = x0.f10008a;
                view.setAlpha(1.0f);
                break;
            default:
                View view2 = w1Var.f11577a;
                WeakHashMap weakHashMap2 = x0.f10008a;
                view2.setAlpha(1.0f);
                break;
        }
    }

    public final void n(ArrayList arrayList) {
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            x0.c(((w1) arrayList.get(size)).f11577a).b();
        }
    }

    public final void o(w1 w1Var) {
        switch (this.t) {
            case 0:
                View view = w1Var.f11577a;
                WeakHashMap weakHashMap = x0.f10008a;
                view.setAlpha(1.0f);
                break;
            default:
                View view2 = w1Var.f11577a;
                WeakHashMap weakHashMap2 = x0.f10008a;
                view2.setAlpha(1.0f);
                break;
        }
    }

    public final void p() {
        if (g()) {
            return;
        }
        d();
    }

    public final void q(ArrayList arrayList, w1 w1Var) {
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            h hVar = (h) arrayList.get(size);
            if (r(hVar, w1Var) && hVar.f32640a == null && hVar.b == null) {
                arrayList.remove(hVar);
            }
        }
    }

    public final boolean r(h hVar, w1 w1Var) {
        if (hVar.b == w1Var) {
            hVar.b = null;
        } else {
            if (hVar.f32640a != w1Var) {
                return false;
            }
            hVar.f32640a = null;
        }
        o(w1Var);
        View view = w1Var.f11577a;
        WeakHashMap weakHashMap = x0.f10008a;
        view.setTranslationX(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
        view.setTranslationY(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
        c(w1Var);
        return true;
    }

    public final void s(w1 w1Var) {
        switch (this.t) {
            case 0:
                View view = w1Var.f11577a;
                WeakHashMap weakHashMap = x0.f10008a;
                view.setAlpha(1.0f);
                break;
            default:
                View view2 = w1Var.f11577a;
                WeakHashMap weakHashMap2 = x0.f10008a;
                view2.setAlpha(1.0f);
                break;
        }
    }

    public final void t(w1 w1Var) {
        if (this.s == null) {
            this.s = new ValueAnimator().getInterpolator();
        }
        w1Var.f11577a.animate().setInterpolator(this.s);
        e(w1Var);
    }
}
