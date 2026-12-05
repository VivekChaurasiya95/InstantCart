package in.swiggy.android.feature.print.viewmodels;

import androidx.databinding.ObservableArrayList;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableInt;
import androidx.lifecycle.ViewModelKt;
import in.swiggy.android.analytics.utils.EventType;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.collections.p0;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.u1;

/* JADX INFO: loaded from: classes6.dex */
public final class r extends in.swiggy.android.mvvm.aarch.a implements in.swiggy.android.feature.print.interfaces.a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final androidx.constraintlayout.core.motion.utils.f f49830d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final in.swiggy.android.feature.print.c f49831e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final in.swiggy.android.feature.print.interfaces.a f49832f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final dagger.a f49833g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final ObservableArrayList f49834h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f49835i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public in.swiggy.android.feature.print.model.b f49836j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public u1 f49837k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final ObservableInt f49838l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final ObservableBoolean f49839m;
    public final ObservableBoolean n;

    public r(androidx.constraintlayout.core.motion.utils.f fVar, in.swiggy.android.feature.print.c cVar, in.swiggy.android.feature.print.interfaces.a aVar, dagger.a aVar2) {
        fVar.getClass();
        cVar.getClass();
        aVar.getClass();
        this.f49830d = fVar;
        this.f49831e = cVar;
        this.f49832f = aVar;
        this.f49833g = aVar2;
        this.f49834h = new ObservableArrayList();
        this.f49838l = new ObservableInt(8);
        this.f49839m = new ObservableBoolean(false);
        this.n = new ObservableBoolean(true);
    }

    public static String S3(LinkedHashMap linkedHashMap) {
        Collection collectionValues = linkedHashMap.values();
        collectionValues.getClass();
        ArrayList arrayList = new ArrayList();
        Iterator it = collectionValues.iterator();
        while (it.hasNext()) {
            String strB = in.swiggy.android.print.q.b(((in.swiggy.android.tejas.feature.print.a) it.next()).c());
            if (strB != null) {
                arrayList.add(strB);
            }
        }
        return in.swiggy.android.print.q.d(arrayList);
    }

    public static boolean T3(String str, in.swiggy.android.feature.print.model.k kVar) {
        Object next;
        if (kVar == null) {
            return false;
        }
        Iterator it = kVar.f49742a.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!Intrinsics.e(((in.swiggy.android.feature.print.model.b) next).b.a(), str));
        in.swiggy.android.feature.print.model.b bVar = (in.swiggy.android.feature.print.model.b) next;
        if (bVar == null) {
            return false;
        }
        ArrayList<in.swiggy.android.feature.print.model.a> arrayList = bVar.f49734a;
        if (arrayList.isEmpty()) {
            return false;
        }
        for (in.swiggy.android.feature.print.model.a aVar : arrayList) {
            if ((aVar.f49730c instanceof l) && (aVar.f49733f instanceof in.swiggy.android.feature.print.model.f)) {
                return true;
            }
        }
        return false;
    }

    public final void R3() {
        u1 u1Var = this.f49837k;
        if (u1Var != null) {
            u1Var.e(null);
        }
        this.f49837k = kotlinx.coroutines.n.w(ViewModelKt.getViewModelScope(this), null, null, new PrintConfigurationControllersViewModel$checkAndUpdateCheckboxVisibility$1(this, null), 3);
    }

    public final void U3(boolean z) {
        String strA;
        in.swiggy.android.tejas.feature.print.c cVarA;
        in.swiggy.android.tejas.print.data.o oVar;
        this.f49839m.f(z);
        in.swiggy.android.feature.print.c cVar = this.f49831e;
        LinkedHashMap linkedHashMap = cVar.f49719f;
        LinkedHashMap linkedHashMap2 = cVar.f49719f;
        if (z) {
            this.n.f(false);
            Object obj = this.f49833g.get();
            obj.getClass();
            in.swiggy.android.feature.print.b.d((in.swiggy.android.feature.print.b) obj, EventType.CLICK, "store-menu-print-customize-instamart", "click-apply-customization-alldocs", p0.g(new Pair("doc_type", S3(linkedHashMap)), new Pair("total_no_of_docs", String.valueOf(linkedHashMap.size()))), 8);
            in.swiggy.android.feature.print.model.b bVar = this.f49836j;
            if (bVar == null || (oVar = bVar.b) == null || (strA = oVar.a()) == null) {
                Set setKeySet = linkedHashMap2.keySet();
                setKeySet.getClass();
                strA = (String) CollectionsKt.V(setKeySet);
                if (strA == null) {
                    strA = "";
                }
            }
            in.swiggy.android.tejas.feature.print.a aVar = (in.swiggy.android.tejas.feature.print.a) linkedHashMap2.get(strA);
            if (aVar == null || (cVarA = aVar.a()) == null) {
                return;
            }
            boolean zT3 = T3(strA, cVar.f49717d);
            LinkedHashMap linkedHashMap3 = new LinkedHashMap();
            for (Map.Entry entry : linkedHashMap2.entrySet()) {
                String str = (String) entry.getKey();
                in.swiggy.android.tejas.feature.print.a aVar2 = (in.swiggy.android.tejas.feature.print.a) entry.getValue();
                if (!Intrinsics.e(str, strA) && aVar2.a() != null) {
                    ArrayList arrayList = new ArrayList();
                    in.swiggy.android.tejas.feature.print.c cVarA2 = aVar2.a();
                    if (cVarA2 == null || cVarA2.b() != cVarA.b()) {
                        in.swiggy.android.feature.print.model.c cVar2 = new in.swiggy.android.feature.print.model.c(cVarA.b());
                        cVar.d(str, cVar2);
                        arrayList.add(cVar2);
                    }
                    in.swiggy.android.tejas.feature.print.c cVarA3 = aVar2.a();
                    if (!Intrinsics.e(cVarA3 != null ? cVarA3.c() : null, cVarA.c())) {
                        in.swiggy.android.feature.print.model.d dVar = new in.swiggy.android.feature.print.model.d(cVarA.c());
                        cVar.d(str, dVar);
                        arrayList.add(dVar);
                    }
                    in.swiggy.android.tejas.feature.print.c cVarA4 = aVar2.a();
                    if (!Intrinsics.e(cVarA4 != null ? cVarA4.e() : null, cVarA.e())) {
                        in.swiggy.android.feature.print.model.e eVar = new in.swiggy.android.feature.print.model.e(cVarA.e());
                        cVar.d(str, eVar);
                        arrayList.add(eVar);
                    }
                    in.swiggy.android.tejas.feature.print.c cVarA5 = aVar2.a();
                    if ((cVarA5 == null || cVarA5.d() != cVarA.d()) && zT3) {
                        in.swiggy.android.feature.print.model.f fVar = new in.swiggy.android.feature.print.model.f(cVarA.d());
                        cVar.d(str, fVar);
                        arrayList.add(fVar);
                    }
                    if (!arrayList.isEmpty()) {
                        linkedHashMap3.put(str, arrayList);
                    }
                }
            }
            if (linkedHashMap3.isEmpty()) {
                R3();
            } else {
                this.f49832f.Z1(linkedHashMap3);
            }
        }
    }

    public final void V3(in.swiggy.android.feature.print.model.b bVar) {
        this.f49836j = bVar;
        ArrayList arrayList = new ArrayList();
        int i2 = 0;
        for (Object obj : bVar.f49734a) {
            int i3 = i2 + 1;
            if (i2 < 0) {
                kotlin.collections.a0.p();
                throw null;
            }
            in.swiggy.android.mvvm.base.a aVarH = this.f49830d.h((in.swiggy.android.feature.print.model.a) obj, i2);
            aVarH.getClass();
            d dVar = (d) aVarH;
            dVar.x = new q(this);
            arrayList.add(dVar);
            i2 = i3;
        }
        ObservableArrayList observableArrayList = this.f49834h;
        observableArrayList.clear();
        observableArrayList.addAll(arrayList);
    }

    @Override // in.swiggy.android.feature.print.interfaces.a
    public final void i1(in.swiggy.android.feature.print.model.k kVar) {
        kVar.getClass();
        ArrayList arrayList = kVar.f49742a;
        int size = arrayList.size() - 1;
        if (this.f49835i > size) {
            this.f49835i = size;
        }
        V3((in.swiggy.android.feature.print.model.b) arrayList.get(this.f49835i));
    }

    @Override // androidx.lifecycle.ViewModel
    public final void onCleared() {
        super.onCleared();
        u1 u1Var = this.f49837k;
        if (u1Var != null) {
            u1Var.e(null);
        }
        this.f49837k = null;
    }

    @Override // in.swiggy.android.feature.print.interfaces.a
    public final void x1(String str, in.swiggy.android.feature.print.model.i iVar) {
        str.getClass();
        iVar.getClass();
        R3();
    }
}
