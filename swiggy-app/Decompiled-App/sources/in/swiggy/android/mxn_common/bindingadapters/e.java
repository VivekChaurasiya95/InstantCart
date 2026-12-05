package in.swiggy.android.mxn_common.bindingadapters;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.compose.material.i4;
import androidx.databinding.ObservableArrayList;
import androidx.databinding.h;
import androidx.databinding.q;
import androidx.databinding.z;
import androidx.lifecycle.DefaultLifecycleObserver;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.v0;
import androidx.recyclerview.widget.w1;
import com.moengage.core.internal.data.reports.l;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.commons.utils.w;
import in.swiggy.android.commonsui.rv.ItemThemeType;
import in.swiggy.android.commonsui.rv.i;
import in.swiggy.android.commonsui.rv.k;
import in.swiggy.android.commonsui.ui.binding.g;
import in.swiggy.android.commonsui.ui.binding.j;
import in.swiggy.android.commonsui.utils.ThemeCategories;
import in.swiggy.android.commonsui.utils.y;
import in.swiggy.android.commonsui.view.o;
import in.swiggy.android.mxn.feature.dineout.entityTile.viewModel.n;
import in.swiggy.android.mxn.grid.nativemxn.u;
import in.swiggy.android.perfkit.recyclerview.f;
import in.swiggy.android.tejas.commons.listing.grid.model.ThemeType;
import in.swiggy.android.utils.d0;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$IntRef;

/* JADX INFO: loaded from: classes.dex */
public final class e extends v0 implements View.OnClickListener, View.OnLongClickListener, in.swiggy.android.commonsui.recyclerview.adapters.a, g, DefaultLifecycleObserver, in.swiggy.android.mxn_common.interfaces.d {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ThemeType f60125d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final HashMap f60126e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final in.swiggy.android.commonsui.rv.c f60127f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final BusinessLine f60128g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public ThemeCategories f60129h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public in.swiggy.android.mvvm.lifecycle.d f60130i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f60131j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f60132k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f60133l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f60134m;
    public q n;
    public LayoutInflater o;
    public LayoutInflater p;
    public q q;
    public final Lazy r;
    public in.swiggy.android.mvvm.recyclerview.adapter.d s;
    public final Lazy t;
    public final HashMap u;
    public Boolean v;
    public final c w;
    public final Lazy x;
    public final WeakReference y;
    public final f z;

    /* JADX WARN: Type inference failed for: r1v6, types: [in.swiggy.android.mxn_common.bindingadapters.c] */
    public e(ThemeType themeType, HashMap map, Collection collection, LifecycleOwner lifecycleOwner, in.swiggy.android.commonsui.rv.c cVar, BusinessLine businessLine, ThemeCategories themeCategories) {
        themeType.getClass();
        map.getClass();
        this.f60125d = themeType;
        this.f60126e = map;
        this.f60127f = cVar;
        this.f60128g = businessLine;
        this.f60129h = themeCategories;
        this.r = LazyKt.lazy(new l(this, 22));
        this.t = LazyKt.lazy(new in.swiggy.android.feature.featureFlags.v2.constants.d(27));
        this.u = new HashMap();
        this.w = new View.OnLayoutChangeListener() { // from class: in.swiggy.android.mxn_common.bindingadapters.c
            @Override // android.view.View.OnLayoutChangeListener
            public final void onLayoutChange(View view, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9) {
                RecyclerView recyclerView = view instanceof RecyclerView ? (RecyclerView) view : null;
                if (recyclerView == null) {
                    return;
                }
                Context context = recyclerView.getContext();
                context.getClass();
                boolean zE = com.facebook.appevents.c.E(context);
                e eVar = this.f60124a;
                Boolean bool = eVar.v;
                eVar.v = Boolean.valueOf(zE);
                if (bool == null || bool.equals(Boolean.valueOf(zE))) {
                    return;
                }
                recyclerView.post(new in.swiggy.android.imPdp.views.g(24, recyclerView, eVar));
            }
        };
        this.x = LazyKt.lazy(new in.swiggy.android.feature.featureFlags.v2.constants.d(28));
        this.y = lifecycleOwner != null ? new WeakReference(lifecycleOwner) : null;
        C(collection);
        this.z = f.o.b();
    }

