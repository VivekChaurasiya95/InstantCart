package in.swiggy.android.reels.view;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.databinding.DataBinderMapperImpl;
import androidx.databinding.h;
import androidx.databinding.z;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.d;
import androidx.recyclerview.widget.v0;
import androidx.recyclerview.widget.w1;
import defpackage.b0;
import in.swiggy.android.perfkit.jankstats.i;
import in.swiggy.dls.componentkit.reels.e;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.a0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class c extends v0 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f62506d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f62507e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f62508f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f62509g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final d f62510h = new d(this, new in.swiggy.android.dls.filterchip.dropdown.c(4));

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public RecyclerView f62511i;

    public c(String str, boolean z) {
        this.f62506d = str;
        this.f62507e = z;
    }

    public final void A(Function1 function1) {
        Iterator it = a0.j(Integer.valueOf(this.f62508f - 1), Integer.valueOf(this.f62508f), Integer.valueOf(this.f62508f + 1)).iterator();
        while (it.hasNext()) {
            int iIntValue = ((Number) it.next()).intValue();
            if (Intrinsics.e(this.f62506d, "BUSINESS_LINE_REGULAR")) {
                a aVar = (a) w(iIntValue);
                if (aVar != null) {
                    function1.invoke(aVar);
                }
            } else {
                b bVar = (b) w(iIntValue);
                if (bVar != null) {
                    function1.invoke(bVar);
                }
            }
        }
    }

    @Override // androidx.recyclerview.widget.v0
    public final int e() {
        return this.f62510h.f11413f.size();
    }

    @Override // androidx.recyclerview.widget.v0
    public final void m(RecyclerView recyclerView) {
        this.f62511i = recyclerView;
    }

    @Override // androidx.recyclerview.widget.v0
    public final void n(w1 w1Var, int i2) {
        in.swiggy.android.mxn.feature.reels.a aVar = (in.swiggy.android.mxn.feature.reels.a) this.f62510h.f11413f.get(i2);
        if (w1Var instanceof b) {
            if (aVar instanceof in.swiggy.android.reels.viewmodel.b) {
                in.swiggy.android.reels.viewmodel.b bVar = (in.swiggy.android.reels.viewmodel.b) aVar;
                bVar.z.f(0);
                b bVar2 = (b) w1Var;
                bVar2.u.w.setDataModel((e) bVar.k());
                bVar2.a(bVar2.v.f62509g);
                return;
            }
            return;
        }
        if ((w1Var instanceof a) && (aVar instanceof in.swiggy.android.mxn.feature.reels.d)) {
            a aVar2 = (a) w1Var;
            c cVar = aVar2.v;
            aVar2.u.w.setDataModel(((in.swiggy.android.mxn.feature.reels.d) aVar).j(cVar.f62507e));
            aVar2.a(cVar.f62509g);
        }
    }

    @Override // androidx.recyclerview.widget.v0
    public final w1 p(int i2, ViewGroup viewGroup) {
        if (Intrinsics.e(this.f62506d, "BUSINESS_LINE_REGULAR")) {
            LayoutInflater layoutInflaterFrom = LayoutInflater.from(viewGroup.getContext());
            int i3 = in.swiggy.android.reels.databinding.c.y;
            DataBinderMapperImpl dataBinderMapperImpl = h.f10124a;
            in.swiggy.android.reels.databinding.c cVar = (in.swiggy.android.reels.databinding.c) z.s(layoutInflaterFrom, in.swiggy.android.reels.d.item_food_reels, viewGroup, false, null);
            cVar.getClass();
            return new a(this, cVar);
        }
        LayoutInflater layoutInflaterFrom2 = LayoutInflater.from(viewGroup.getContext());
        int i4 = in.swiggy.android.reels.databinding.d.y;
        DataBinderMapperImpl dataBinderMapperImpl2 = h.f10124a;
        in.swiggy.android.reels.databinding.d dVar = (in.swiggy.android.reels.databinding.d) z.s(layoutInflaterFrom2, in.swiggy.android.reels.d.item_reels, viewGroup, false, null);
        dVar.getClass();
        return new b(this, dVar);
    }

    @Override // androidx.recyclerview.widget.v0
    public final void q(RecyclerView recyclerView) {
        this.f62511i = null;
    }

    public final b0 w(int i2) {
        if (i2 >= this.f62510h.f11413f.size()) {
            return null;
        }
        RecyclerView recyclerView = this.f62511i;
        Object objL = recyclerView != null ? recyclerView.L(i2) : null;
        if (objL instanceof b0) {
            return (b0) objL;
        }
        return null;
    }

    public final void x() {
        A(new i(29));
    }

    public final void y() {
        boolean zE = Intrinsics.e(this.f62506d, "BUSINESS_LINE_REGULAR");
        int i2 = this.f62508f;
        if (zE) {
            a aVar = (a) w(i2);
            if (aVar != null) {
                aVar.e();
                return;
            }
            return;
        }
        b bVar = (b) w(i2);
        if (bVar != null) {
            bVar.e();
        }
    }

    public final void z(List list) {
        list.getClass();
        this.f62510h.b(list, null);
    }
}
