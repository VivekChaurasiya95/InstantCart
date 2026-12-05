package in.swiggy.android.menupage;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.databinding.ObservableArrayList;
import androidx.databinding.q;
import androidx.databinding.z;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.v0;
import androidx.recyclerview.widget.w1;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.commons.utils.w;
import in.swiggy.android.commonsui.view.o;
import in.swiggy.android.dish.dishviewmodels.c0;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Set;
import java.util.TreeMap;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class c extends v0 implements View.OnClickListener, View.OnLongClickListener, in.swiggy.android.commonsui.recyclerview.adapters.a, in.swiggy.android.mxn_common.interfaces.d {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final HashMap f56198d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final in.swiggy.android.commonsui.rv.c f56199e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f56200f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public q f56201g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public LayoutInflater f56202h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Lazy f56203i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public in.swiggy.android.mvvm.recyclerview.adapter.d f56204j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final Lazy f56205k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final TreeMap f56206l;

    public c(HashMap map, Collection collection, in.swiggy.android.commonsui.rv.c cVar) {
        map.getClass();
        this.f56198d = map;
        this.f56199e = cVar;
        this.f56203i = LazyKt.lazy(new in.swiggy.android.instamart_widgets.pdp.infocard.d(this, 15));
        this.f56205k = LazyKt.lazy(new in.swiggy.android.lottieloader.b(3));
        this.f56206l = new TreeMap();
        x(collection);
    }

    @Override // in.swiggy.android.mxn_common.interfaces.d
    public final void a(RecyclerView recyclerView) {
        in.swiggy.android.commonsui.rv.c cVar;
        recyclerView.getClass();
        if (!recyclerView.s || (cVar = this.f56199e) == null) {
            return;
        }
        cVar.f(recyclerView, null);
    }

    @Override // androidx.recyclerview.widget.v0
    public final int e() {
        q qVar = this.f56201g;
        if (qVar != null) {
            return qVar.size();
        }
        return 0;
    }

    @Override // androidx.recyclerview.widget.v0
    public final int g(int i2) {
        int i3;
        String name;
        DescriptionType descriptionType = DescriptionType.DESCRIPTION_MORE_NOT_CLICKED;
        q qVar = this.f56201g;
        if (qVar != null) {
            Object obj = qVar.get(i2);
            boolean z = obj instanceof in.swiggy.android.mvvm.c;
            HashMap map = this.f56198d;
            if (z) {
                Class cls = ((in.swiggy.android.mvvm.c) obj).f57534a;
                in.swiggy.android.mvvm.recyclerview.adapter.a aVar = (in.swiggy.android.mvvm.recyclerview.adapter.a) map.get(cls);
                i3 = aVar != null ? aVar.b : 0;
                if (map.get(cls) == null) {
                    w.l("DishAdapter", new Exception(androidx.compose.ui.unit.a.m(cls, "View Mapper could not find value for key in generic dummy view model ")));
                }
            } else {
                in.swiggy.android.mvvm.recyclerview.adapter.a aVar2 = (in.swiggy.android.mvvm.recyclerview.adapter.a) map.get(obj.getClass());
                i3 = aVar2 != null ? aVar2.b : 0;
                if (map.get(obj.getClass()) == null) {
                    w.l("DishAdapter", new Exception("View Mapper could not find value for key " + kotlin.jvm.internal.q.a(obj.getClass())));
                }
                if ((obj instanceof c0) && ((c0) obj).b2) {
                    descriptionType = DescriptionType.DESCRIPTION_MORE_CLICKED;
                }
            }
        } else {
            i3 = 0;
        }
        if (this.f56201g == null) {
            if (c.class.isAnonymousClass()) {
                name = c.class.getName();
                if (name.length() > 23) {
                    name = name.substring(name.length() - 23, name.length());
                }
            } else {
                name = c.class.getSimpleName();
                if (name.length() > 23) {
                    name = name.substring(0, 23);
                }
            }
            w.l(name, new Exception("Items null in getItemViewType"));
        }
        b bVar = new b(i3, descriptionType);
        Integer numValueOf = Integer.valueOf(bVar.hashCode());
        TreeMap treeMap = this.f56206l;
        if (treeMap.containsKey(numValueOf)) {
            return bVar.hashCode();
        }
        treeMap.put(Integer.valueOf(bVar.hashCode()), bVar);
        return bVar.hashCode();
    }

    @Override // androidx.recyclerview.widget.v0
    public final void n(w1 w1Var, int i2) {
        String name;
        int i3;
        String name2;
        String name3;
        l lVar = (l) w1Var;
        q qVar = this.f56201g;
        if (qVar != null) {
            Object obj = qVar.get(i2);
            boolean z = obj instanceof in.swiggy.android.mvvm.c;
            if (z) {
                lVar.K(false);
            }
            if (z) {
                return;
            }
            HashMap map = this.f56198d;
            if (z) {
                Class cls = ((in.swiggy.android.mvvm.c) obj).f57534a;
                in.swiggy.android.mvvm.recyclerview.adapter.a aVar = (in.swiggy.android.mvvm.recyclerview.adapter.a) map.get(cls.getClass());
                if (aVar != null) {
                    i3 = aVar.f57892a;
                } else {
                    if (qVar.getClass().isAnonymousClass()) {
                        name3 = qVar.getClass().getName();
                        if (name3.length() > 23) {
                            name3 = name3.substring(name3.length() - 23, name3.length());
                        }
                    } else {
                        name3 = qVar.getClass().getSimpleName();
                        if (name3.length() > 23) {
                            name3 = name3.substring(0, 23);
                        }
                    }
                    w.l(name3, new Exception(androidx.compose.ui.unit.a.m(cls, "View Mapper couldn't find value for key in generic dummy view model ")));
                    i3 = 0;
                }
            } else {
                in.swiggy.android.mvvm.recyclerview.adapter.a aVar2 = (in.swiggy.android.mvvm.recyclerview.adapter.a) map.get(obj.getClass());
                if (aVar2 != null) {
                    i3 = aVar2.f57892a;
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
                    w.l(name, new Exception("View Mapper can not find value for key " + kotlin.jvm.internal.q.a(obj.getClass())));
                    i3 = 0;
                }
            }
            z zVar = lVar.u;
            zVar.N(i3, obj);
            View view = zVar.f10142e;
            view.setTag(-124, obj);
            view.setTag(-125, Integer.valueOf(i2));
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
            if (this.f56204j != null) {
                view.setOnClickListener(this);
            }
            if (this.f56201g == null) {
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
                w.l(name2, new Exception("Items null in onBindViewHolder"));
            }
            zVar.j();
        }
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        String name;
        view.getClass();
        if (this.f56204j != null) {
            try {
                Object tag = view.getTag(-124);
                tag.getClass();
                Object tag2 = view.getTag(-125);
                tag2.getClass();
                int iIntValue = ((Integer) tag2).intValue();
                in.swiggy.android.mvvm.recyclerview.adapter.d dVar = this.f56204j;
                if (dVar != null) {
                    dVar.a(iIntValue, tag);
                }
            } catch (Exception e2) {
                if (c.class.isAnonymousClass()) {
                    name = c.class.getName();
                    if (name.length() > 23) {
                        name = name.substring(name.length() - 23, name.length());
                    }
                } else {
                    name = c.class.getSimpleName();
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

    @Override // androidx.recyclerview.widget.v0
    public final w1 p(int i2, ViewGroup viewGroup) {
        z zVarC;
        b bVar = (b) this.f56206l.get(Integer.valueOf(i2));
        int i3 = bVar != null ? bVar.f56189a : 0;
        in.swiggy.android.commonsui.rv.c cVar = this.f56199e;
        if (cVar != null && (zVarC = cVar.c(i3, BusinessLine.Food, false)) != null) {
            return new l(zVarC);
        }
        if (this.f56202h == null) {
            LayoutInflater layoutInflaterFrom = LayoutInflater.from(viewGroup.getContext());
            layoutInflaterFrom.getClass();
            this.f56202h = layoutInflaterFrom;
        }
        LayoutInflater layoutInflater = this.f56202h;
        if (layoutInflater == null) {
            Intrinsics.l("layoutInflater");
            throw null;
        }
        z zVarD = androidx.databinding.h.d(layoutInflater, i3, viewGroup, false, null);
        zVarD.getClass();
        return new l(zVarD);
    }

    @Override // androidx.recyclerview.widget.v0
    public final void q(RecyclerView recyclerView) {
        q qVar = this.f56201g;
        if (qVar != null) {
            ((ObservableArrayList) qVar).c((m) this.f56203i.getF87262a());
        }
        q qVar2 = this.f56201g;
        if (qVar2 != null) {
            ArrayList arrayList = new ArrayList();
            for (Object obj : qVar2) {
                if (obj instanceof in.swiggy.android.mvvm.base.a) {
                    arrayList.add(obj);
                }
            }
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                ((in.swiggy.android.mvvm.base.a) it.next()).onRelease();
            }
        }
    }

    public final void w(byte b) {
        for (o oVar : (Set) this.f56205k.getF87262a()) {
            if (b == 2) {
                oVar.a();
            } else if (b == 1) {
                oVar.b();
            }
        }
    }

    public final void x(Collection collection) {
        q qVar = this.f56201g;
        if (qVar == collection) {
            return;
        }
        this.f56200f = qVar != null ? qVar.size() : 0;
        q qVar2 = this.f56201g;
        Lazy lazy = this.f56203i;
        if (qVar2 != null) {
            ((ObservableArrayList) qVar2).c((m) lazy.getF87262a());
        }
        this.f56201g = null;
        w((byte) 2);
        h();
        this.f56200f = collection != null ? collection.size() : 0;
        if (collection instanceof q) {
            q qVar3 = (q) collection;
            this.f56201g = qVar3;
            ((ObservableArrayList) qVar3).a((m) lazy.getF87262a());
            q qVar4 = this.f56201g;
            if (qVar4 != null) {
                k(0, qVar4.size());
                return;
            }
            return;
        }
        if (collection == null) {
            this.f56201g = null;
            return;
        }
        ObservableArrayList observableArrayList = new ObservableArrayList();
        this.f56201g = observableArrayList;
        observableArrayList.a((m) lazy.getF87262a());
        q qVar5 = this.f56201g;
        if (qVar5 != null) {
            qVar5.addAll(collection);
        }
    }
}