    /* JADX WARN: Code duplicated, block: B:51:0x011b  */
    /* JADX WARN: Code duplicated, block: B:54:0x013b  */
    /* JADX WARN: Code duplicated, block: B:56:0x0146  */
    /* JADX WARN: Code duplicated, block: B:60:0x0156  */
    /* JADX WARN: Code duplicated, block: B:62:0x0162  */
    /* JADX WARN: Code duplicated, block: B:64:0x016a  */
    /* JADX WARN: Code duplicated, block: B:68:0x0173  */
    /* JADX WARN: Code duplicated, block: B:70:0x017e  */
    /* JADX WARN: Code duplicated, block: B:73:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:74:? A[RETURN, SYNTHETIC] */
    @Override // androidx.recyclerview.widget.v0
    /* JADX INFO: renamed from: A, reason: merged with bridge method [inline-methods] */
    public final void n(d dVar, int i2) {
        String name;
        int i3;
        int i4;
        int size;
        d dVar2;
        z zVarQ;
        e eVar;
        u uVar;
        WeakReference weakReferenceR;
        RecyclerView recyclerView;
        String name2;
        q qVar = this.n;
        if (qVar != null) {
            long jNanoTime = System.nanoTime();
            Object obj = (this.f60132k || this.f60133l) ? qVar.get(i2 % qVar.size()) : qVar.get(i2);
            boolean z = obj instanceof in.swiggy.android.mvvm.c;
            if (z) {
                dVar.K(false);
            }
            if (z) {
                return;
            }
            Object obj2 = obj;
            Ref$IntRef ref$IntRef = new Ref$IntRef();
            HashMap map = this.f60126e;
            if (z) {
                in.swiggy.android.mvvm.c cVar = (in.swiggy.android.mvvm.c) obj2;
                in.swiggy.android.mvvm.recyclerview.adapter.a aVar = (in.swiggy.android.mvvm.recyclerview.adapter.a) map.get(cVar.a().getClass());
                if (aVar != null) {
                    i4 = aVar.b;
                    ref$IntRef.f87427a = aVar.f57892a;
                } else {
                    if (qVar.getClass().isAnonymousClass()) {
                        name2 = qVar.getClass().getName();
                        if (name2.length() > 23) {
                            name2 = name2.substring(name2.length() - 23, name2.length());
                        }
                    } else {
                        name2 = qVar.getClass().getSimpleName();
                        if (name2.length() > 23) {
                            name2 = name2.substring(0, 23);
                        }
                    }
                    w.l(name2, new Exception(androidx.compose.ui.unit.a.m(cVar.a(), "View Mapper could not find value for key  in generic dummy view model")));
                }
                i3 = i4;
                size = qVar.size();
                if (dVar.Q() == null || !(dVar.S() instanceof in.swiggy.android.mxn_common.interfaces.a)) {
                    dVar2 = dVar;
                    zVarQ = dVar2.Q();
                    if (zVarQ != null) {
                        int i5 = ref$IntRef.f87427a;
                        obj2.getClass();
                        B(zVarQ, i5, obj2, i2, dVar2, size);
                    }
                    eVar = this;
                    obj2 = obj2;
                } else {
                    View viewS = dVar.S();
                    dVar2 = dVar;
                    ((in.swiggy.android.mxn_common.interfaces.a) viewS).a(new i4(this, viewS, ref$IntRef, obj2, i2, dVar, size));
                    eVar = this;
                }
                if (eVar.z.f62036k) {
                    f fVar = eVar.z;
                    long jNanoTime2 = System.nanoTime();
                    weakReferenceR = dVar2.R();
                    if (weakReferenceR != null) {
                        recyclerView = (RecyclerView) weakReferenceR.get();
                    } else {
                        recyclerView = null;
                    }
                    f.l(fVar, i3, jNanoTime, jNanoTime2, recyclerView);
                }
                if (obj2 instanceof in.swiggy.android.mvvm.interfaces.a) {
                    uVar = (u) ((in.swiggy.android.mvvm.interfaces.a) obj2);
                    if (uVar.k1()) {
                        uVar.p1();
                        d0.a(dVar2.Q(), (in.swiggy.android.utils.q) eVar.u.get(Integer.valueOf(obj2.hashCode())));
                    }
                }
            }
            in.swiggy.android.mvvm.recyclerview.adapter.a aVar2 = (in.swiggy.android.mvvm.recyclerview.adapter.a) map.get(obj2.getClass());
            if (aVar2 != null) {
                i3 = aVar2.b;
                ref$IntRef.f87427a = aVar2.f57892a;
            } else {
                if (qVar.getClass().isAnonymousClass()) {
                    name = qVar.getClass().getName();
                    if (name.length() > 23) {
                        name = name.substring(name.length() - 23, name.length());
                    }
                } else {
                    name = qVar.getClass().getSimpleName();
                    if (name.length() > 23) {
                        name = name.substring(0, 23);
                    }
                }
                w.l(name, new Exception("View Mapper could not find value for key " + kotlin.jvm.internal.q.a(obj2.getClass())));
            }
            size = qVar.size();
            if (dVar.Q() == null) {
                dVar2 = dVar;
                zVarQ = dVar2.Q();
                if (zVarQ != null) {
                    int i6 = ref$IntRef.f87427a;
                    obj2.getClass();
                    B(zVarQ, i6, obj2, i2, dVar2, size);
                }
                eVar = this;
                obj2 = obj2;
            } else {
                dVar2 = dVar;
                zVarQ = dVar2.Q();
                if (zVarQ != null) {
                    int i7 = ref$IntRef.f87427a;
                    obj2.getClass();
                    B(zVarQ, i7, obj2, i2, dVar2, size);
                }
                eVar = this;
                obj2 = obj2;
            }
            if (eVar.z.f62036k) {
                f fVar2 = eVar.z;
                long jNanoTime3 = System.nanoTime();
                weakReferenceR = dVar2.R();
                if (weakReferenceR != null) {
                    recyclerView = (RecyclerView) weakReferenceR.get();
                } else {
                    recyclerView = null;
                }
                f.l(fVar2, i3, jNanoTime, jNanoTime3, recyclerView);
            }
            if (obj2 instanceof in.swiggy.android.mvvm.interfaces.a) {
                uVar = (u) ((in.swiggy.android.mvvm.interfaces.a) obj2);
                if (uVar.k1()) {
                    uVar.p1();
                    d0.a(dVar2.Q(), (in.swiggy.android.utils.q) eVar.u.get(Integer.valueOf(obj2.hashCode())));
                }
            }
            i4 = -1;
            i3 = i4;
            size = qVar.size();
            if (dVar.Q() == null) {
                dVar2 = dVar;
                zVarQ = dVar2.Q();
                if (zVarQ != null) {
                    int i8 = ref$IntRef.f87427a;
                    obj2.getClass();
                    B(zVarQ, i8, obj2, i2, dVar2, size);
                }
                eVar = this;
                obj2 = obj2;
            } else {
                dVar2 = dVar;
                zVarQ = dVar2.Q();
                if (zVarQ != null) {
                    int i9 = ref$IntRef.f87427a;
                    obj2.getClass();
                    B(zVarQ, i9, obj2, i2, dVar2, size);
                }
                eVar = this;
                obj2 = obj2;
            }
            if (eVar.z.f62036k) {
                f fVar3 = eVar.z;
                long jNanoTime4 = System.nanoTime();
                weakReferenceR = dVar2.R();
                if (weakReferenceR != null) {
                    recyclerView = (RecyclerView) weakReferenceR.get();
                } else {
                    recyclerView = null;
                }
                f.l(fVar3, i3, jNanoTime, jNanoTime4, recyclerView);
            }
            if (obj2 instanceof in.swiggy.android.mvvm.interfaces.a) {
                uVar = (u) ((in.swiggy.android.mvvm.interfaces.a) obj2);
                if (uVar.k1()) {
                    uVar.p1();
                    d0.a(dVar2.Q(), (in.swiggy.android.utils.q) eVar.u.get(Integer.valueOf(obj2.hashCode())));
                }
            }
        }
    }

