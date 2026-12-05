package in.swiggy.android.mvvm.recyclerview.adapter;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.databinding.ObservableArrayList;
import androidx.databinding.h;
import androidx.databinding.q;
import androidx.databinding.z;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.v0;
import androidx.recyclerview.widget.w1;
import in.swiggy.android.commons.utils.w;
import in.swiggy.android.commonsui.view.n;
import in.swiggy.android.discovery.usecases.a1;
import in.swiggy.android.mvvm.k;
import in.swiggy.android.mxn.grid.nativemxn.u;
import in.swiggy.android.utils.d0;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;

/* JADX INFO: loaded from: classes.dex */
public class c extends v0 implements View.OnClickListener, View.OnLongClickListener {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final HashMap f57894e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public q f57895f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public LayoutInflater f57896g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public d f57897h;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public WeakReference f57900k;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final ArrayList f57898i = new ArrayList();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f57899j = 0;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final HashMap f57901l = new HashMap();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final a1 f57893d = new a1(this);

    public c(HashMap map, Collection collection) {
        this.f57894e = map;
        z(collection);
    }

    @Override // androidx.recyclerview.widget.v0
    public int e() {
        q qVar = this.f57895f;
        if (qVar == null) {
            return 0;
        }
        return qVar.size();
    }

    @Override // androidx.recyclerview.widget.v0
    public int g(int i2) {
        in.swiggy.android.mvvm.base.a aVar = (in.swiggy.android.mvvm.base.a) this.f57895f.get(i2);
        int i3 = k.empty_row;
        HashMap map = this.f57894e;
        if (map == null || aVar == null) {
            if (aVar == null) {
                w.l("BindingRecyclerViewAdapter", new Exception("Items null in getItemViewType"));
            }
            return i3;
        }
        if (aVar instanceof in.swiggy.android.mvvm.c) {
            return ((a) map.get(((in.swiggy.android.mvvm.c) aVar).a())).b;
        }
        if (map.containsKey(aVar.getClass())) {
            return ((a) map.get(aVar.getClass())).b;
        }
        w.l("BindingRecyclerViewAdapter", new Exception("Map does not contain item"));
        return i3;
    }

    @Override // androidx.recyclerview.widget.v0
    public final void m(RecyclerView recyclerView) {
        this.f57900k = new WeakReference(recyclerView);
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        if (this.f57897h != null) {
            in.swiggy.android.mvvm.base.a aVar = (in.swiggy.android.mvvm.base.a) view.getTag(-124);
            int iIntValue = ((Integer) view.getTag(-125)).intValue();
            if (aVar instanceof f) {
                f fVar = (f) aVar;
                if (fVar.g2()) {
                    in.swiggy.android.widget.grid.meals.view.di.a.C(view, fVar.P2());
                }
            }
            if (aVar instanceof e) {
                ((e) aVar).m1();
            }
            this.f57897h.a(iIntValue, aVar);
        }
    }

    @Override // android.view.View.OnLongClickListener
    public final boolean onLongClick(View view) {
        return false;
    }

    @Override // androidx.recyclerview.widget.v0
    public final void q(RecyclerView recyclerView) {
        q qVar = this.f57895f;
        if (qVar != null) {
            ((ObservableArrayList) qVar).c(this.f57893d);
        }
    }

    @Override // androidx.recyclerview.widget.v0
    public final void u(w1 w1Var) {
        b bVar = (b) w1Var;
        int iP = bVar.p();
        q qVar = this.f57895f;
        in.swiggy.android.mvvm.base.a aVar = (qVar == null || iP < 0 || iP >= qVar.size()) ? null : (in.swiggy.android.mvvm.base.a) this.f57895f.get(iP);
        if (aVar instanceof in.swiggy.android.mvvm.interfaces.a) {
            u uVar = (u) ((in.swiggy.android.mvvm.interfaces.a) aVar);
            if (uVar.k1()) {
                uVar.p1();
                this.f57901l.put(Integer.valueOf(aVar.hashCode()), d0.b(bVar.u));
            }
        }
    }

    public final void w(byte b) {
        for (n nVar : this.f57898i) {
            if (b == 1) {
                nVar.b();
            } else if (b == 2) {
                nVar.a();
            }
        }
    }

    @Override // androidx.recyclerview.widget.v0
    /* JADX INFO: renamed from: x, reason: merged with bridge method [inline-methods] */
    public void n(b bVar, int i2) {
        int i3;
        in.swiggy.android.mvvm.base.a aVar = (in.swiggy.android.mvvm.base.a) this.f57895f.get(i2);
        boolean z = aVar instanceof in.swiggy.android.mvvm.c;
        if (z) {
            return;
        }
        HashMap map = this.f57894e;
        if (z) {
            in.swiggy.android.mvvm.c cVar = (in.swiggy.android.mvvm.c) aVar;
            a aVar2 = (a) map.get(cVar.a());
            if (aVar2 == null) {
                w.l("BindingRecyclerViewAdapter", new Exception("Map does not contain GenericDummyViewModel class: " + cVar.a()));
                return;
            }
            i3 = aVar2.f57892a;
        } else {
            a aVar3 = (a) map.get(aVar.getClass());
            if (aVar3 == null) {
                w.l("BindingRecyclerViewAdapter", new Exception("Map does not contain item class: " + aVar.getClass()));
                return;
            }
            i3 = aVar3.f57892a;
        }
        z zVar = bVar.u;
        zVar.N(i3, aVar);
        View view = zVar.f10142e;
        View view2 = zVar.f10142e;
        view.setTag(-124, aVar);
        view2.setTag(-125, Integer.valueOf(i2));
        aVar.init();
        if (this.f57897h != null) {
            view2.setOnClickListener(this);
        }
        zVar.j();
        if (aVar instanceof in.swiggy.android.mvvm.interfaces.a) {
            u uVar = (u) ((in.swiggy.android.mvvm.interfaces.a) aVar);
            if (uVar.k1()) {
                uVar.p1();
                d0.a(zVar, (in.swiggy.android.utils.q) this.f57901l.get(Integer.valueOf(aVar.hashCode())));
            }
        }
    }

    @Override // androidx.recyclerview.widget.v0
    /* JADX INFO: renamed from: y, reason: merged with bridge method [inline-methods] */
    public b p(int i2, ViewGroup viewGroup) {
        if (this.f57896g == null) {
            this.f57896g = LayoutInflater.from(viewGroup.getContext());
        }
        z zVarD = h.d(this.f57896g, i2, viewGroup, false, null);
        zVarD.J(null);
        return new b(zVarD);
    }

    public final void z(Collection collection) {
        q qVar = this.f57895f;
        if (qVar == collection) {
            return;
        }
        this.f57899j = qVar != null ? qVar.size() : 0;
        q qVar2 = this.f57895f;
        a1 a1Var = this.f57893d;
        if (qVar2 != null) {
            ((ObservableArrayList) qVar2).c(a1Var);
            this.f57895f = null;
            w((byte) 2);
            int i2 = this.f57899j;
            if (i2 > 0) {
                l(0, i2);
            }
        }
        this.f57899j = collection != null ? collection.size() : 0;
        if (collection instanceof q) {
            q qVar3 = (q) collection;
            this.f57895f = qVar3;
            ((ObservableArrayList) qVar3).a(a1Var);
            k(0, this.f57895f.size());
            return;
        }
        if (collection == null) {
            this.f57895f = null;
            return;
        }
        ObservableArrayList observableArrayList = new ObservableArrayList();
        this.f57895f = observableArrayList;
        observableArrayList.a(a1Var);
        this.f57895f.addAll(collection);
    }
}
