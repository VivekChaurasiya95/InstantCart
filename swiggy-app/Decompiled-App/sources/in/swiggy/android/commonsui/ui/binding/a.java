package in.swiggy.android.commonsui.ui.binding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.databinding.ObservableArrayList;
import androidx.databinding.q;
import androidx.databinding.z;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.v0;
import androidx.recyclerview.widget.w1;
import com.moengage.core.internal.data.reports.l;
import in.swiggy.android.commons.utils.w;
import in.swiggy.android.commonsui.view.o;
import java.lang.ref.WeakReference;
import java.util.Collection;
import java.util.HashMap;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public class a extends v0 implements View.OnClickListener, View.OnLongClickListener, in.swiggy.android.commonsui.recyclerview.adapters.a, g {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final HashMap f32401d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final f f32402e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f32403f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f32404g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f32405h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public q f32406i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public LayoutInflater f32407j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final Lazy f32408k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public in.swiggy.android.feature.scenes.viewmodel.a f32409l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final Lazy f32410m;
    public final in.swiggy.android.perfkit.recyclerview.f n;

    public a(HashMap map, Collection collection, int i2) {
        map.getClass();
        this.f32401d = map;
        this.f32402e = null;
        this.f32408k = LazyKt.lazy(new l(this, 22));
        this.f32410m = LazyKt.lazy(new in.swiggy.android.clusterwidget.themedrop.a(23));
        this.n = in.swiggy.android.perfkit.recyclerview.f.o.b();
        x(collection);
    }

    @Override // in.swiggy.android.commonsui.ui.binding.g
    public final int b() {
        return this.f32405h;
    }

    @Override // in.swiggy.android.commonsui.ui.binding.g
    public final void c(int i2) {
        if (i2 == 0) {
            w((byte) 1);
        }
        this.f32405h = i2;
    }

    @Override // androidx.recyclerview.widget.v0
    public final int e() {
        q qVar = this.f32406i;
        int size = qVar != null ? qVar.size() : 0;
        if (size == 0) {
            return 0;
        }
        if (this.f32403f) {
            return Integer.MAX_VALUE;
        }
        return size;
    }

    @Override // androidx.recyclerview.widget.v0
    public final int g(int i2) {
        q qVar = this.f32406i;
        int i3 = 0;
        if (qVar != null) {
            int size = qVar.size();
            if (this.f32403f) {
                i2 %= size;
            }
        } else {
            i2 = 0;
        }
        q qVar2 = this.f32406i;
        if (qVar2 != null) {
            Object obj = qVar2.get(i2);
            boolean z = obj instanceof in.swiggy.android.mvvm.c;
            HashMap map = this.f32401d;
            if (z) {
                in.swiggy.android.mvvm.c cVar = (in.swiggy.android.mvvm.c) obj;
                in.swiggy.android.mvvm.recyclerview.adapter.a aVar = (in.swiggy.android.mvvm.recyclerview.adapter.a) map.get(cVar.a());
                i3 = aVar != null ? aVar.b : 0;
                if (map.get(cVar.a()) == null) {
                    w.l("BindingRecyclerViewAdapter", new Exception(androidx.compose.ui.unit.a.m(cVar.a(), "View Mapper could not find value for key in generic dummy view model ")));
                }
            } else {
                in.swiggy.android.mvvm.recyclerview.adapter.a aVar2 = (in.swiggy.android.mvvm.recyclerview.adapter.a) map.get(obj.getClass());
                i3 = aVar2 != null ? aVar2.b : 0;
                if (map.get(obj.getClass()) == null) {
                    w.l("BindingRecyclerViewAdapter", new Exception("View Mapper could not find value for key " + kotlin.jvm.internal.q.a(obj.getClass())));
                }
            }
        }
        if (this.f32406i == null) {
            w.l("BindingRecyclerViewAdapter", new Exception("Items null in getItemViewType"));
        }
        return i3;
    }

    @Override // androidx.recyclerview.widget.v0
    public final void n(w1 w1Var, int i2) {
        int size;
        h hVar = (h) w1Var;
        long jNanoTime = System.nanoTime();
        q qVar = this.f32406i;
        if (qVar != null) {
            int i3 = 0;
            if (qVar != null) {
                size = this.f32403f ? i2 % qVar.size() : i2;
            } else {
                size = 0;
            }
            Object obj = qVar.get(size);
            if (obj instanceof d) {
                hVar.K(false);
            }
            boolean z = obj instanceof in.swiggy.android.mvvm.c;
            if (z) {
                hVar.K(false);
            }
            if (z) {
                return;
            }
            HashMap map = this.f32401d;
            if (z) {
                in.swiggy.android.mvvm.c cVar = (in.swiggy.android.mvvm.c) obj;
                in.swiggy.android.mvvm.recyclerview.adapter.a aVar = (in.swiggy.android.mvvm.recyclerview.adapter.a) map.get(cVar.a().getClass());
                if (aVar != null) {
                    i3 = aVar.f57892a;
                } else {
                    w.l("BindingRecyclerViewAdapter", new Exception(androidx.compose.ui.unit.a.m(cVar.a(), "View Mapper could not find value for key in generic dummy view model ")));
                }
            } else {
                in.swiggy.android.mvvm.recyclerview.adapter.a aVar2 = (in.swiggy.android.mvvm.recyclerview.adapter.a) map.get(obj.getClass());
                if (aVar2 != null) {
                    i3 = aVar2.f57892a;
                } else {
                    w.l("BindingRecyclerViewAdapter", new Exception("View Mapper could not find value for key " + kotlin.jvm.internal.q.a(obj.getClass())));
                }
            }
            hVar.Q().N(i3, obj);
            hVar.Q().f10142e.setTag(-124, obj);
            hVar.Q().f10142e.setTag(-125, Integer.valueOf(i2));
            if (obj instanceof in.swiggy.android.commonsui.ui.base.b) {
                in.swiggy.android.commonsui.ui.base.b bVar = (in.swiggy.android.commonsui.ui.base.b) obj;
                if (bVar.S3() == null) {
                    ((in.swiggy.android.mvvm.aarch.a) obj).init();
                    bVar.R3();
                } else {
                    bVar.T3();
                }
            } else if (obj instanceof in.swiggy.android.mvvm.base.a) {
                ((in.swiggy.android.mvvm.base.a) obj).init();
            }
            if (this.f32409l != null) {
                hVar.Q().f10142e.setOnClickListener(this);
            }
            if (this.f32406i == null) {
                w.l("BindingRecyclerViewAdapter", new Exception("Items null in onBindViewHolder"));
            }
            hVar.Q().j();
        }
        long jNanoTime2 = System.nanoTime();
        int iG = g(i2);
        WeakReference weakReferenceR = hVar.R();
        in.swiggy.android.perfkit.recyclerview.f.l(this.n, iG, jNanoTime, jNanoTime2, weakReferenceR != null ? (RecyclerView) weakReferenceR.get() : null);
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        view.getClass();
        if (this.f32409l != null) {
            Object tag = view.getTag(-124);
            tag.getClass();
            Object tag2 = view.getTag(-125);
            tag2.getClass();
            int iIntValue = ((Integer) tag2).intValue();
            in.swiggy.android.feature.scenes.viewmodel.a aVar = this.f32409l;
            if (aVar != null) {
                aVar.a(iIntValue, tag);
            }
        }
    }

    @Override // android.view.View.OnLongClickListener
    public final boolean onLongClick(View view) {
        return false;
    }

    @Override // androidx.recyclerview.widget.v0
    public final w1 p(int i2, ViewGroup viewGroup) {
        long jNanoTime = System.nanoTime();
        if (this.f32407j == null) {
            LayoutInflater layoutInflaterFrom = LayoutInflater.from(viewGroup.getContext());
            layoutInflaterFrom.getClass();
            this.f32407j = layoutInflaterFrom;
        }
        LayoutInflater layoutInflater = this.f32407j;
        if (layoutInflater == null) {
            Intrinsics.l("inflater");
            throw null;
        }
        f fVar = this.f32402e;
        z zVarD = androidx.databinding.h.d(layoutInflater, i2, viewGroup, false, fVar);
        if (fVar != null) {
            Fragment fragment = fVar.f32415a;
            if (fragment.getView() != null && zVarD != null) {
                zVarD.J(fragment.getViewLifecycleOwner());
            }
        }
        boolean z = viewGroup instanceof RecyclerView;
        in.swiggy.android.perfkit.recyclerview.f.m(this.n, i2, jNanoTime, System.nanoTime(), z ? (RecyclerView) viewGroup : null);
        zVarD.getClass();
        return new h(zVarD, z ? (RecyclerView) viewGroup : null);
    }

    @Override // androidx.recyclerview.widget.v0
    public final void q(RecyclerView recyclerView) {
        q qVar = this.f32406i;
        if (qVar != null) {
            ((ObservableArrayList) qVar).c((j) this.f32408k.getF87262a());
        }
    }

    public final void w(byte b) {
        for (o oVar : (Set) this.f32410m.getF87262a()) {
            if (b == 2) {
                oVar.a();
            } else if (b == 1) {
                oVar.b();
            }
        }
    }

    public final void x(Collection collection) {
        q qVar = this.f32406i;
        if (qVar == collection) {
            return;
        }
        this.f32405h = qVar != null ? qVar.size() : 0;
        q qVar2 = this.f32406i;
        Lazy lazy = this.f32408k;
        if (qVar2 != null) {
            ((ObservableArrayList) qVar2).c((j) lazy.getF87262a());
        }
        this.f32406i = null;
        w((byte) 2);
        h();
        this.f32405h = collection != null ? collection.size() : 0;
        if (collection instanceof q) {
            q qVar3 = (q) collection;
            this.f32406i = qVar3;
            ((ObservableArrayList) qVar3).a((j) lazy.getF87262a());
            q qVar4 = this.f32406i;
            if (qVar4 != null) {
                k(0, qVar4.size());
                return;
            }
            return;
        }
        if (collection == null) {
            this.f32406i = null;
            return;
        }
        ObservableArrayList observableArrayList = new ObservableArrayList();
        this.f32406i = observableArrayList;
        observableArrayList.a((j) lazy.getF87262a());
        q qVar5 = this.f32406i;
        if (qVar5 != null) {
            qVar5.addAll(collection);
        }
    }
}