    public final void B(z zVar, int i2, Object obj, int i3, d dVar, int i4) {
        String name;
        dVar.W();
        zVar.N(i2, obj);
        View view = zVar.f10142e;
        view.setTag(-124, obj);
        view.setTag(-125, Integer.valueOf(i3 % i4));
        if (obj instanceof in.swiggy.android.commonsui.ui.base.b) {
            in.swiggy.android.commonsui.ui.base.b bVar = (in.swiggy.android.commonsui.ui.base.b) obj;
            if (bVar.S3() == null) {
                ((in.swiggy.android.mvvm.aarch.a) obj).init();
                bVar.R3();
            } else {
                bVar.T3();
            }
        } else if (obj instanceof in.swiggy.android.mvvm.lifecycle.a) {
            ((in.swiggy.android.mvvm.lifecycle.a) obj).setLifecycleOwner(new WeakReference<>(dVar));
            ((in.swiggy.android.mvvm.base.a) obj).init();
        } else if (obj instanceof in.swiggy.android.mvvm.base.a) {
            ((in.swiggy.android.mvvm.base.a) obj).init();
        }
        if (this.s != null) {
            view.setOnClickListener(this);
        }
        if (this.n == null) {
            if (e.class.isAnonymousClass()) {
                name = e.class.getName();
                if (name.length() > 23) {
                    name = name.substring(name.length() - 23, name.length());
                }
            } else {
                name = e.class.getSimpleName();
                if (name.length() > 23) {
                    name = name.substring(0, 23);
                }
            }
            w.l(name, new Exception("Items null in onBindViewHolder"));
        }
        zVar.j();
    }

