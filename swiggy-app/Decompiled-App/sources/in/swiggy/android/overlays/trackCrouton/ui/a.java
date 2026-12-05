package in.swiggy.android.overlays.trackCrouton.ui;

import androidx.compose.foundation.w;
import androidx.concurrent.futures.q;
import androidx.databinding.ObservableField;
import androidx.lifecycle.MutableLiveData;
import in.swiggy.android.commons.utils.p;
import in.swiggy.android.overlays.i;
import in.swiggy.dls.common_component_kit.view.dotIndicator.model.e;
import in.swiggy.dls.common_component_kit.view.dotIndicator.model.f;
import in.swiggy.dls.componentkit.d;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Set;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.g1;
import kotlinx.coroutines.n;
import kotlinx.coroutines.u1;

/* JADX INFO: loaded from: classes.dex */
public final class a {
    public final w A;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final i f61557a;
    public final Function2 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f61558c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final in.swiggy.android.croutonFramework.a f61559d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final ObservableField f61560e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final LinkedHashMap f61561f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final MutableLiveData f61562g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final MutableLiveData f61563h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final MutableLiveData f61564i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final MutableLiveData f61565j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final ObservableField f61566k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f61567l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final MutableLiveData f61568m;
    public final MutableLiveData n;
    public final MutableLiveData o;
    public final MutableLiveData p;
    public final MutableLiveData q;
    public final MutableLiveData r;
    public final MutableLiveData s;
    public final MutableLiveData t;
    public final ObservableField u;
    public u1 v;
    public final q w;
    public final Function2 x;
    public final in.swiggy.android.overlays.trackCrouton.b y;
    public final LinkedHashMap z;

    public a(i iVar, q qVar, Function2 function2, in.swiggy.android.overlays.trackCrouton.b bVar, boolean z, in.swiggy.android.croutonFramework.a aVar) {
        iVar.getClass();
        iVar.getClass();
        this.f61557a = iVar;
        this.b = function2;
        this.f61558c = z;
        this.f61559d = aVar;
        this.f61560e = new ObservableField(Boolean.FALSE);
        this.f61561f = new LinkedHashMap();
        MutableLiveData mutableLiveData = new MutableLiveData(0);
        this.f61562g = mutableLiveData;
        this.f61563h = mutableLiveData;
        MutableLiveData mutableLiveData2 = new MutableLiveData();
        this.f61564i = mutableLiveData2;
        this.f61565j = mutableLiveData2;
        this.f61566k = new ObservableField(0);
        this.f61567l = -1;
        MutableLiveData mutableLiveData3 = new MutableLiveData(0);
        this.f61568m = mutableLiveData3;
        this.n = mutableLiveData3;
        MutableLiveData mutableLiveData4 = new MutableLiveData();
        this.o = mutableLiveData4;
        this.p = mutableLiveData4;
        MutableLiveData mutableLiveData5 = new MutableLiveData();
        this.q = mutableLiveData5;
        this.r = mutableLiveData5;
        MutableLiveData mutableLiveData6 = new MutableLiveData();
        this.s = mutableLiveData6;
        this.t = mutableLiveData6;
        this.u = new ObservableField();
        this.w = qVar;
        this.x = function2;
        this.y = bVar;
        this.z = new LinkedHashMap();
        this.A = new w(this, 27);
    }

    public final void a(ArrayList arrayList) {
        LinkedHashMap linkedHashMap = this.f61561f;
        Set setKeySet = linkedHashMap.keySet();
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : setKeySet) {
            String str = (String) obj;
            if (!arrayList.isEmpty()) {
                Iterator it = arrayList.iterator();
                do {
                    if (it.hasNext()) {
                    }
                } while (!Intrinsics.e(((in.swiggy.android.overlays.trackCrouton.dataSource.a) it.next()).f61458a, str));
            }
            arrayList2.add(obj);
        }
        Iterator it2 = arrayList2.iterator();
        while (it2.hasNext()) {
            linkedHashMap.remove((String) it2.next());
        }
        if (arrayList2.isEmpty()) {
            return;
        }
        this.f61564i.setValue(CollectionsKt.E0(linkedHashMap.values()));
        this.f61562g.setValue(Integer.valueOf(linkedHashMap.size()));
        e();
    }

    public final b b(String str) {
        str.getClass();
        b bVar = (b) this.f61561f.get(str);
        if (bVar != null) {
            return bVar;
        }
        return new b(str, this.f61558c, this.f61559d, Intrinsics.e(this.f61560e.b, Boolean.TRUE));
    }

    public final void c(String str, boolean z) {
        str.getClass();
        LinkedHashMap linkedHashMap = this.f61561f;
        if (linkedHashMap.size() <= 1) {
            this.y.invoke();
            return;
        }
        int size = (this.f61567l + 1) % linkedHashMap.size();
        LinkedHashMap linkedHashMap2 = this.z;
        p.c((g1) linkedHashMap2.get(str));
        linkedHashMap2.put(str, n.w(this.w, null, null, new HomeTrackCroutonData$onDismiss$1(z, this, size, str, null), 3));
    }

    public final void d() {
        u1 u1Var = this.v;
        if (u1Var != null) {
            u1Var.e(null);
        }
        this.v = null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void e() {
        if (this.f61567l != 0) {
            this.b.invoke(0, CollectionsKt.R(this.f61561f.keySet(), 0));
        }
        this.f61567l = 0;
        this.f61568m.setValue(0);
        Integer num = (Integer) this.f61562g.getValue();
        int iIntValue = num != null ? num.intValue() : 0;
        int i2 = d.dls_ck_black_02060c_45;
        i iVar = this.f61557a;
        e eVar = new e(iVar.a(i2), 6.0f, 0.45f, 48);
        float f2 = 4.0f;
        float f3 = 0.3f;
        int i3 = 56;
        e eVar2 = new e(iVar.a(d.dls_ck_black_02060c_30), f2, f3, i3);
        this.u.f(new f(iIntValue, 3, 4.0f, Boolean.FALSE, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 0, 0, eVar, new e(iVar.a(d.dls_ck_black_02060c_30), f2, f3, i3), eVar2, true, 144));
    }

    public final void f() {
        u1 u1Var = this.v;
        if (u1Var != null) {
            u1Var.e(null);
        }
        if (this.f61561f.size() <= 1) {
            return;
        }
        this.v = n.w(this.w, null, null, new HomeTrackCroutonData$startAutoScroll$1(this, null), 3);
    }

    public final void g(b bVar, String str) {
        LinkedHashMap linkedHashMap = this.f61561f;
        if (linkedHashMap.containsKey(str)) {
            return;
        }
        linkedHashMap.put(str, bVar);
        this.f61562g.setValue(Integer.valueOf(linkedHashMap.size()));
        this.f61564i.setValue(CollectionsKt.E0(linkedHashMap.values()));
        e();
    }
}
