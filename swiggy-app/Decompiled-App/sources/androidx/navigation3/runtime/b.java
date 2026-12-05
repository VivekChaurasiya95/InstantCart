package androidx.navigation3.runtime;

import android.content.Context;
import androidx.compose.runtime.c0;
import androidx.compose.runtime.h1;
import androidx.core.view.o;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.google.android.gms.maps.MapView;
import in.swiggy.android.compose.search.navigation.s;
import in.swiggy.android.compose.search.state.l;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.RandomAccess;
import java.util.Set;
import kotlin.collections.CollectionsKt;
import kotlin.collections.b0;

/* JADX INFO: loaded from: classes3.dex */
public final class b implements c0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f11120a;
    public final /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f11121c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f11122d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f11123e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Object f11124f;

    public b(h1 h1Var, l lVar, LifecycleOwner lifecycleOwner, s sVar, in.swiggy.android.compose.search.navigation.c0 c0Var) {
        this.f11120a = 2;
        this.f11123e = h1Var;
        this.b = lVar;
        this.f11121c = lifecycleOwner;
        this.f11122d = sVar;
        this.f11124f = c0Var;
    }

    @Override // androidx.compose.runtime.c0
    public final void dispose() {
        ArrayList arrayList;
        int i2 = this.f11120a;
        Object obj = this.f11124f;
        Object obj2 = this.f11122d;
        Object obj3 = this.f11121c;
        Object obj4 = this.b;
        Object obj5 = this.f11123e;
        switch (i2) {
            case 0:
                List list = (List) ((h1) obj5).getValue();
                if (list instanceof RandomAccess) {
                    arrayList = new ArrayList(list.size());
                    int size = list.size();
                    for (int i3 = 0; i3 < size; i3++) {
                        arrayList.add(((g) list.get(i3)).b);
                    }
                } else {
                    List list2 = list;
                    arrayList = new ArrayList(b0.q(list2, 10));
                    Iterator it = list2.iterator();
                    while (it.hasNext()) {
                        arrayList.add(((g) it.next()).b);
                    }
                }
                if ((arrayList.contains(obj4) ? false : ((Set) obj3).remove(obj4)) && !((Set) obj2).contains(obj4)) {
                    List list3 = (List) ((h1) obj).getValue();
                    if (!(list3 instanceof RandomAccess)) {
                        Iterator it2 = CollectionsKt.n0(list3).iterator();
                        while (it2.hasNext()) {
                            ((h) it2.next()).getOnPop$navigation3_runtime().invoke(obj4);
                        }
                    } else {
                        int size2 = list3.size() - 1;
                        if (size2 >= 0) {
                            while (true) {
                                int i4 = size2 - 1;
                                ((h) list3.get(size2)).getOnPop$navigation3_runtime().invoke(obj4);
                                if (i4 >= 0) {
                                    size2 = i4;
                                }
                            }
                        }
                    }
                    break;
                }
                break;
            case 1:
                ((Lifecycle) obj4).removeObserver((o) obj3);
                ((Context) obj2).unregisterComponentCallbacks((com.google.maps.android.compose.i) obj5);
                MapView mapView = (MapView) obj;
                mapView.c();
                mapView.removeAllViews();
                break;
            default:
                ((h1) obj5).setValue(Boolean.FALSE);
                l lVar = (l) obj4;
                lVar.C = false;
                lVar.f37525m.k();
                lVar.u4();
                ((LifecycleOwner) obj3).getLifecycle().removeObserver((s) obj2);
                in.swiggy.android.commonapp.search.compose.analytics.a aVar = ((in.swiggy.android.compose.search.navigation.c0) obj).f36346g;
                if (aVar.f31377d) {
                    aVar.f31377d = false;
                    aVar.b.b("search-pl");
                    break;
                }
                break;
        }
    }

    public /* synthetic */ b(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, int i2) {
        this.f11120a = i2;
        this.b = obj;
        this.f11121c = obj2;
        this.f11122d = obj3;
        this.f11123e = obj4;
        this.f11124f = obj5;
    }
}
