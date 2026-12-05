package androidx.recyclerview.widget;

import android.view.View;
import android.view.ViewPropertyAnimator;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class g implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f11455a;
    public final /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f11456c;

    public /* synthetic */ g(int i2, Object obj, Object obj2) {
        this.f11455a = i2;
        this.f11456c = obj;
        this.b = obj2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i2 = this.f11455a;
        Object obj = this.b;
        Object obj2 = this.f11456c;
        switch (i2) {
            case 0:
                m mVar = (m) obj2;
                ArrayList<l> arrayList = (ArrayList) obj;
                for (l lVar : arrayList) {
                    w1 w1Var = lVar.f11501a;
                    int i3 = lVar.b;
                    int i4 = lVar.f11502c;
                    int i5 = lVar.f11503d;
                    int i6 = lVar.f11504e;
                    View view = w1Var.f11577a;
                    int i7 = i5 - i3;
                    int i8 = i6 - i4;
                    if (i7 != 0) {
                        view.animate().translationX(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                    }
                    if (i8 != 0) {
                        view.animate().translationY(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                    }
                    ViewPropertyAnimator viewPropertyAnimatorAnimate = view.animate();
                    mVar.p.add(w1Var);
                    viewPropertyAnimatorAnimate.setDuration(mVar.f11383e).setListener(new i(mVar, w1Var, i7, view, i8, viewPropertyAnimatorAnimate)).start();
                }
                arrayList.clear();
                mVar.f11517m.remove(arrayList);
                break;
            case 1:
                m mVar2 = (m) obj2;
                ArrayList<k> arrayList2 = (ArrayList) obj;
                for (k kVar : arrayList2) {
                    ArrayList arrayList3 = mVar2.r;
                    w1 w1Var2 = kVar.f11490a;
                    View view2 = w1Var2 == null ? null : w1Var2.f11577a;
                    w1 w1Var3 = kVar.b;
                    View view3 = w1Var3 != null ? w1Var3.f11577a : null;
                    if (view2 != null) {
                        ViewPropertyAnimator duration = view2.animate().setDuration(mVar2.f11384f);
                        arrayList3.add(kVar.f11490a);
                        duration.translationX(kVar.f11493e - kVar.f11491c);
                        duration.translationY(kVar.f11494f - kVar.f11492d);
                        duration.alpha(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO).setListener(new j(mVar2, kVar, duration, view2, 0)).start();
                    }
                    if (view3 != null) {
                        ViewPropertyAnimator viewPropertyAnimatorAnimate2 = view3.animate();
                        arrayList3.add(kVar.b);
                        viewPropertyAnimatorAnimate2.translationX(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO).translationY(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO).setDuration(mVar2.f11384f).alpha(1.0f).setListener(new j(mVar2, kVar, viewPropertyAnimatorAnimate2, view3, 1)).start();
                    }
                }
                arrayList2.clear();
                mVar2.n.remove(arrayList2);
                break;
            case 2:
                m mVar3 = (m) obj2;
                ArrayList<w1> arrayList4 = (ArrayList) obj;
                for (w1 w1Var4 : arrayList4) {
                    View view4 = w1Var4.f11577a;
                    ViewPropertyAnimator viewPropertyAnimatorAnimate3 = view4.animate();
                    mVar3.o.add(w1Var4);
                    viewPropertyAnimatorAnimate3.alpha(1.0f).setDuration(mVar3.f11381c).setListener(new h(mVar3, w1Var4, view4, viewPropertyAnimatorAnimate3)).start();
                }
                arrayList4.clear();
                mVar3.f11516l.remove(arrayList4);
                break;
            default:
                androidx.fragment.app.w1 w1Var5 = (androidx.fragment.app.w1) obj2;
                d dVar = (d) w1Var5.f10814f;
                if (dVar.f11414g == w1Var5.b) {
                    List list = w1Var5.f10812d;
                    Runnable runnable = (Runnable) w1Var5.f10813e;
                    dVar.f11412e = list;
                    dVar.f11413f = Collections.unmodifiableList(list);
                    ((p) obj).b(dVar.f11409a);
                    dVar.a(runnable);
                }
                break;
        }
    }
}
