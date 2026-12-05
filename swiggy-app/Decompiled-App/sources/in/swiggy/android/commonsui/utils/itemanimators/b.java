package in.swiggy.android.commonsui.utils.itemanimators;

import android.view.View;
import androidx.core.view.f1;
import androidx.core.view.x0;
import androidx.recyclerview.widget.w1;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: classes4.dex */
public final class b implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f32618a;
    public final /* synthetic */ ArrayList b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ a f32619c;

    public /* synthetic */ b(a aVar, ArrayList arrayList, int i2) {
        this.f32618a = i2;
        this.f32619c = aVar;
        this.b = arrayList;
    }

    @Override // java.lang.Runnable
    public final void run() {
        View view;
        f1 f1VarC;
        int i2 = this.f32618a;
        ArrayList arrayList = this.b;
        switch (i2) {
            case 0:
                Iterator it = arrayList.iterator();
                while (true) {
                    boolean zHasNext = it.hasNext();
                    a aVar = this.f32619c;
                    if (!zHasNext) {
                        arrayList.clear();
                        aVar.f32617m.remove(arrayList);
                    } else {
                        i iVar = (i) it.next();
                        w1 w1Var = iVar.f32645a;
                        int i3 = iVar.b;
                        int i4 = iVar.f32646c;
                        int i5 = iVar.f32647d;
                        int i6 = iVar.f32648e;
                        View view2 = w1Var.f11577a;
                        int i7 = i5 - i3;
                        int i8 = i6 - i4;
                        if (i7 != 0 && (view = (View) x0.c(view2).f9906a.get()) != null) {
                            view.animate().translationX(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                        }
                        if (i8 != 0) {
                            x0.c(view2).g(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                        }
                        f1 f1VarC2 = x0.c(view2);
                        aVar.p.add(w1Var);
                        f1VarC2.c(aVar.f11383e);
                        f1VarC2.e(new e(aVar, w1Var, i7, i8, f1VarC2));
                        f1VarC2.f();
                    }
                    break;
                }
                break;
            default:
                Iterator it2 = arrayList.iterator();
                while (true) {
                    boolean zHasNext2 = it2.hasNext();
                    a aVar2 = this.f32619c;
                    if (!zHasNext2) {
                        arrayList.clear();
                        aVar2.f32616l.remove(arrayList);
                    } else {
                        w1 w1Var2 = (w1) it2.next();
                        switch (aVar2.t) {
                            case 0:
                                f1VarC = x0.c(w1Var2.f11577a);
                                f1VarC.a(1.0f);
                                f1VarC.c(aVar2.f11381c);
                                f1VarC.d(null);
                                break;
                            default:
                                f1VarC = x0.c(w1Var2.f11577a);
                                f1VarC.a(1.0f);
                                f1VarC.c(aVar2.f11381c);
                                f1VarC.d(null);
                                break;
                        }
                        aVar2.o.add(w1Var2);
                        f1VarC.e(new d(aVar2, w1Var2, f1VarC, 1));
                        f1VarC.f();
                    }
                    break;
                }
                break;
        }
    }
}
