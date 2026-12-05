package in.swiggy.android.listingkit.rv;

import android.view.View;
import androidx.appcompat.view.menu.e;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.d1;
import in.swiggy.android.listingkit.interfaces.g;
import in.swiggy.android.listingkit.interfaces.p;
import in.swiggy.android.listingkit.interfaces.u;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.collections.a0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class c extends b {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public e f55448g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f55449h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f55450i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f55451j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f55452k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final HashMap f55453l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final HashMap f55454m;
    public in.swiggy.android.menupage.service.a n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(ArrayList arrayList) {
        super(arrayList);
        arrayList.getClass();
        this.f55450i = true;
        this.f55453l = new HashMap();
        this.f55454m = new HashMap();
    }

    @Override // in.swiggy.android.listingkit.rv.b, androidx.recyclerview.widget.i1
    public final void c(RecyclerView recyclerView, int i2) {
        if (i2 != 0) {
            in.swiggy.android.menupage.service.a aVar = this.n;
            if (aVar != null) {
                aVar.invoke(Integer.valueOf(i2));
            }
            this.f55444c = false;
            m(recyclerView, false);
        }
        super.c(recyclerView, i2);
        if (i2 == 0) {
            p();
            if (this.f55452k) {
                h(recyclerView);
            }
            in.swiggy.android.menupage.service.a aVar2 = this.n;
            if (aVar2 != null) {
                aVar2.invoke(Integer.valueOf(i2));
            }
        }
    }

    @Override // in.swiggy.android.listingkit.rv.b, androidx.recyclerview.widget.i1
    public final void d(RecyclerView recyclerView, int i2, int i3) {
        if (this.f55444c) {
            p();
            if (this.f55451j) {
                g(recyclerView);
            }
            p();
            if (this.f55452k) {
                h(recyclerView);
            }
        }
    }

    @Override // in.swiggy.android.listingkit.rv.b, in.swiggy.android.listingkit.interfaces.l
    public final void e(RecyclerView recyclerView) {
        recyclerView.getClass();
        this.f55450i = true;
        this.f55453l.clear();
        this.f55454m.clear();
        q(recyclerView);
    }

    @Override // in.swiggy.android.listingkit.rv.b, in.swiggy.android.listingkit.interfaces.l
    public final void f(RecyclerView recyclerView) {
        View.OnAttachStateChangeListener onAttachStateChangeListener;
        recyclerView.getClass();
        WeakReference weakReference = this.f55447f;
        RecyclerView recyclerView2 = weakReference != null ? (RecyclerView) weakReference.get() : null;
        HashMap map = this.f55454m;
        HashMap map2 = this.f55453l;
        if (recyclerView2 == recyclerView) {
            this.f55450i = true;
            map2.clear();
            map.clear();
            q(recyclerView);
            return;
        }
        if (recyclerView2 != null && (onAttachStateChangeListener = this.f55448g) != null) {
            recyclerView2.removeOnAttachStateChangeListener(onAttachStateChangeListener);
        }
        this.f55447f = new WeakReference(recyclerView);
        e eVar = new e(this, 7);
        this.f55448g = eVar;
        recyclerView.addOnAttachStateChangeListener(eVar);
        this.f55450i = true;
        map2.clear();
        map.clear();
        q(recyclerView);
    }

    @Override // in.swiggy.android.listingkit.rv.b
    public final void g(RecyclerView recyclerView) {
        View viewC;
        d1 layoutManager = recyclerView.getLayoutManager();
        LinearLayoutManager linearLayoutManager = layoutManager instanceof LinearLayoutManager ? (LinearLayoutManager) layoutManager : null;
        if (linearLayoutManager == null) {
            return;
        }
        int iB1 = linearLayoutManager.b1();
        int iD1 = linearLayoutManager.d1();
        if (iB1 == -1 || iD1 == -1 || iD1 < iB1 || iB1 > iD1) {
            return;
        }
        while (true) {
            int iJ = j(iB1);
            if (iJ >= 0 && (viewC = linearLayoutManager.C(iB1)) != null) {
                in.swiggy.android.mvvm.base.a aVar = (in.swiggy.android.mvvm.base.a) CollectionsKt.W(iJ, this.f55443a);
                o(aVar instanceof u ? (u) aVar : null, iJ, ((int) in.swiggy.android.widget.list.expandable.cta.di.a.F(viewC)) >= 80);
            }
            if (iB1 == iD1) {
                return;
            } else {
                iB1++;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:32:0x0057 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:33:0x0059 A[LOOP:0: B:16:0x002a->B:33:0x0059, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:49:0x0082  */
    /* JADX WARN: Code duplicated, block: B:59:0x005c A[EDGE_INSN: B:59:0x005c->B:34:0x005c BREAK  A[LOOP:0: B:16:0x002a->B:33:0x0059], SYNTHETIC] */
    @Override // in.swiggy.android.listingkit.rv.b
    public final void h(RecyclerView recyclerView) {
        int i2;
        View viewC;
        recyclerView.getClass();
        d1 layoutManager = recyclerView.getLayoutManager();
        LinearLayoutManager linearLayoutManager = layoutManager instanceof LinearLayoutManager ? (LinearLayoutManager) layoutManager : null;
        if (linearLayoutManager == null) {
            return;
        }
        int iB1 = linearLayoutManager.b1();
        int iD1 = linearLayoutManager.d1();
        int i3 = -1;
        if (iB1 == -1 || iD1 == -1 || iD1 < iB1) {
            return;
        }
        List list = this.f55443a;
        if (iB1 <= iD1) {
            int i4 = iB1;
            while (true) {
                int iJ = j(i4);
                if (iJ >= 0 && (viewC = linearLayoutManager.C(i4)) != null) {
                    Object objW = CollectionsKt.W(iJ, list);
                    p pVar = objW instanceof p ? (p) objW : null;
                    if (pVar == null || !pVar.w() || ((int) in.swiggy.android.widget.list.expandable.cta.di.a.F(viewC)) < 80) {
                        if (i4 != iD1) {
                            break;
                            break;
                        }
                        i4++;
                    } else {
                        i3 = iJ;
                        break;
                    }
                } else if (i4 != iD1) {
                    break;
                } else {
                    i4++;
                }
            }
        }
        if (iB1 > iD1) {
            return;
        }
        while (true) {
            int iJ2 = j(iB1);
            if (iJ2 >= 0) {
                Object objW2 = CollectionsKt.W(iJ2, list);
                p pVar2 = objW2 instanceof p ? (p) objW2 : null;
                if (pVar2 != null && pVar2.w()) {
                    if (iJ2 == i3) {
                        i2 = this.b != 100 ? 0 : 100;
                    }
                    Integer numValueOf = Integer.valueOf(iJ2);
                    HashMap map = this.f55454m;
                    Integer num = (Integer) map.get(numValueOf);
                    if (num == null || num.intValue() != i2) {
                        map.put(Integer.valueOf(iJ2), Integer.valueOf(i2));
                        pVar2.f3(i2);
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

    @Override // in.swiggy.android.listingkit.rv.b
    public final void i(RecyclerView recyclerView) {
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
                        o((u) aVar, i2, ((int) in.swiggy.android.widget.list.expandable.cta.di.a.F(viewC)) >= 80);
                    } else {
                        o((u) aVar, i2, false);
                    }
                }
                i2 = i3;
            }
        }
    }

    @Override // in.swiggy.android.listingkit.rv.b
    public final void k() {
        RecyclerView recyclerView;
        WeakReference weakReference = this.f55447f;
        if (weakReference == null || (recyclerView = (RecyclerView) weakReference.get()) == null) {
            return;
        }
        l(recyclerView);
        p();
        if (this.f55451j) {
            i(recyclerView);
        }
        p();
        if (this.f55452k) {
            h(recyclerView);
        }
    }

    @Override // in.swiggy.android.listingkit.rv.b
    public final void l(RecyclerView recyclerView) {
        View viewC;
        recyclerView.getClass();
        d1 layoutManager = recyclerView.getLayoutManager();
        LinearLayoutManager linearLayoutManager = layoutManager instanceof LinearLayoutManager ? (LinearLayoutManager) layoutManager : null;
        if (linearLayoutManager != null) {
            int iB1 = linearLayoutManager.b1();
            int iD1 = linearLayoutManager.d1();
            if (iB1 == -1 || iD1 == -1 || iD1 < iB1) {
                return;
            }
            List list = this.f55443a;
            HashSet hashSet = this.f55446e;
            if (iB1 <= iD1) {
                while (true) {
                    int iJ = j(iB1);
                    if (iJ >= 0 && (viewC = linearLayoutManager.C(iB1)) != null) {
                        int iF = (int) in.swiggy.android.widget.list.expandable.cta.di.a.F(viewC);
                        in.swiggy.android.mvvm.base.a aVar = (in.swiggy.android.mvvm.base.a) list.get(iJ);
                        if ((aVar instanceof u) && iF >= 80) {
                            o((u) aVar, iJ, true);
                            hashSet.add(aVar);
                        }
                    }
                    if (iB1 == iD1) {
                        break;
                    } else {
                        iB1++;
                    }
                }
            }
            HashSet hashSet2 = this.f55445d;
            for (g gVar : CollectionsKt.t0(hashSet2, hashSet)) {
                Iterator it = list.iterator();
                int i2 = 0;
                while (true) {
                    if (!it.hasNext()) {
                        i2 = -1;
                        break;
                    } else if (((in.swiggy.android.mvvm.base.a) it.next()) == gVar) {
                        break;
                    } else {
                        i2++;
                    }
                }
                if (i2 >= 0) {
                    o(gVar instanceof u ? (u) gVar : null, i2, false);
                } else {
                    u uVar = gVar instanceof u ? (u) gVar : null;
                    if (uVar != null) {
                        uVar.C1(false);
                    }
                }
            }
            hashSet2.clear();
            hashSet2.addAll(hashSet);
            hashSet.clear();
        }
    }

    public final void o(u uVar, int i2, boolean z) {
        if (uVar == null) {
            return;
        }
        Integer numValueOf = Integer.valueOf(i2);
        HashMap map = this.f55453l;
        if (Intrinsics.e((Boolean) map.get(numValueOf), Boolean.valueOf(z))) {
            return;
        }
        map.put(Integer.valueOf(i2), Boolean.valueOf(z));
        uVar.C1(z);
    }

    public final void p() {
        boolean z;
        if (this.f55450i) {
            List list = this.f55443a;
            boolean z2 = list instanceof Collection;
            boolean z3 = true;
            if (!z2 || !list.isEmpty()) {
                Iterator it = list.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        z = false;
                        break;
                    } else if (((in.swiggy.android.mvvm.base.a) it.next()) instanceof u) {
                        z = true;
                        break;
                    }
                }
            } else {
                z = false;
                break;
            }
            this.f55451j = z;
            if (z2 && list.isEmpty()) {
                z3 = false;
            } else {
                Iterator it2 = list.iterator();
                while (it2.hasNext()) {
                    if (((in.swiggy.android.mvvm.base.a) it2.next()) instanceof p) {
                    }
                }
                z3 = false;
            }
            this.f55452k = z3;
            this.f55450i = false;
        }
    }

    public final void q(RecyclerView recyclerView) {
        if (this.f55449h) {
            return;
        }
        this.f55449h = true;
        recyclerView.post(new in.swiggy.android.imPdp.views.g(8, this, recyclerView));
    }
}
