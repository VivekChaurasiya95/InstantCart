package in.swiggy.android.adapter;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.databinding.h;
import androidx.databinding.z;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.p;
import androidx.recyclerview.widget.t;
import androidx.recyclerview.widget.v0;
import androidx.recyclerview.widget.w1;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.commons.utils.w;
import in.swiggy.android.dls.theme.ThemeColorMode;
import in.swiggy.android.filters.databinding.f;
import in.swiggy.android.mvvm.home.e1;
import in.swiggy.android.mvvm.k;
import in.swiggy.android.view.filtergroup.e;
import in.swiggy.android.view.filtergroup.j;
import in.swiggy.android.view.filtergroup.r;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.EmptyList;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.m;
import kotlinx.coroutines.n;
import kotlinx.coroutines.o0;

/* JADX INFO: loaded from: classes3.dex */
public final class b extends v0 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final HashMap f29928d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final in.swiggy.android.commonsui.rv.c f29929e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public WeakReference f29930f = new WeakReference(null);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public List f29931g = EmptyList.f87280a;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f29932h = true;

    public b(HashMap map, in.swiggy.android.commonsui.rv.c cVar) {
        this.f29928d = map;
        this.f29929e = cVar;
    }

    @Override // androidx.recyclerview.widget.v0
    public final int e() {
        return this.f29931g.size();
    }

    @Override // androidx.recyclerview.widget.v0
    public final int g(int i2) {
        r rVar = (r) this.f29931g.get(i2);
        int i3 = k.empty_row;
        Class<?> cls = rVar.getClass();
        HashMap map = this.f29928d;
        if (!map.containsKey(cls)) {
            w.l("FilterAdapter", new Exception("Map does not contain item"));
            return i3;
        }
        Object obj = map.get(rVar.getClass());
        obj.getClass();
        return ((in.swiggy.android.mvvm.recyclerview.adapter.a) obj).b;
    }

    @Override // androidx.recyclerview.widget.v0
    public final void m(RecyclerView recyclerView) {
        this.f29930f = new WeakReference(recyclerView);
    }

    @Override // androidx.recyclerview.widget.v0
    public final void n(w1 w1Var, int i2) {
        a aVar = (a) w1Var;
        r rVar = (r) this.f29931g.get(i2);
        in.swiggy.android.mvvm.recyclerview.adapter.a aVar2 = (in.swiggy.android.mvvm.recyclerview.adapter.a) this.f29928d.get(rVar.getClass());
        if (aVar2 != null) {
            int i3 = aVar2.f57892a;
            z zVar = aVar.u;
            if (zVar instanceof in.swiggy.android.filters.databinding.c) {
                ((in.swiggy.android.filters.databinding.c) zVar).w.setCanAnimateOnSelectionChange(this.f29932h);
            }
            zVar.N(i3, rVar);
            View view = zVar.f10142e;
            view.setTag(-124, rVar);
            view.setTag(-125, Integer.valueOf(i2));
            zVar.j();
        }
    }

    @Override // androidx.recyclerview.widget.v0
    public final w1 p(int i2, ViewGroup viewGroup) {
        z zVarC;
        Context context = viewGroup.getContext();
        context.getClass();
        ThemeColorMode themeColorModeS0 = m.s0(context);
        in.swiggy.android.commonsui.rv.c cVar = this.f29929e;
        if (cVar != null) {
            if (themeColorModeS0 == ThemeColorMode.DineoutLight || themeColorModeS0 == ThemeColorMode.DineoutDark) {
                boolean z = themeColorModeS0 == ThemeColorMode.DineoutDark;
                BusinessLine businessLine = BusinessLine.Dineout;
                viewGroup.getContext();
                zVarC = cVar.c(i2, businessLine, z);
            } else {
                zVarC = cVar.c(i2, BusinessLine.Food, false);
            }
            if (zVarC != null) {
                zVarC.J(null);
                return new a(zVarC);
            }
        }
        z zVarD = h.d(LayoutInflater.from(viewGroup.getContext()), i2, viewGroup, false, null);
        zVarD.J(null);
        return new a(zVarD);
    }

    @Override // androidx.recyclerview.widget.v0
    public final void u(w1 w1Var) {
        a aVar = (a) w1Var;
        aVar.getClass();
        z zVar = aVar.u;
        if (zVar instanceof f) {
            ((f) zVar).w.setWithAnimation(false);
        }
    }

    public final void w(List list) {
        p pVarC = t.c(new c((ArrayList) list, this.f29931g));
        this.f29931g = list;
        pVarC.b(new e1(this));
    }

    /* JADX WARN: Code duplicated, block: B:41:0x0097  */
    /* JADX WARN: Code duplicated, block: B:42:0x0099  */
    /* JADX WARN: Code duplicated, block: B:45:0x00a5  */
    /* JADX WARN: Code duplicated, block: B:71:? A[RETURN, SYNTHETIC] */
    public final void x(String str, ArrayList arrayList, boolean z) {
        boolean z2;
        boolean z3;
        int i2;
        RecyclerView recyclerView;
        RecyclerView recyclerView2;
        if (str == null) {
            w(arrayList);
            if (!z || (recyclerView2 = (RecyclerView) this.f29930f.get()) == null) {
                return;
            }
            n.w(in.swiggy.android.widget.griddishfirst.view.di.a.E(recyclerView2), o0.f88175a, null, new FilterAdapter$updateData$1(this, null), 2);
            return;
        }
        Iterator it = this.f29931g.iterator();
        int i3 = 0;
        int i4 = 0;
        while (true) {
            if (!it.hasNext()) {
                i4 = -1;
                break;
            } else if (Intrinsics.e(((r) it.next()).b(), str)) {
                break;
            } else {
                i4++;
            }
        }
        Iterator it2 = arrayList.iterator();
        int i5 = 0;
        while (true) {
            if (!it2.hasNext()) {
                i5 = -1;
                break;
            } else if (Intrinsics.e(((r) it2.next()).b(), str)) {
                break;
            } else {
                i5++;
            }
        }
        if (i4 == -1 || i5 == -1) {
            w(arrayList);
            if (i4 == -1) {
                Iterator it3 = this.f29931g.iterator();
                while (true) {
                    if (!it3.hasNext()) {
                        i3 = -1;
                        break;
                    } else if (Intrinsics.e(((r) it3.next()).b(), "more_filter")) {
                        break;
                    } else {
                        i3++;
                    }
                }
                if (i3 == -1) {
                    return;
                }
            }
            RecyclerView recyclerView3 = (RecyclerView) this.f29930f.get();
            if (recyclerView3 != null) {
                n.w(in.swiggy.android.widget.griddishfirst.view.di.a.E(recyclerView3), o0.f88175a, null, new FilterAdapter$updateData$3(this, null), 2);
                return;
            }
            return;
        }
        r rVar = (r) arrayList.get(i5);
        if (rVar instanceof in.swiggy.android.view.filtergroup.k) {
            z3 = ((in.swiggy.android.view.filtergroup.k) rVar).b;
        } else {
            if (!(rVar instanceof e)) {
                if (rVar instanceof j) {
                    z3 = ((j) rVar).f68237a.b.f45054a;
                } else {
                    z2 = false;
                }
                if (z2) {
                    i2 = i5;
                } else {
                    i2 = i4;
                }
                recyclerView = (RecyclerView) this.f29930f.get();
                if (recyclerView != null) {
                    v0 adapter = recyclerView.getAdapter();
                    adapter.getClass();
                    ((b) adapter).x(null, arrayList, false);
                    n.w(in.swiggy.android.widget.griddishfirst.view.di.a.E(recyclerView), o0.f88175a, null, new FilterAdapter$moveToPosition$1(i2, arrayList, z2, recyclerView, null), 2);
                }
            }
            z3 = ((e) rVar).f68217a.b;
        }
        z2 = z3;
        if (z2) {
            i2 = i4;
        } else {
            i2 = i5;
        }
        recyclerView = (RecyclerView) this.f29930f.get();
        if (recyclerView != null) {
            v0 adapter2 = recyclerView.getAdapter();
            adapter2.getClass();
            ((b) adapter2).x(null, arrayList, false);
            n.w(in.swiggy.android.widget.griddishfirst.view.di.a.E(recyclerView), o0.f88175a, null, new FilterAdapter$moveToPosition$1(i2, arrayList, z2, recyclerView, null), 2);
        }
    }
}
