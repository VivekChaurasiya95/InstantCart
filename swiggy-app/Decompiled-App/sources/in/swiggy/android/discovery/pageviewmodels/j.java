package in.swiggy.android.discovery.pageviewmodels;

import android.view.View;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.d1;
import androidx.recyclerview.widget.i1;
import in.swiggy.android.discovery.usecases.u0;
import in.swiggy.android.discovery.usecases.v0;
import in.swiggy.android.dodigitalmenu.ui.fragment.DoDigitalMenuFragment;
import in.swiggy.android.imOverlay.ui.ImFullScreenPreviewFragment;
import in.swiggy.dls.componentkit.tabs.TabsComponent;
import in.swiggy.dls.do_component_kit.dineout.rdp.ui.DineoutRestaurantHighlightWidget;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class j extends i1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f42238a;
    public final Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f42239c;

    public j(k kVar) {
        this.f42238a = 0;
        this.f42239c = kVar;
        v0 v0Var = (v0) kVar.t4().U3.getF87262a();
        v0Var.getClass();
        this.b = new u0(v0Var);
    }

    @Override // androidx.recyclerview.widget.i1
    public void c(RecyclerView recyclerView, int i2) {
        int i3 = this.f42238a;
        Object obj = this.f42239c;
        Object obj2 = this.b;
        switch (i3) {
            case 0:
                ((in.swiggy.android.discovery.contextualtrigger.triggers.usecase.c) ((k) obj).n4().get()).i();
                ((u0) obj2).c(recyclerView, i2);
                break;
            case 2:
                if (i2 == 0) {
                    d1 layoutManager = ((ImFullScreenPreviewFragment) obj2).t1().x.getLayoutManager();
                    layoutManager.getClass();
                    ((in.swiggy.dls.im.componentkit.items.r) obj).x(((LinearLayoutManager) layoutManager).b1());
                }
                break;
            case 3:
                if (i2 == 0) {
                    int i4 = TabsComponent.f82112j;
                    ((TabsComponent) obj2).m(recyclerView, (in.swiggy.dls.componentkit.tabs.h) obj);
                }
                break;
        }
    }

    /* JADX WARN: Code duplicated, block: B:119:0x0118 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:121:0x00fd A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:124:0x01af A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:126:0x0194 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:42:0x00ee  */
    /* JADX WARN: Code duplicated, block: B:45:0x0103  */
    /* JADX WARN: Code duplicated, block: B:50:0x0126  */
    /* JADX WARN: Code duplicated, block: B:51:0x0128  */
    /* JADX WARN: Code duplicated, block: B:54:0x0133  */
    /* JADX WARN: Code duplicated, block: B:57:0x0153  */
    /* JADX WARN: Code duplicated, block: B:69:0x0176  */
    /* JADX WARN: Code duplicated, block: B:77:0x019a  */
    /* JADX WARN: Code duplicated, block: B:82:0x01bd  */
    /* JADX WARN: Code duplicated, block: B:83:0x01bf  */
    /* JADX WARN: Code duplicated, block: B:86:0x01ca  */
    /* JADX WARN: Code duplicated, block: B:89:0x01ea  */
    /* JADX WARN: Code duplicated, block: B:94:0x01f6 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:95:0x01f8  */
    /* JADX WARN: Code duplicated, block: B:96:0x0200  */
    @Override // androidx.recyclerview.widget.i1
    public void d(RecyclerView recyclerView, int i2, int i3) {
        ArrayList arrayList;
        Iterator it;
        Object next;
        int iIntValue;
        Object next2;
        int iIntValue2;
        Map.Entry entry;
        String str;
        ArrayList arrayList2;
        Iterator it2;
        Object next3;
        int iIntValue3;
        Object next4;
        int iIntValue4;
        Map.Entry entry2;
        String str2;
        int i4 = this.f42238a;
        Object obj = this.f42239c;
        Object obj2 = this.b;
        switch (i4) {
            case 0:
                ((u0) obj2).d(recyclerView, i2, i3);
                k kVar = (k) obj;
                kVar.o4().c(recyclerView, i3, kVar.Z1);
                kVar.L4().l(recyclerView, 0, null, 0);
                break;
            case 1:
                int iComputeVerticalScrollOffset = recyclerView.computeVerticalScrollOffset();
                DoDigitalMenuFragment doDigitalMenuFragment = (DoDigitalMenuFragment) obj2;
                in.swiggy.android.dodigitalmenu.viewmodel.e0 e0Var = (in.swiggy.android.dodigitalmenu.viewmodel.e0) doDigitalMenuFragment.u1();
                e0Var.w2 = iComputeVerticalScrollOffset;
                e0Var.k5();
                d1 layoutManager = recyclerView.getLayoutManager();
                String str3 = null;
                LinearLayoutManager linearLayoutManager = layoutManager instanceof LinearLayoutManager ? (LinearLayoutManager) layoutManager : null;
                if (linearLayoutManager != null) {
                    int iB1 = linearLayoutManager.b1();
                    in.swiggy.android.dodigitalmenu.viewmodel.e0 e0Var2 = (in.swiggy.android.dodigitalmenu.viewmodel.e0) doDigitalMenuFragment.u1();
                    LinkedHashMap linkedHashMap = e0Var2.g1;
                    if (iB1 >= 0 && !linkedHashMap.isEmpty()) {
                        String str4 = e0Var2.A0;
                        String strG4 = str4 != null ? e0Var2.g4(str4) : null;
                        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                        for (Map.Entry entry3 : linkedHashMap.entrySet()) {
                            if (!Intrinsics.e((String) entry3.getKey(), strG4)) {
                                linkedHashMap2.put(entry3.getKey(), entry3.getValue());
                            }
                        }
                        Integer num = (Integer) CollectionsKt.g0(linkedHashMap2.values());
                        if (strG4 == null || !linkedHashMap.containsKey(strG4)) {
                            Set setEntrySet = linkedHashMap.entrySet();
                            arrayList = new ArrayList();
                            for (Object obj3 : setEntrySet) {
                                if (((Number) ((Map.Entry) obj3).getValue()).intValue() <= iB1 + 1) {
                                    arrayList.add(obj3);
                                }
                            }
                            it = arrayList.iterator();
                            if (it.hasNext()) {
                                next = it.next();
                                if (it.hasNext()) {
                                    iIntValue = ((Number) ((Map.Entry) next).getValue()).intValue();
                                    do {
                                        next2 = it.next();
                                        iIntValue2 = ((Number) ((Map.Entry) next2).getValue()).intValue();
                                        if (iIntValue < iIntValue2) {
                                            next = next2;
                                            iIntValue = iIntValue2;
                                        }
                                    } while (it.hasNext());
                                }
                            } else {
                                next = null;
                            }
                            entry = (Map.Entry) next;
                            if (entry != null || (str2 = (String) entry.getKey()) == null) {
                                str = null;
                            } else {
                                String str5 = (String) e0Var2.p1.get(str2);
                                if (str5 != null) {
                                    str2 = str5;
                                }
                                str = str2;
                            }
                            if (str != null && !str.equals(e0Var2.C0)) {
                                e0Var2.C0 = str;
                            }
                            Set setEntrySet2 = e0Var2.y1.entrySet();
                            arrayList2 = new ArrayList();
                            for (Object obj4 : setEntrySet2) {
                                if (((Number) ((Map.Entry) obj4).getValue()).intValue() <= iB1 + 1) {
                                    arrayList2.add(obj4);
                                }
                            }
                            it2 = arrayList2.iterator();
                            if (it2.hasNext()) {
                                next3 = it2.next();
                                if (it2.hasNext()) {
                                    iIntValue3 = ((Number) ((Map.Entry) next3).getValue()).intValue();
                                    do {
                                        next4 = it2.next();
                                        iIntValue4 = ((Number) ((Map.Entry) next4).getValue()).intValue();
                                        if (iIntValue3 < iIntValue4) {
                                            next3 = next4;
                                            iIntValue3 = iIntValue4;
                                        }
                                    } while (it2.hasNext());
                                }
                            } else {
                                next3 = null;
                            }
                            entry2 = (Map.Entry) next3;
                            if (entry2 != null) {
                                str3 = (entry == null && ((Number) entry2.getValue()).intValue() < ((Number) entry.getValue()).intValue()) ? (String) entry.getKey() : (String) entry2.getKey();
                            } else if (entry != null) {
                                str3 = (String) entry.getKey();
                            }
                            if (str3 != null && !str3.equals(e0Var2.A1)) {
                                e0Var2.i5(str3);
                            }
                            str3 = str;
                        } else if (iB1 < (num != null ? num.intValue() : Integer.MAX_VALUE)) {
                            if (!strG4.equals(e0Var2.C0) || !strG4.equals(e0Var2.A1)) {
                                e0Var2.C0 = strG4;
                                e0Var2.i5(strG4);
                            }
                            str3 = strG4;
                        } else {
                            Set setEntrySet3 = linkedHashMap.entrySet();
                            arrayList = new ArrayList();
                            while (r9.hasNext()) {
                                if (((Number) ((Map.Entry) obj3).getValue()).intValue() <= iB1 + 1) {
                                    arrayList.add(obj3);
                                }
                            }
                            it = arrayList.iterator();
                            if (it.hasNext()) {
                                next = null;
                            } else {
                                next = it.next();
                                if (it.hasNext()) {
                                    iIntValue = ((Number) ((Map.Entry) next).getValue()).intValue();
                                    do {
                                        next2 = it.next();
                                        iIntValue2 = ((Number) ((Map.Entry) next2).getValue()).intValue();
                                        if (iIntValue < iIntValue2) {
                                            next = next2;
                                            iIntValue = iIntValue2;
                                        }
                                    } while (it.hasNext());
                                }
                            }
                            entry = (Map.Entry) next;
                            if (entry != null) {
                                str = null;
                            } else {
                                str = null;
                            }
                            if (str != null) {
                                e0Var2.C0 = str;
                            }
                            Set setEntrySet4 = e0Var2.y1.entrySet();
                            arrayList2 = new ArrayList();
                            while (r9.hasNext()) {
                                if (((Number) ((Map.Entry) obj4).getValue()).intValue() <= iB1 + 1) {
                                    arrayList2.add(obj4);
                                }
                            }
                            it2 = arrayList2.iterator();
                            if (it2.hasNext()) {
                                next3 = null;
                            } else {
                                next3 = it2.next();
                                if (it2.hasNext()) {
                                    iIntValue3 = ((Number) ((Map.Entry) next3).getValue()).intValue();
                                    do {
                                        next4 = it2.next();
                                        iIntValue4 = ((Number) ((Map.Entry) next4).getValue()).intValue();
                                        if (iIntValue3 < iIntValue4) {
                                            next3 = next4;
                                            iIntValue3 = iIntValue4;
                                        }
                                    } while (it2.hasNext());
                                }
                            }
                            entry2 = (Map.Entry) next3;
                            if (entry2 != null) {
                                if (entry != null) {
                                    str3 = (String) entry.getKey();
                                }
                            } else if (entry == null) {
                                str3 = (String) entry2.getKey();
                            }
                            if (str3 != null) {
                                e0Var2.i5(str3);
                            }
                            str3 = str;
                        }
                    }
                    if (str3 != null) {
                        ((in.swiggy.dls.dodigitalmenu.databinding.q) obj).D.h(str3);
                    }
                }
                break;
            case 4:
                RecyclerView recyclerView2 = (RecyclerView) obj;
                recyclerView2.getClass();
                int i5 = DineoutRestaurantHighlightWidget.f82769c;
                int iComputeHorizontalScrollOffset = recyclerView2.computeHorizontalScrollOffset();
                int iComputeHorizontalScrollExtent = recyclerView2.computeHorizontalScrollExtent();
                int iComputeHorizontalScrollRange = recyclerView2.computeHorizontalScrollRange();
                in.swiggy.dls.do_component_kit.databinding.w wVar = ((DineoutRestaurantHighlightWidget) obj2).b;
                int dimensionPixelSize = wVar.f10142e.getResources().getDimensionPixelSize(in.swiggy.dls.componentkit.e.dls_ck_dimen_32dp);
                float f2 = iComputeHorizontalScrollOffset / (iComputeHorizontalScrollRange - iComputeHorizontalScrollExtent);
                int width = recyclerView2.getWidth();
                View view = wVar.x;
                view.setTranslationX(f2 * ((width - view.getWidth()) - dimensionPixelSize));
                break;
        }
    }

    public /* synthetic */ j(int i2, Object obj, Object obj2) {
        this.f42238a = i2;
        this.b = obj;
        this.f42239c = obj2;
    }
}