    public final void C(Collection collection) {
        if (this.n == collection) {
            if (this.f60131j == (collection != null ? collection.size() : 0)) {
                return;
            }
        }
        boolean z = this.f60132k || this.f60133l;
        boolean z2 = this.f60134m && !z;
        this.f60134m = z;
        Lazy lazy = this.r;
        if (z || z2) {
            q qVar = this.q;
            if (qVar != null) {
                ((ObservableArrayList) qVar).c((j) lazy.getF87262a());
            }
            this.q = null;
            this.n = null;
            z((byte) 2);
            h();
            this.f60131j = collection != null ? collection.size() : 0;
            if (collection instanceof q) {
                this.n = (q) collection;
                x();
                return;
            } else {
                if (collection == null) {
                    this.n = null;
                    return;
                }
                this.n = new ObservableArrayList();
                x();
                q qVar2 = this.n;
                if (qVar2 != null) {
                    qVar2.addAll(collection);
                    return;
                }
                return;
            }
        }
        if (this.n == collection) {
            if (this.f60131j == (collection != null ? collection.size() : 0)) {
                return;
            }
        }
        int i2 = this.f60131j;
        q qVar3 = this.q;
        if (qVar3 != null) {
            ((ObservableArrayList) qVar3).c((j) lazy.getF87262a());
        }
        this.q = null;
        z((byte) 2);
        if (collection instanceof q) {
            q qVar4 = (q) collection;
            this.n = qVar4;
            x();
            w(i2, qVar4.size());
            this.f60131j = qVar4.size();
            return;
        }
        if (collection == null) {
            this.n = null;
            if (i2 > 0) {
                l(0, i2);
            }
            this.f60131j = 0;
            return;
        }
        ObservableArrayList observableArrayList = new ObservableArrayList();
        observableArrayList.addAll(collection);
        this.n = observableArrayList;
        x();
        w(i2, observableArrayList.size());
        this.f60131j = observableArrayList.size();
    }

    @Override // in.swiggy.android.mxn_common.interfaces.d
    public final void a(RecyclerView recyclerView) {
        recyclerView.getClass();
        if (recyclerView.s) {
            BusinessLine businessLine = BusinessLine.Dineout;
            in.swiggy.android.commonsui.rv.c cVar = this.f60127f;
            BusinessLine businessLine2 = this.f60128g;
            if (businessLine2 == businessLine) {
                if (cVar != null) {
                    Integer numValueOf = Integer.valueOf(y());
                    Integer numValueOf2 = Integer.valueOf(y());
                    in.swiggy.android.commonsui.rv.g gVar = cVar.f32344a;
                    gVar.f32353e = numValueOf;
                    gVar.f32354f = numValueOf2;
                    gVar.f32352d.clear();
                }
            } else if (cVar != null) {
                in.swiggy.android.commonsui.rv.g gVar2 = cVar.f32344a;
                gVar2.f32353e = null;
                gVar2.f32354f = null;
                gVar2.f32352d.clear();
            }
            if (cVar != null) {
                cVar.f(recyclerView, businessLine2);
            }
        }
    }

