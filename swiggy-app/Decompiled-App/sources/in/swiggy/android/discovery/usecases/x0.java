package in.swiggy.android.discovery.usecases;

import androidx.databinding.ObservableArrayList;
import in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.CardListType;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class x0 {
    public static void a(ObservableArrayList observableArrayList, String str) {
        observableArrayList.getClass();
        str.getClass();
        ArrayList<Object> arrayList = new ArrayList();
        for (Object obj : observableArrayList) {
            in.swiggy.android.mvvm.base.a aVar = (in.swiggy.android.mvvm.base.a) obj;
            if ((aVar instanceof in.swiggy.android.clusterwidget.k) || (aVar instanceof in.swiggy.android.mxn.grid.nativemxn.u) || (aVar instanceof in.swiggy.android.widget.multisizemxn.d)) {
                arrayList.add(obj);
            }
        }
        for (Object obj2 : arrayList) {
            if (obj2 instanceof in.swiggy.android.mxn.grid.nativemxn.u) {
                in.swiggy.android.mxn.grid.nativemxn.u uVar = (in.swiggy.android.mxn.grid.nativemxn.u) obj2;
                if (Intrinsics.e(uVar.P3, str)) {
                    ArrayList arrayList2 = uVar.I;
                    ArrayList<in.swiggy.android.mxn.grid.viewmodels.remotelottie.e> arrayList3 = new ArrayList();
                    for (Object obj3 : arrayList2) {
                        if (obj3 instanceof in.swiggy.android.mxn.grid.viewmodels.remotelottie.e) {
                            arrayList3.add(obj3);
                        }
                    }
                    for (in.swiggy.android.mxn.grid.viewmodels.remotelottie.e eVar : arrayList3) {
                        eVar.r0();
                        eVar.M0();
                    }
                    in.swiggy.android.mxn.grid.helpers.a aVar2 = uVar.X2;
                    if (aVar2 != null) {
                        aVar2.a();
                    }
                    observableArrayList.remove(uVar);
                }
            } else if (obj2 instanceof in.swiggy.android.widget.multisizemxn.d) {
                if (Intrinsics.e(((in.swiggy.android.widget.multisizemxn.d) obj2).p0, str)) {
                    observableArrayList.remove(obj2);
                }
            } else if (obj2 instanceof in.swiggy.android.dodineoutwidgets.viewmodels.f) {
                if (Intrinsics.e(((in.swiggy.android.dodineoutwidgets.viewmodels.f) obj2).o, str)) {
                    observableArrayList.remove(obj2);
                }
            } else if (obj2 instanceof in.swiggy.android.clusterwidget.k) {
                in.swiggy.android.clusterwidget.k kVar = (in.swiggy.android.clusterwidget.k) obj2;
                Iterator it = kVar.R0().iterator();
                boolean z = false;
                while (it.hasNext()) {
                    in.swiggy.android.mvvm.base.a aVar3 = ((in.swiggy.android.clusterwidget.datamodel.f) it.next()).f31152a;
                    if (aVar3 instanceof in.swiggy.android.mxn.grid.nativemxn.u) {
                        if (Intrinsics.e(((in.swiggy.android.mxn.grid.nativemxn.u) aVar3).P3, str)) {
                            z = true;
                        }
                    } else if (aVar3 instanceof in.swiggy.android.widget.multisizemxn.d) {
                        if (Intrinsics.e(((in.swiggy.android.widget.multisizemxn.d) aVar3).p0, str)) {
                            z = true;
                        }
                    } else if (aVar3 instanceof in.swiggy.android.dodineoutwidgets.viewmodels.f) {
                        if (Intrinsics.e(((in.swiggy.android.dodineoutwidgets.viewmodels.f) aVar3).o, str)) {
                            z = true;
                        }
                    } else if ((aVar3 instanceof in.swiggy.android.dodineoutwidgets.viewmodels.a) && Intrinsics.e(((in.swiggy.android.dodineoutwidgets.viewmodels.a) aVar3).f46684k, str)) {
                        z = true;
                    }
                }
                if (z) {
                    if (kotlin.collections.a0.j(CardListType.MASTHEAD, CardListType.STORIES).contains(kVar.C)) {
                        kVar.y1.f(true);
                    } else {
                        observableArrayList.remove(obj2);
                    }
                }
            }
        }
    }

    public static void b(ObservableArrayList observableArrayList) {
        observableArrayList.getClass();
        ArrayList<in.swiggy.android.mvvm.base.a> arrayList = new ArrayList();
        for (Object obj : observableArrayList) {
            in.swiggy.android.mvvm.base.a aVar = (in.swiggy.android.mvvm.base.a) obj;
            if ((aVar instanceof in.swiggy.android.clusterwidget.k) || (aVar instanceof in.swiggy.android.mxn.grid.nativemxn.u) || (aVar instanceof in.swiggy.android.widget.multisizemxn.d)) {
                arrayList.add(obj);
            }
        }
        for (in.swiggy.android.mvvm.base.a aVar2 : arrayList) {
            if (aVar2 instanceof in.swiggy.android.mxn.grid.nativemxn.u) {
                in.swiggy.android.mxn.grid.nativemxn.u uVar = (in.swiggy.android.mxn.grid.nativemxn.u) aVar2;
                for (in.swiggy.android.mvvm.base.a aVar3 : uVar.I) {
                    in.swiggy.android.mxn.grid.viewmodels.remotelottie.e eVar = aVar3 instanceof in.swiggy.android.mxn.grid.viewmodels.remotelottie.e ? (in.swiggy.android.mxn.grid.viewmodels.remotelottie.e) aVar3 : null;
                    if (eVar != null) {
                        eVar.M0();
                    }
                }
                in.swiggy.android.mxn.grid.helpers.a aVar4 = uVar.X2;
                if (aVar4 != null) {
                    aVar4.a();
                }
            } else if (aVar2 instanceof in.swiggy.android.widget.multisizemxn.d) {
                for (in.swiggy.android.widget.multisizemxn.view.b bVar : ((in.swiggy.android.widget.multisizemxn.d) aVar2).F0().f76002a) {
                    in.swiggy.android.widget.multisizemxn.item.r rVar = bVar instanceof in.swiggy.android.widget.multisizemxn.item.r ? (in.swiggy.android.widget.multisizemxn.item.r) bVar : null;
                    if (rVar != null) {
                        ((in.swiggy.android.widget.multisizemxn.item.d) rVar.F.getF87262a()).a();
                    }
                }
            } else if (aVar2 instanceof in.swiggy.android.clusterwidget.k) {
                ((in.swiggy.android.clusterwidget.k) aVar2).i1();
            }
        }
    }
}
