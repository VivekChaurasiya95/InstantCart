package in.swiggy.android.smart_filters.localsearch;

import androidx.databinding.ObservableArrayList;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableInt;
import androidx.lifecycle.ViewModelKt;
import in.swiggy.android.mvvm.services.k;
import in.swiggy.android.smart_filters.g;
import in.swiggy.android.viewmodels.j;
import in.swiggy.localsearch.text.d;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.collections.a0;
import kotlin.collections.b0;
import kotlin.collections.k0;
import kotlinx.coroutines.n;
import kotlinx.coroutines.u1;

/* JADX INFO: loaded from: classes7.dex */
public final class c extends in.swiggy.android.mvvm.aarch.a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final b f64485d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final g f64486e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final k f64487f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final ObservableArrayList f64488g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final ObservableBoolean f64489h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final ObservableBoolean f64490i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public String f64491j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f64492k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final ObservableInt f64493l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final ObservableBoolean f64494m;
    public u1 n;

    public c(b bVar, g gVar, k kVar) {
        bVar.getClass();
        gVar.getClass();
        kVar.getClass();
        this.f64485d = bVar;
        this.f64486e = gVar;
        this.f64487f = kVar;
        this.f64488g = new ObservableArrayList();
        this.f64489h = new ObservableBoolean(false);
        this.f64490i = new ObservableBoolean(false);
        this.f64491j = "";
        this.f64493l = new ObservableInt(0);
        this.f64494m = new ObservableBoolean(false);
    }

    public static boolean T3(in.swiggy.android.mvvm.base.a aVar, in.swiggy.android.mvvm.base.a aVar2) {
        j jVar = aVar instanceof j ? (j) aVar : null;
        String id = jVar != null ? jVar.getId() : null;
        j jVar2 = aVar2 instanceof j ? (j) aVar2 : null;
        String id2 = jVar2 != null ? jVar2.getId() : null;
        if (id == null || id2 == null) {
            return aVar == aVar2;
        }
        return id.equals(id2) && aVar == aVar2;
    }

    public final void R3() {
        u1 u1Var = this.n;
        if (u1Var != null) {
            u1Var.e(null);
        }
        this.f64488g.clear();
        this.f64489h.f(false);
        this.f64490i.f(false);
        this.f64492k = false;
    }

    public final ObservableBoolean S3() {
        return this.f64489h;
    }

    public final void U3(String str) {
        str.getClass();
        u1 u1Var = this.n;
        if (u1Var != null) {
            u1Var.e(null);
        }
        this.f64491j = str;
        g gVar = this.f64486e;
        gVar.getClass();
        gVar.f64447c = str;
        if (str.length() <= 1 && this.f64492k) {
            W3(CollectionsKt.E0(this.f64485d.f64484e));
        } else if (str.length() == 0) {
            this.f64490i.f(false);
        } else {
            this.n = n.w(ViewModelKt.getViewModelScope(this), null, null, new FilterSuggestionsViewModel$onTextChanged$1(this, str, null), 3);
        }
    }

    public final void V3() {
        ObservableArrayList<in.swiggy.android.mvvm.base.a> observableArrayList = this.f64488g;
        if (observableArrayList.isEmpty()) {
            return;
        }
        this.f64493l.f(this.f64494m.b ? this.f64487f.n(in.swiggy.android.commonsui.ui.g.dimen_8dp) : 0);
        this.f64489h.f(true);
        String str = this.f64491j;
        ArrayList arrayList = new ArrayList();
        for (in.swiggy.android.mvvm.base.a aVar : observableArrayList) {
            aVar.getClass();
            arrayList.add(((j) aVar).f68497j.getTitle());
        }
        this.f64486e.j(str, arrayList);
    }

    public final void W3(List list) {
        int iNextInt;
        T t;
        boolean zIsEmpty = list.isEmpty();
        ObservableBoolean observableBoolean = this.f64490i;
        ObservableArrayList observableArrayList = this.f64488g;
        if (zIsEmpty) {
            observableArrayList.clear();
            if (this.f64491j.length() > 0) {
                observableBoolean.f(true);
                this.f64486e.h();
                return;
            }
            return;
        }
        observableBoolean.f(false);
        List<j> listW0 = CollectionsKt.w0(list, 3);
        ArrayList arrayList = new ArrayList(b0.q(listW0, 10));
        for (j jVar : listW0) {
            jVar.getClass();
            arrayList.add(jVar);
        }
        if (observableArrayList.size() == arrayList.size()) {
            Iterable iterableH = a0.h(observableArrayList);
            if (!(iterableH instanceof Collection) || !((Collection) iterableH).isEmpty()) {
                Iterator it = iterableH.iterator();
                do {
                    if (((kotlin.ranges.j) it).f87490c) {
                        iNextInt = ((k0) it).nextInt();
                        t = observableArrayList.get(iNextInt);
                        t.getClass();
                    }
                } while (T3((in.swiggy.android.mvvm.base.a) t, (in.swiggy.android.mvvm.base.a) arrayList.get(iNextInt)));
            }
            V3();
            return;
        }
        int iMin = Math.min(observableArrayList.size(), arrayList.size());
        for (int i2 = 0; i2 < iMin; i2++) {
            T t2 = observableArrayList.get(i2);
            t2.getClass();
            if (!T3((in.swiggy.android.mvvm.base.a) t2, (in.swiggy.android.mvvm.base.a) arrayList.get(i2))) {
                observableArrayList.set(i2, arrayList.get(i2));
            }
        }
        while (observableArrayList.size() > arrayList.size()) {
            observableArrayList.remove(observableArrayList.size() - 1);
        }
        if (arrayList.size() > iMin) {
            observableArrayList.addAll(CollectionsKt.P(arrayList, iMin));
        }
        V3();
    }

    @Override // in.swiggy.android.mvvm.aarch.a, in.swiggy.android.mvvm.base.a
    public final void init() {
    }

    @Override // androidx.lifecycle.ViewModel
    public final void onCleared() {
        super.onCleared();
        u1 u1Var = this.n;
        if (u1Var != null) {
            u1Var.e(null);
        }
        b bVar = this.f64485d;
        if (bVar != null) {
            d dVar = bVar.f64483d;
            if (dVar != null) {
                dVar.b();
            }
            bVar.f64483d = null;
        }
    }
}