    @Override // in.swiggy.android.commonsui.ui.binding.g
    public final int b() {
        return this.f60131j;
    }

    @Override // in.swiggy.android.commonsui.ui.binding.g
    public final void c(int i2) {
        if (i2 == 0) {
            z((byte) 1);
        }
        this.f60131j = i2;
    }

    @Override // androidx.recyclerview.widget.v0
    public final int e() {
        if (this.f60132k || this.f60133l) {
            q qVar = this.n;
            if ((qVar != null ? qVar.size() : 0) > 1) {
                return Integer.MAX_VALUE;
            }
        }
        q qVar2 = this.n;
        if (qVar2 != null) {
            return qVar2.size();
        }
        return 0;
    }

    @Override // androidx.recyclerview.widget.v0
    public final int g(int i2) {
        int i3;
        String name;
        q qVar = this.n;
        ThemeType themeTypeR1 = this.f60125d;
        i iVarK0 = null;
        if (qVar != null) {
            if (this.f60132k || this.f60133l) {
                i2 %= qVar.size();
            }
            Object obj = qVar.get(i2);
            boolean z = obj instanceof in.swiggy.android.mvvm.c;
            HashMap map = this.f60126e;
            if (z) {
                in.swiggy.android.mvvm.c cVar = (in.swiggy.android.mvvm.c) obj;
                in.swiggy.android.mvvm.recyclerview.adapter.a aVar = (in.swiggy.android.mvvm.recyclerview.adapter.a) map.get(cVar.a());
                i3 = aVar != null ? aVar.b : 0;
                if (map.get(cVar.a()) == null) {
                    w.l("ThemeableAdapter", new Exception(androidx.compose.ui.unit.a.m(cVar.a(), "View Mapper could not find value for key  in generic dummy view model")));
                }
            } else {
                in.swiggy.android.mvvm.recyclerview.adapter.a aVar2 = (in.swiggy.android.mvvm.recyclerview.adapter.a) map.get(obj.getClass());
                i3 = aVar2 != null ? aVar2.b : 0;
                if (map.get(obj.getClass()) == null) {
                    w.l("ThemeableAdapter", new Exception("View Mapper could not find value for key " + kotlin.jvm.internal.q.a(obj.getClass())));
                }
                if (obj instanceof in.swiggy.android.listingkit.interfaces.j) {
                    themeTypeR1 = ((in.swiggy.android.listingkit.interfaces.j) obj).r1();
                }
                if (obj instanceof in.swiggy.android.viewtypeinfo.a) {
                    iVarK0 = ((in.swiggy.android.viewtypeinfo.a) obj).k0();
                }
            }
        } else {
            i3 = 0;
        }
        if (this.n == null) {
            if (e.class.isAnonymousClass()) {
                name = e.class.getName();
                if (name.length() > 23) {
                    name = name.substring(name.length() - 23, name.length());
                }
            } else {
                name = e.class.getSimpleName();
                if (name.length() > 23) {
                    name = name.substring(0, 23);
                }
            }
            w.l(name, new Exception("Items null in getItemViewType"));
        }
        ConcurrentHashMap concurrentHashMap = k.f32362a;
        return k.a(i3, in.swiggy.android.widget.list.label.di.a.K(themeTypeR1), iVarK0, this.f60128g);
    }

