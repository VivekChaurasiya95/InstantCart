package in.swiggy.android.feature.search;

import androidx.compose.foundation.lazy.layout.r1;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import java.util.List;
import java.util.Stack;
import kotlin.collections.CollectionsKt;

/* JADX INFO: loaded from: classes6.dex */
public final class g0 implements in.swiggy.android.apputils.interfaces.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final r1 f50384a;

    public g0(r1 r1Var) {
        r1Var.getClass();
        this.f50384a = r1Var;
    }

    public static boolean e(int i2, List list) {
        list.getClass();
        if (in.swiggy.android.apputils.interfaces.d.l(kotlin.jvm.internal.q.a(in.swiggy.android.widget.rxcards.kit.contracts.c.class), i2, list)) {
            Object objW = CollectionsKt.W(i2, list);
            in.swiggy.android.widget.rxcards.kit.contracts.c cVar = objW instanceof in.swiggy.android.widget.rxcards.kit.contracts.c ? (in.swiggy.android.widget.rxcards.kit.contracts.c) objW : null;
            if (cVar != null ? ((in.swiggy.android.widget.rxcards.viewmodels.rig.r) cVar).f78101a.getIsPartOfRdgCollection() : false) {
                return true;
            }
        }
        return in.swiggy.android.apputils.interfaces.d.l(kotlin.jvm.internal.q.a(in.swiggy.android.widget.rxcards.kit.contracts.g.class), i2, list) || in.swiggy.android.apputils.interfaces.d.l(kotlin.jvm.internal.q.a(in.swiggy.android.widget_item_dinersone_restaurant_kit.g.class), i2, list) || in.swiggy.android.apputils.interfaces.d.l(kotlin.jvm.internal.q.a(in.swiggy.android.mxn.feature.dineout.entityTile.viewModel.k.class), i2, list);
    }

    @Override // in.swiggy.android.apputils.interfaces.d
    public final boolean a(in.swiggy.android.mvvm.base.a aVar) {
        aVar.getClass();
        return aVar instanceof in.swiggy.android.feature.search.collections.f;
    }

    @Override // in.swiggy.android.apputils.interfaces.d
    public final void b(in.swiggy.android.mvvm.base.a aVar, in.swiggy.android.mvvm.base.a aVar2) {
        aVar.getClass();
    }

    @Override // in.swiggy.android.apputils.interfaces.d
    public final boolean c(in.swiggy.android.mvvm.base.a aVar) {
        aVar.getClass();
        return ((aVar instanceof in.swiggy.android.mxn.grid.nativemxn.o) || (aVar instanceof in.swiggy.android.pagination.viewmodels.a)) ? false : true;
    }

    @Override // in.swiggy.android.apputils.interfaces.d
    public final boolean d(in.swiggy.android.mvvm.base.a aVar) {
        aVar.getClass();
        return aVar instanceof in.swiggy.android.widget.rxcards.kit.contracts.c;
    }

    @Override // in.swiggy.android.apputils.interfaces.d
    public final boolean f(in.swiggy.android.mvvm.base.a aVar) {
        aVar.getClass();
        return aVar instanceof in.swiggy.android.discovery.viewmodels.e;
    }

    @Override // in.swiggy.android.apputils.interfaces.d
    public final void g(in.swiggy.android.mvvm.base.a aVar) {
        aVar.getClass();
    }

    @Override // in.swiggy.android.apputils.interfaces.d
    public final boolean h(in.swiggy.android.mvvm.base.a aVar) {
        aVar.getClass();
        return aVar instanceof in.swiggy.android.dish.dishviewmodels.u;
    }

    @Override // in.swiggy.android.apputils.interfaces.d
    public final boolean i(int i2, List list) {
        list.getClass();
        return in.swiggy.android.apputils.interfaces.d.l(kotlin.jvm.internal.q.a(in.swiggy.android.widget.rxcards.kit.contracts.c.class), i2, list);
    }

    public final void j(BusinessLine businessLine, String str, String str2) {
        str.getClass();
        str2.getClass();
        businessLine.getClass();
        Object objW = CollectionsKt.W(0, (Stack) this.f50384a.f4070d);
        in.swiggy.android.searchlanding.y yVar = objW instanceof in.swiggy.android.searchlanding.y ? (in.swiggy.android.searchlanding.y) objW : null;
        if (yVar != null) {
            in.swiggy.android.searchlanding.recents.e.f(yVar.o4(), str, "", str2, businessLine, null, null, 48);
        }
    }

    @Override // in.swiggy.android.apputils.interfaces.d
    public final in.swiggy.android.pagination.viewmodels.a k(int i2, int i3) {
        return new in.swiggy.android.pagination.viewmodels.a(i2, i3);
    }

    @Override // in.swiggy.android.apputils.interfaces.d
    public final boolean m(in.swiggy.android.mvvm.base.a aVar) {
        aVar.getClass();
        if ((aVar instanceof in.swiggy.android.pagination.viewmodels.a) || (aVar instanceof in.swiggy.android.searchcommons.q)) {
            return false;
        }
        boolean z = aVar instanceof in.swiggy.android.feature.search.facets.f;
        if (z) {
            in.swiggy.android.feature.search.facets.f fVar = z ? (in.swiggy.android.feature.search.facets.f) aVar : null;
            if (fVar == null || !fVar.u1()) {
                return false;
            }
        }
        return true;
    }
}
