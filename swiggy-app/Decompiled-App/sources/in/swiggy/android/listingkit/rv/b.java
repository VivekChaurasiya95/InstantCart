package in.swiggy.android.listingkit.rv;

import android.view.View;
import androidx.appcompat.view.menu.e;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.d1;
import in.swiggy.android.listingkit.interfaces.g;
import in.swiggy.android.listingkit.interfaces.l;
import in.swiggy.android.listingkit.interfaces.p;
import in.swiggy.android.listingkit.interfaces.t;
import in.swiggy.android.listingkit.interfaces.u;
import java.lang.ref.WeakReference;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.collections.a0;

/* JADX INFO: loaded from: classes6.dex */
public class b extends l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List f55443a;
    public int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f55444c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final HashSet f55445d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final HashSet f55446e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public WeakReference f55447f;

    public b(List list) {
        list.getClass();
        this.f55443a = list;
        this.b = -1;
        this.f55445d = new HashSet();
        this.f55446e = new HashSet();
    }

    @Override // androidx.recyclerview.widget.f1
    public final void a(View view) {
        view.getClass();
    }

    @Override // androidx.recyclerview.widget.f1
    public final void b(View view) {
        view.getClass();
    }

    @Override // androidx.recyclerview.widget.i1
    public void c(RecyclerView recyclerView, int i2) {
        if (i2 == 0) {
            l(recyclerView);
            this.f55444c = true;
            i(recyclerView);
            m(recyclerView, true);
        }
    }

    @Override // androidx.recyclerview.widget.i1
    public void d(RecyclerView recyclerView, int i2, int i3) {
        if (this.f55444c) {
            List list = this.f55443a;
            boolean z = list instanceof Collection;
            if (!z || !list.isEmpty()) {
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    if (((in.swiggy.android.mvvm.base.a) it.next()) instanceof u) {
                        g(recyclerView);
                        break;
                    }
                }
            }
            if (z && list.isEmpty()) {
                return;
            }
            Iterator it2 = list.iterator();
            while (it2.hasNext()) {
                if (((in.swiggy.android.mvvm.base.a) it2.next()) instanceof p) {
                    h(recyclerView);
                    return;
                }
            }
        }
    }

    @Override // in.swiggy.android.listingkit.interfaces.l
    public void e(RecyclerView recyclerView) {
        recyclerView.getClass();
        l(recyclerView);
        h(recyclerView);
    }

    @Override // in.swiggy.android.listingkit.interfaces.l
    public void f(RecyclerView recyclerView) {
        recyclerView.getClass();
        this.f55447f = new WeakReference(recyclerView);
        recyclerView.addOnAttachStateChangeListener(new e(this, 6));
    }

    public void g(RecyclerView recyclerView) {
        int iB1;
        int iD1;
        View viewC;
        d1 layoutManager = recyclerView.getLayoutManager();
        LinearLayoutManager linearLayoutManager = layoutManager instanceof LinearLayoutManager ? (LinearLayoutManager) layoutManager : null;
        if (linearLayoutManager == null || (iB1 = linearLayoutManager.b1()) > (iD1 = linearLayoutManager.d1())) {
            return;
        }
        while (true) {
            int iJ = j(iB1);
            if (iJ >= 0 && (viewC = linearLayoutManager.C(iB1)) != null) {
                in.swiggy.android.mvvm.base.a aVar = (in.swiggy.android.mvvm.base.a) CollectionsKt.W(iJ, this.f55443a);
                int iF = (int) in.swiggy.android.widget.list.expandable.cta.di.a.F(viewC);
                u uVar = aVar instanceof u ? (u) aVar : null;
                if (uVar != null) {
                    uVar.C1(iF >= 100);
                }
            }
            if (iB1 == iD1) {
                return;
            } else {
                iB1++;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:40:0x007b  */
    public void h(RecyclerView recyclerView) {
        int i2;
        int i3;
        recyclerView.getClass();
        d1 layoutManager = recyclerView.getLayoutManager();
        LinearLayoutManager linearLayoutManager = layoutManager instanceof LinearLayoutManager ? (LinearLayoutManager) layoutManager : null;
        if (linearLayoutManager == null) {
            return;
        }
        int iB1 = linearLayoutManager.b1();
        int iD1 = linearLayoutManager.d1();
        List list = this.f55443a;
        if (iB1 > iD1) {
            i2 = -1;
            break;
        }
        i2 = iB1;
        while (true) {
            int iJ = j(i2);
            if (iJ >= 0) {
                View viewC = linearLayoutManager.C(i2);
                in.swiggy.android.mvvm.base.a aVar = (in.swiggy.android.mvvm.base.a) CollectionsKt.W(iJ, list);
                if (aVar != null && viewC != null && (aVar instanceof p) && ((p) aVar).w() && ((int) in.swiggy.android.widget.list.expandable.cta.di.a.F(viewC)) >= 50) {
                    break;
                }
            }
            if (i2 == iD1) {
                i2 = -1;
                break;
            }
            i2++;
        }
        if (iB1 > iD1) {
            return;
        }
        while (true) {
            int iJ2 = j(iB1);
            if (iJ2 >= 0) {
                View viewC2 = linearLayoutManager.C(iB1);
                in.swiggy.android.mvvm.base.a aVar2 = (in.swiggy.android.mvvm.base.a) CollectionsKt.W(iJ2, list);
                if (aVar2 != null && viewC2 != null && (aVar2 instanceof p)) {
                    p pVar = (p) aVar2;
                    if (pVar.w()) {
                        if (iB1 == i2) {
                            i3 = this.b != 100 ? 0 : 100;
                        }
                        pVar.f3(i3);
                    }
                }
            }
            if (iB1 == iD1) {
                return;
            } else {
                iB1++;
            }
        }
    }

    public void i(RecyclerView recyclerView) {
        d1 layoutManager = recyclerView.getLayoutManager();
        LinearLayoutManager linearLayoutManager = layoutManager instanceof LinearLayoutManager ? (LinearLayoutManager) layoutManager : null;
        if (linearLayoutManager != null) {
            int i2 = 0;
            for (Object obj : this.f55443a) {
                int i3 = i2 + 1;
                if (i2 < 0) {
                    a0.p();
                    throw null;
                }
                in.swiggy.android.mvvm.base.a aVar = (in.swiggy.android.mvvm.base.a) obj;
                if (aVar instanceof u) {
                    View viewC = linearLayoutManager.C(i2);
                    if (viewC != null) {
                        ((u) aVar).C1(((int) in.swiggy.android.widget.list.expandable.cta.di.a.F(viewC)) >= 100);
                    } else {
                        ((u) aVar).C1(false);
                    }
                }
                i2 = i3;
            }
        }
    }

    public final int j(int i2) {
        if (i2 != -1) {
            List list = this.f55443a;
            if (!list.isEmpty()) {
                return i2 % list.size();
            }
        }
        return -1;
    }

    public void k() {
        RecyclerView recyclerView;
        WeakReference weakReference = this.f55447f;
        if (weakReference == null || (recyclerView = (RecyclerView) weakReference.get()) == null) {
            return;
        }
        h(recyclerView);
    }

    public void l(RecyclerView recyclerView) {
        recyclerView.getClass();
        d1 layoutManager = recyclerView.getLayoutManager();
        LinearLayoutManager linearLayoutManager = layoutManager instanceof LinearLayoutManager ? (LinearLayoutManager) layoutManager : null;
        if (linearLayoutManager != null) {
            int iY0 = linearLayoutManager.Y0();
            int iC1 = linearLayoutManager.c1();
            HashSet hashSet = this.f55446e;
            if (iY0 <= iC1) {
                while (true) {
                    int iJ = j(iY0);
                    if (iJ >= 0) {
                        in.swiggy.android.mvvm.base.a aVar = (in.swiggy.android.mvvm.base.a) this.f55443a.get(iJ);
                        if (aVar instanceof u) {
                            ((u) aVar).C1(true);
                            hashSet.add(aVar);
                        }
                    }
                    if (iY0 == iC1) {
                        break;
                    } else {
                        iY0++;
                    }
                }
            }
            HashSet hashSet2 = this.f55445d;
            for (g gVar : CollectionsKt.t0(hashSet2, hashSet)) {
                u uVar = gVar instanceof u ? (u) gVar : null;
                if (uVar != null) {
                    uVar.C1(false);
                }
            }
            hashSet2.clear();
            hashSet2.addAll(hashSet);
            hashSet.clear();
        }
    }

    public final void m(RecyclerView recyclerView, boolean z) {
        int iB1;
        int iD1;
        d1 layoutManager = recyclerView.getLayoutManager();
        LinearLayoutManager linearLayoutManager = layoutManager instanceof LinearLayoutManager ? (LinearLayoutManager) layoutManager : null;
        if (linearLayoutManager == null || (iB1 = linearLayoutManager.b1()) > (iD1 = linearLayoutManager.d1())) {
            return;
        }
        while (true) {
            int iJ = j(iB1);
            if (iJ >= 0) {
                in.swiggy.android.mvvm.base.a aVar = (in.swiggy.android.mvvm.base.a) this.f55443a.get(iJ);
                if (aVar instanceof t) {
                    if (z) {
                        ((t) aVar).a0();
                    } else {
                        ((t) aVar).z0();
                    }
                }
            }
            if (iB1 == iD1) {
                return;
            } else {
                iB1++;
            }
        }
    }

    public final void n(boolean z) {
        RecyclerView recyclerView;
        WeakReference weakReference = this.f55447f;
        if (weakReference == null || (recyclerView = (RecyclerView) weakReference.get()) == null) {
            return;
        }
        m(recyclerView, z);
    }
}