    @Override // androidx.recyclerview.widget.v0
    public final void m(RecyclerView recyclerView) {
        LifecycleOwner lifecycleOwner;
        Lifecycle lifecycle;
        if (recyclerView.getParent() instanceof RecyclerView) {
            ((a) this.x.getF87262a()).getClass();
        }
        new WeakReference(recyclerView);
        x();
        Context context = recyclerView.getContext();
        context.getClass();
        this.v = Boolean.valueOf(com.facebook.appevents.c.E(context));
        recyclerView.addOnLayoutChangeListener(this.w);
        WeakReference weakReference = new WeakReference(recyclerView);
        in.swiggy.android.mvvm.lifecycle.d dVar = new in.swiggy.android.mvvm.lifecycle.d();
        dVar.f57880a = weakReference;
        WeakReference weakReference2 = this.y;
        if (weakReference2 != null && (lifecycleOwner = (LifecycleOwner) weakReference2.get()) != null && (lifecycle = lifecycleOwner.getLifecycle()) != null) {
            lifecycle.addObserver(dVar);
        }
        this.f60130i = dVar;
    }

    @Override // androidx.recyclerview.widget.v0
    public final void o(w1 w1Var, int i2, List list) {
        list.getClass();
        n((d) w1Var, i2);
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        String name;
        view.getClass();
        if (this.s != null) {
            try {
                Object tag = view.getTag(-124);
                tag.getClass();
                Object tag2 = view.getTag(-125);
                tag2.getClass();
                int iIntValue = ((Integer) tag2).intValue();
                if ((tag instanceof in.swiggy.android.mvvm.recyclerview.adapter.f) && ((in.swiggy.android.mvvm.recyclerview.adapter.f) tag).g2()) {
                    in.swiggy.android.widget.grid.meals.view.di.a.C(view, ((in.swiggy.android.mvvm.recyclerview.adapter.f) tag).P2());
                }
                if (tag instanceof n) {
                    ((n) tag).f1(view);
                }
                in.swiggy.android.mvvm.recyclerview.adapter.d dVar = this.s;
                if (dVar != null) {
                    dVar.a(iIntValue, tag);
                }
            } catch (Exception e2) {
                if (e.class.isAnonymousClass()) {
                    name = e.class.getName();
                    if (name.length() > 23) {
                        name = name.substring(name.length() - 23, name.length());
                    }
                } else {
                    name = e.class.getSimpleName();
                    if (name.length() > 23) {
                        name = name.substring(0, 23);
                    }
                }
                w.l(name, e2);
            }
        }
    }

