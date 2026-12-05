package in.swiggy.android.feature.search;

import android.os.Handler;
import in.swiggy.android.menu.header.l0;
import in.swiggy.android.menucommons.datamodel.h1;
import in.swiggy.android.tejas.commons.listing.grid.model.WidgetType;
import java.util.LinkedHashMap;
import kotlin.Pair;
import kotlin.collections.p0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class u implements in.swiggy.android.commoninterfaces.k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f50505a;
    public final /* synthetic */ in.swiggy.android.mvvm.base.a b;

    public /* synthetic */ u(in.swiggy.android.mvvm.base.a aVar, int i2) {
        this.f50505a = i2;
        this.b = aVar;
    }

    @Override // in.swiggy.android.commoninterfaces.k
    public final void a() {
        WidgetType widgetType;
        int i2 = this.f50505a;
        int i3 = 6;
        String str = "menu";
        LinkedHashMap linkedHashMap = null;
        final int i4 = 0;
        in.swiggy.android.mvvm.base.a aVar = this.b;
        switch (i2) {
            case 0:
                final v vVar = (v) aVar;
                new Handler().postDelayed(new Runnable() { // from class: in.swiggy.android.feature.search.t
                    @Override // java.lang.Runnable
                    public final void run() {
                        v vVar2 = vVar;
                        if (Intrinsics.e(vVar2.f5().f50488a, in.swiggy.android.searchkit.j.f63590c)) {
                            vVar2.N2.f(true);
                        }
                    }
                }, 100L);
                return;
            case 1:
                final in.swiggy.android.menu.header.h0 h0Var = (in.swiggy.android.menu.header.h0) aVar;
                if (h0Var.Z1) {
                    in.swiggy.android.perfmetrics.b bVar = in.swiggy.android.perfmetrics.h.f62120a;
                    in.swiggy.android.perfmetrics.h.b(new in.swiggy.android.perfmetrics.f(i3, str, linkedHashMap));
                    h1 h1Var = h0Var.t;
                    if (h1Var == null) {
                        Intrinsics.l("menuItemRestaurant");
                        throw null;
                    }
                    h1Var.f56065c = Long.valueOf(System.currentTimeMillis());
                    h0Var.Z1 = false;
                    new Handler().postDelayed(new Runnable() { // from class: in.swiggy.android.menu.header.g0
                        @Override // java.lang.Runnable
                        public final void run() {
                            int i5 = i4;
                            in.swiggy.android.menucommons.datamodel.h0 h0Var2 = in.swiggy.android.menucommons.datamodel.h0.f56063a;
                            in.swiggy.android.menucommons.datamodel.g0 g0Var = in.swiggy.android.menucommons.datamodel.g0.f56061a;
                            in.swiggy.android.mvvm.aarch.a aVar2 = h0Var;
                            switch (i5) {
                                case 0:
                                    h0 h0Var3 = (h0) aVar2;
                                    dagger.a aVar3 = h0Var3.H;
                                    if (aVar3 == null) {
                                        Intrinsics.l("swiggyDataSourceHandler");
                                        throw null;
                                    }
                                    if (!((Boolean) ((in.swiggy.android.apputils.c0) aVar3.get()).f30301e.getF87262a()).booleanValue()) {
                                        h0Var3.U3().f56022a.setValue(new in.swiggy.android.commons.utils.l(g0Var));
                                    }
                                    h0Var3.U3().f56022a.setValue(new in.swiggy.android.commons.utils.l(h0Var2));
                                    return;
                                default:
                                    l0 l0Var = (l0) aVar2;
                                    dagger.a aVar4 = l0Var.I;
                                    if (aVar4 == null) {
                                        Intrinsics.l("swiggyDataSourceHandler");
                                        throw null;
                                    }
                                    if (!((Boolean) ((in.swiggy.android.apputils.c0) aVar4.get()).f30301e.getF87262a()).booleanValue()) {
                                        l0Var.V3().f56022a.setValue(new in.swiggy.android.commons.utils.l(g0Var));
                                    }
                                    l0Var.V3().f56022a.setValue(new in.swiggy.android.commons.utils.l(h0Var2));
                                    return;
                            }
                        }
                    }, 100L);
                    return;
                }
                return;
            case 2:
                final l0 l0Var = (l0) aVar;
                if (l0Var.W1) {
                    in.swiggy.android.perfmetrics.b bVar2 = in.swiggy.android.perfmetrics.h.f62120a;
                    in.swiggy.android.perfmetrics.h.b(new in.swiggy.android.perfmetrics.f(i3, str, linkedHashMap));
                    h1 h1Var2 = l0Var.v;
                    if (h1Var2 == null) {
                        Intrinsics.l("menuItemRestaurant");
                        throw null;
                    }
                    h1Var2.f56065c = Long.valueOf(System.currentTimeMillis());
                    l0Var.W1 = false;
                    final int i5 = 1;
                    new Handler().postDelayed(new Runnable() { // from class: in.swiggy.android.menu.header.g0
                        @Override // java.lang.Runnable
                        public final void run() {
                            int i6 = i5;
                            in.swiggy.android.menucommons.datamodel.h0 h0Var2 = in.swiggy.android.menucommons.datamodel.h0.f56063a;
                            in.swiggy.android.menucommons.datamodel.g0 g0Var = in.swiggy.android.menucommons.datamodel.g0.f56061a;
                            in.swiggy.android.mvvm.aarch.a aVar2 = l0Var;
                            switch (i6) {
                                case 0:
                                    h0 h0Var3 = (h0) aVar2;
                                    dagger.a aVar3 = h0Var3.H;
                                    if (aVar3 == null) {
                                        Intrinsics.l("swiggyDataSourceHandler");
                                        throw null;
                                    }
                                    if (!((Boolean) ((in.swiggy.android.apputils.c0) aVar3.get()).f30301e.getF87262a()).booleanValue()) {
                                        h0Var3.U3().f56022a.setValue(new in.swiggy.android.commons.utils.l(g0Var));
                                    }
                                    h0Var3.U3().f56022a.setValue(new in.swiggy.android.commons.utils.l(h0Var2));
                                    return;
                                default:
                                    l0 l0Var2 = (l0) aVar2;
                                    dagger.a aVar4 = l0Var2.I;
                                    if (aVar4 == null) {
                                        Intrinsics.l("swiggyDataSourceHandler");
                                        throw null;
                                    }
                                    if (!((Boolean) ((in.swiggy.android.apputils.c0) aVar4.get()).f30301e.getF87262a()).booleanValue()) {
                                        l0Var2.V3().f56022a.setValue(new in.swiggy.android.commons.utils.l(g0Var));
                                    }
                                    l0Var2.V3().f56022a.setValue(new in.swiggy.android.commons.utils.l(h0Var2));
                                    return;
                            }
                        }
                    }, 100L);
                    return;
                }
                return;
            case 3:
                in.swiggy.android.widget.rxcards.viewmodels.j jVar = (in.swiggy.android.widget.rxcards.viewmodels.j) aVar;
                if (jVar.p == 0 && jVar.T1 && (widgetType = jVar.v) != null) {
                    jVar.K.a(jVar.s, p0.i(new Pair("rendered_widget_type", "WIDGET_TYPE_SIMILAR_RESTAURANTS"), new Pair("number_of_similar_cards", String.valueOf(jVar.w)), new Pair("expected_widget_type", widgetType.name())));
                }
                jVar.T1 = false;
                return;
            default:
                in.swiggy.android.widget.rxcards.viewmodels.p pVar = (in.swiggy.android.widget.rxcards.viewmodels.p) aVar;
                if (pVar.f78007l) {
                    in.swiggy.android.perfmetrics.b bVar3 = in.swiggy.android.perfmetrics.h.f62120a;
                    in.swiggy.android.perfmetrics.h.b(new in.swiggy.android.perfmetrics.c("event-first-load-explore"));
                }
                pVar.f78007l = false;
                return;
        }
    }
}
