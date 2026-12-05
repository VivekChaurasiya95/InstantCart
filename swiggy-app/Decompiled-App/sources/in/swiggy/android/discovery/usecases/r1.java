package in.swiggy.android.discovery.usecases;

import androidx.databinding.ObservableArrayList;
import androidx.databinding.ObservableBoolean;
import androidx.lifecycle.ViewModelKt;
import in.swiggy.android.mndutils.navigation.n4;
import in.swiggy.android.tejas.commons.listing.cta.model.CTA;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: classes6.dex */
public final class r1 extends androidx.databinding.m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f42957a;
    public final /* synthetic */ in.swiggy.android.mvvm.aarch.a b;

    public /* synthetic */ r1(in.swiggy.android.mvvm.aarch.a aVar, int i2) {
        this.f42957a = i2;
        this.b = aVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.databinding.m
    public final void d(int i2, androidx.databinding.n nVar) {
        String link;
        ObservableBoolean observableBoolean;
        ObservableBoolean observableBoolean2;
        int i3 = this.f42957a;
        in.swiggy.android.mvvm.aarch.a aVar = this.b;
        switch (i3) {
            case 0:
                t1 t1Var = (t1) aVar;
                in.swiggy.android.mxn.instamart.pathways.g gVar = t1Var.x;
                if (gVar != null) {
                    int i4 = gVar.f59919l.b;
                    t1Var.f4();
                    ObservableArrayList observableArrayList = t1Var.f42969f;
                    observableArrayList.getClass();
                    kotlin.sequences.f fVar = new kotlin.sequences.f(kotlin.sequences.s.f(kotlin.sequences.s.f(kotlin.sequences.s.i(kotlin.sequences.s.f(new kotlin.collections.w(observableArrayList, 1), s1.b), new in.swiggy.android.discovery.pageviewmodels.z(16)), s1.f42963c), new in.swiggy.android.discovery.pageviewmodels.z(17)));
                    while (fVar.hasNext()) {
                        ((in.swiggy.android.mxn.feature.dynamicwidget.e) fVar.next()).C1(false);
                    }
                    ArrayList<in.swiggy.android.mvvm.base.a> arrayList = (ArrayList) t1Var.w.get(Integer.valueOf(i4));
                    t1Var.o.u = true;
                    observableArrayList.clear();
                    t1Var.R3();
                    CTA cta = gVar.S3().f59898d.a().getCta();
                    if (cta == null || (link = cta.getLink()) == null) {
                        link = "";
                    }
                    t1Var.f42968e.o = link;
                    in.swiggy.android.discovery.overlay.a aVar2 = t1Var.L;
                    if (aVar2 != null) {
                        in.swiggy.android.discovery.overlay.a.b(aVar2);
                    }
                    T t = gVar.f59918k.get(i4);
                    t.getClass();
                    in.swiggy.android.mxn.instamart.pathways.f fVar2 = ((in.swiggy.android.mxn.instamart.pathways.d) t).F;
                    t1Var.S3(gVar);
                    t1Var.f42970g.d(fVar2.f59910a, fVar2.b, true);
                    if (arrayList == null || arrayList.isEmpty()) {
                        observableArrayList.add((in.swiggy.android.mxn.instamart.pathways.e) t1Var.I.getF87262a());
                        t1Var.v.invoke(Integer.valueOf(i4));
                    } else {
                        t1Var.s.f(false);
                        t1Var.t.f(true);
                        for (in.swiggy.android.mvvm.base.a aVar3 : arrayList) {
                            if (aVar3 instanceof in.swiggy.android.imCart.listeners.n) {
                                ((in.swiggy.android.imCart.listeners.n) aVar3).f(t1Var.M);
                            }
                        }
                        ArrayList arrayList2 = new ArrayList();
                        for (Object obj : arrayList) {
                            if (obj instanceof in.swiggy.android.imCart.listeners.o) {
                                arrayList2.add(obj);
                            }
                        }
                        Iterator it = arrayList2.iterator();
                        while (it.hasNext()) {
                            ((in.swiggy.android.imCart.listeners.o) it.next()).h0(t1Var.R);
                        }
                        observableArrayList.addAll(arrayList);
                        t1Var.C.f(true);
                        kotlinx.coroutines.n.w(ViewModelKt.getViewModelScope(t1Var), null, null, new PathwayUseCase$positionChangeCallBack$1$onPropertyChanged$1$1(t1Var, null), 3);
                        if (!fVar2.f59910a.f()) {
                            in.swiggy.android.pagination.d.e(t1Var.f42970g, true, null, 0, Integer.valueOf(in.swiggy.android.pagination.e.ic_listing_im_footer), null, false, 0, 0, 0, in.swiggy.android.tejas.r.ERROR_CODE_BAD_GATEWAY);
                        }
                        kotlinx.coroutines.n.w(ViewModelKt.getViewModelScope(t1Var), null, null, new PathwayUseCase$positionChangeCallBack$1$onPropertyChanged$1$2(t1Var, null), 3);
                    }
                    t1Var.n.setValue(new in.swiggy.android.commons.utils.l(n4.f57342a));
                    in.swiggy.android.discovery.pageviewmodels.e eVar = t1Var.A;
                    if (eVar != null) {
                        eVar.invoke(Integer.valueOf(i4));
                    }
                    t1Var.W3(i4);
                }
                break;
            default:
                o oVar = (o) aVar;
                in.swiggy.android.lottieloader.l lVar = oVar.Y;
                if (lVar != null && (observableBoolean = lVar.f55623m) != null && observableBoolean.b) {
                    oVar.c0.f(false);
                    in.swiggy.android.lottieloader.l lVar2 = oVar.Y;
                    if (lVar2 != null && (observableBoolean2 = lVar2.f55623m) != null) {
                        observableBoolean2.y3(this);
                    }
                    oVar.H.f(0);
                    break;
                }
                break;
        }
    }
}