    @Override // android.view.View.OnLongClickListener
    public final boolean onLongClick(View view) {
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0185 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:101:0x0187  */
    /* JADX WARN: Code duplicated, block: B:102:0x0196  */
    @Override // androidx.recyclerview.widget.v0
    public final w1 p(int i2, ViewGroup viewGroup) {
        z zVarC;
        Context dVar;
        Context dVar2;
        z zVarD;
        d dVar3;
        int iY;
        ItemThemeType itemThemeTypeB;
        long jNanoTime = System.nanoTime();
        RecyclerView recyclerView = viewGroup instanceof RecyclerView ? (RecyclerView) viewGroup : null;
        in.swiggy.android.commonsui.rv.j jVarB = k.b(i2);
        int iA = jVarB != null ? jVarB.a() : 0;
        i iVarC = jVarB != null ? jVarB.c() : null;
        boolean z = (jVarB != null ? jVarB.b() : null) == ItemThemeType.THEME_TYPE_DARK;
        a aVar = (a) this.x.getF87262a();
        viewGroup.getContext().getClass();
        if (jVarB != null && (itemThemeTypeB = jVarB.b()) != null) {
            itemThemeTypeB.name();
        }
        aVar.getClass();
        int i3 = a.f60121a;
        in.swiggy.android.commonsui.rv.c cVar = this.f60127f;
        if (cVar != null) {
            BusinessLine businessLine = this.f60128g;
            viewGroup.getContext();
            zVarC = cVar.c(iA, businessLine, z);
        } else {
            zVarC = null;
        }
        if (zVarC != null) {
            this.z.k(recyclerView, true);
            int i4 = in.swiggy.android.commonsui.rv.e.f32347a;
            viewGroup.getContext();
            View view = zVarC.f10142e;
            view.getClass();
            d dVar4 = new d(view, zVarC, recyclerView);
            zVarC.J(dVar4);
            ((a) this.x.getF87262a()).getClass();
            return dVar4;
        }
        if (this.f60127f != null) {
            this.z.k(recyclerView, false);
        }
        int i5 = in.swiggy.android.commonsui.rv.e.f32347a;
        viewGroup.getContext();
        BusinessLine businessLine2 = this.f60128g;
        if (businessLine2 != null) {
            if (businessLine2 == BusinessLine.Dineout) {
                iY = y();
            } else if (z) {
                ThemeCategories themeCategories = this.f60129h;
                int i6 = y.f32693a[businessLine2.ordinal()];
                if (i6 == 1) {
                    iY = in.swiggy.android.dls.q.Theme_Swiggy_Instamart_Dark;
                } else if (i6 != 3) {
                    int i7 = themeCategories == null ? -1 : y.b[themeCategories.ordinal()];
                    if (i7 != 1) {
                        iY = i7 != 2 ? in.swiggy.android.dls.q.Theme_Swiggy_Storefront_Dark : in.swiggy.android.dls.q.Theme_Swiggy_Dineout_Dark;
                    } else {
                        iY = in.swiggy.android.dls.q.Theme_Swiggy_Storefront_Gourmet_Dark;
                    }
                } else {
                    iY = in.swiggy.android.dls.q.Theme_Swiggy_Dineout_Dark;
                }
            } else {
                int i8 = y.f32693a[businessLine2.ordinal()];
                if (i8 == 1) {
                    iY = in.swiggy.android.dls.q.Theme_Swiggy_Instamart_Light;
                } else if (i8 == 2) {
                    iY = in.swiggy.android.dls.q.Theme_Swiggy_Storefront_GiftingLight;
                } else if (i8 != 3) {
                    iY = i8 != 4 ? in.swiggy.android.dls.q.Theme_Swiggy_Storefront_Light : in.swiggy.android.dls.q.Theme_Swiggy_Storefront_Light;
                } else {
                    iY = in.swiggy.android.dls.q.Theme_Swiggy_Dineout_Light;
                }
            }
            dVar2 = new androidx.appcompat.view.d(viewGroup.getContext(), iY);
        } else {
            if (z && this.f60129h == ThemeCategories.THEME_GOURMET) {
                dVar = new androidx.appcompat.view.d(viewGroup.getContext(), in.swiggy.android.dls.q.Theme_Swiggy_Storefront_Gourmet_Dark);
            } else {
                dVar = z ? new androidx.appcompat.view.d(viewGroup.getContext(), in.swiggy.android.dls.q.Theme_Swiggy_Storefront_Dark) : viewGroup.getContext();
            }
            dVar2 = dVar;
            dVar2.getClass();
        }
        if (z && this.p == null) {
            LayoutInflater layoutInflaterFrom = LayoutInflater.from(dVar2);
            layoutInflaterFrom.getClass();
            this.p = layoutInflaterFrom;
        } else if (this.o == null) {
            LayoutInflater layoutInflaterFrom2 = LayoutInflater.from(dVar2);
            layoutInflaterFrom2.getClass();
            this.o = layoutInflaterFrom2;
        }
        if (z) {
            LayoutInflater layoutInflater = this.p;
            if (layoutInflater == null) {
                Intrinsics.l("inflaterDark");
                throw null;
            }
            zVarD = h.d(layoutInflater, iA, viewGroup, false, null);
        } else {
            try {
                LayoutInflater layoutInflater2 = this.o;
                if (layoutInflater2 == null) {
                    Intrinsics.l("inflaterLight");
                    throw null;
                }
                zVarD = h.d(layoutInflater2, iA, viewGroup, false, null);
            } catch (Exception unused) {
                zVarD = null;
            }
        }
        if (iVarC instanceof in.swiggy.android.mxn_common.interfaces.b) {
            in.swiggy.android.mxn_common.interfaces.b bVar = (in.swiggy.android.mxn_common.interfaces.b) iVarC;
            if (bVar.c()) {
                dVar3 = new d(new in.swiggy.android.mxn_common.interfaces.a(dVar2, iA, bVar.b(), bVar.a()), null, recyclerView);
            } else if (zVarD != null) {
                View view2 = zVarD.f10142e;
                view2.getClass();
                d dVar5 = new d(view2, zVarD, recyclerView);
                zVarD.J(dVar5);
                dVar3 = dVar5;
            } else {
                dVar3 = new d(new View(dVar2), null, recyclerView);
            }
        } else if (zVarD != null) {
            View view3 = zVarD.f10142e;
            view3.getClass();
            d dVar6 = new d(view3, zVarD, recyclerView);
            zVarD.J(dVar6);
            dVar3 = dVar6;
        } else {
            dVar3 = new d(new View(dVar2), null, recyclerView);
        }
        ((a) this.x.getF87262a()).getClass();
        if (this.z.f62036k) {
            f.m(this.z, iA, jNanoTime, System.nanoTime(), recyclerView);
        }
        return dVar3;
    }

    @Override // androidx.recyclerview.widget.v0
    public final void q(RecyclerView recyclerView) {
        WeakReference weakReference;
        LifecycleOwner lifecycleOwner;
        Lifecycle lifecycle;
        recyclerView.removeOnLayoutChangeListener(this.w);
        this.v = null;
        in.swiggy.android.mvvm.lifecycle.d dVar = this.f60130i;
        if (dVar != null && (weakReference = this.y) != null && (lifecycleOwner = (LifecycleOwner) weakReference.get()) != null && (lifecycle = lifecycleOwner.getLifecycle()) != null) {
            lifecycle.removeObserver(dVar);
        }
        this.f60130i = null;
        q qVar = this.n;
        if (qVar != null) {
            ArrayList arrayList = new ArrayList();
            for (Object obj : qVar) {
                if (obj instanceof in.swiggy.android.mvvm.base.a) {
                    arrayList.add(obj);
                }
            }
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                ((in.swiggy.android.mvvm.base.a) it.next()).onRelease();
            }
        }
        q qVar2 = this.q;
        if (qVar2 != null) {
            ((ObservableArrayList) qVar2).c((j) this.r.getF87262a());
        }
        this.q = null;
    }

    @Override // androidx.recyclerview.widget.v0
    public final void s(w1 w1Var) {
        ((d) w1Var).U();
    }

    @Override // androidx.recyclerview.widget.v0
    public final void t(w1 w1Var) {
        ((d) w1Var).V();
    }

    @Override // androidx.recyclerview.widget.v0
    public final void u(w1 w1Var) {
        d dVar = (d) w1Var;
        dVar.getClass();
        q qVar = this.n;
        Object objW = qVar != null ? CollectionsKt.W(dVar.p(), qVar) : null;
        if (objW instanceof in.swiggy.android.mvvm.interfaces.a) {
            u uVar = (u) ((in.swiggy.android.mvvm.interfaces.a) objW);
            if (uVar.k1()) {
                uVar.p1();
                this.u.put(Integer.valueOf(objW.hashCode()), d0.b(dVar.Q()));
            }
        }
    }

    public final void w(int i2, int i3) {
        if (i2 == 0 && i3 == 0) {
            return;
        }
        if (i2 == 0) {
            k(0, i3);
            return;
        }
        if (i3 == 0) {
            l(0, i2);
            return;
        }
        if (i3 == i2) {
            j(0, i3);
        } else if (i3 <= i2) {
            h();
        } else {
            j(0, i2);
            k(i2, i3 - i2);
        }
    }

    public final void x() {
        q qVar;
        q qVar2 = this.n;
        if (qVar2 == null || (qVar = this.q) == qVar2) {
            return;
        }
        Lazy lazy = this.r;
        if (qVar != null) {
            ((ObservableArrayList) qVar).c((j) lazy.getF87262a());
        }
        ((ObservableArrayList) qVar2).a((j) lazy.getF87262a());
        this.q = qVar2;
    }

    public final int y() {
        return this.f60129h == ThemeCategories.THEME_DINEOUT_DARK ? in.swiggy.android.dls.q.Theme_Swiggy_Dineout_Dark : in.swiggy.android.dls.q.Theme_Swiggy_Dineout_Light;
    }

    public final void z(byte b) {
        for (o oVar : (Set) this.t.getF87262a()) {
            if (b == 2) {
                oVar.a();
            } else if (b == 1) {
                oVar.b();
            }
        }
    }
}
