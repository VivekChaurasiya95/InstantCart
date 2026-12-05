package in.swiggy.android.mxn.grid.helpers;

import android.content.SharedPreferences;
import android.graphics.Rect;
import android.os.Handler;
import android.view.View;
import android.widget.LinearLayout;
import androidx.databinding.ObservableField;
import androidx.databinding.q;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.d1;
import com.payu.threedsui.constants.UIConstant;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.commons.utils.w;
import in.swiggy.android.listingkit.interfaces.l;
import in.swiggy.android.listingkit.interfaces.m;
import in.swiggy.android.mvvm.p;
import in.swiggy.android.mxn.feature.stackedwidget.n;
import in.swiggy.android.mxn.grid.nativemxn.o;
import in.swiggy.android.mxn.grid.nativemxn.u;
import in.swiggy.dls.componentkit.restaurantlist.datamodels.g0;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.a0;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes6.dex */
public final class f extends l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List f59406a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f59407c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Integer f59408d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Function0 f59409e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public WeakReference f59410f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final i f59411g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public WeakReference f59412h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f59413i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f59414j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final HashSet f59415k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final HashSet f59416l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final Lazy f59417m;
    public boolean n;
    public float o;

    public f(q qVar, String str, Integer num, in.swiggy.android.feature.rating.sampling.ui.c cVar, int i2) {
        str = (i2 & 2) != 0 ? null : str;
        boolean z = (i2 & 4) == 0;
        num = (i2 & 8) != 0 ? null : num;
        Function0 function0 = (i2 & 16) != 0 ? e.f59405a : cVar;
        qVar.getClass();
        this.f59406a = qVar;
        this.b = str;
        this.f59407c = z;
        this.f59408d = num;
        this.f59409e = function0;
        this.f59411g = new i(qVar);
        this.f59413i = true;
        this.f59414j = true;
        this.f59415k = new HashSet();
        this.f59416l = new HashSet();
        this.f59417m = LazyKt.lazy(new p(20));
    }

    @Override // androidx.recyclerview.widget.f1
    public final void a(View view) {
        RecyclerView recyclerView;
        view.getClass();
        WeakReference weakReference = this.f59412h;
        if (weakReference == null || (recyclerView = (RecyclerView) weakReference.get()) == null) {
            return;
        }
        i iVar = this.f59411g;
        iVar.getClass();
        LinearLayoutManager linearLayoutManager = (LinearLayoutManager) recyclerView.getLayoutManager();
        int i2 = 0;
        for (Object obj : (List) iVar.f59419c) {
            int i3 = i2 + 1;
            if (i2 < 0) {
                a0.p();
                throw null;
            }
            in.swiggy.android.mvvm.base.a aVar = (in.swiggy.android.mvvm.base.a) obj;
            View viewC = linearLayoutManager != null ? linearLayoutManager.C(i2) : null;
            in.swiggy.android.listingkit.interfaces.g gVarP = i.p(aVar);
            if (viewC != null && viewC.equals(view) && gVarP != null && in.swiggy.android.nux.loginlimit.h.F(view) <= 50.0d) {
                iVar.b = i2;
                gVarP.e(0);
                if (iVar.b == iVar.f59418a) {
                    iVar.f59418a = -1;
                }
            }
            i2 = i3;
        }
    }

    @Override // androidx.recyclerview.widget.f1
    public final void b(View view) {
        view.getClass();
    }

    @Override // androidx.recyclerview.widget.i1
    public final void c(RecyclerView recyclerView, int i2) {
        if (i2 != 0) {
            g();
            return;
        }
        this.f59414j = true;
        j(recyclerView);
        h(recyclerView);
        q(recyclerView, true);
        ((Handler) this.f59417m.getF87262a()).postDelayed(new c(this, recyclerView, 0), UIConstant.DOUBLE_CLICK_TIME_INTERVAL);
    }

    @Override // androidx.recyclerview.widget.i1
    public final void d(RecyclerView recyclerView, int i2, int i3) {
        if (this.f59414j) {
            o(recyclerView);
            List list = this.f59406a;
            List<in.swiggy.android.mvvm.base.a> list2 = list;
            if (!(list2 instanceof Collection) || !list2.isEmpty()) {
                for (in.swiggy.android.mvvm.base.a aVar : list2) {
                    if ((aVar instanceof u) || (aVar instanceof in.swiggy.android.mxn.feature.menuv2.viewmodels.a) || (aVar instanceof o) || (aVar instanceof in.swiggy.android.mxn.feature.habitforming.b) || (aVar instanceof in.swiggy.android.instamart_widgets.inlinebanner.d) || (aVar instanceof in.swiggy.android.instamart_widgets.featuredproducts.l) || (aVar instanceof g) || (aVar instanceof in.swiggy.android.widget.rxcards.kit.contracts.d) || (aVar instanceof in.swiggy.android.widget.stackedDiscovery.viewmodels.l) || (aVar instanceof in.swiggy.android.widget_item_dinersone_restaurant_kit.f) || (aVar instanceof n)) {
                        d1 layoutManager = recyclerView.getLayoutManager();
                        layoutManager.getClass();
                        LinearLayoutManager linearLayoutManager = (LinearLayoutManager) layoutManager;
                        int iB1 = linearLayoutManager.b1();
                        int iD1 = linearLayoutManager.d1();
                        if (iB1 <= iD1) {
                            while (true) {
                                View viewC = linearLayoutManager.C(iB1);
                                if (viewC != null) {
                                    in.swiggy.android.mvvm.base.a aVar2 = (in.swiggy.android.mvvm.base.a) CollectionsKt.W(iB1, list);
                                    if ((aVar2 instanceof u) || (aVar2 instanceof in.swiggy.android.mxn.feature.menuv2.viewmodels.a) || (aVar2 instanceof in.swiggy.android.mxn.feature.habitforming.b) || (aVar2 instanceof in.swiggy.android.instamart_widgets.inlinebanner.d) || (aVar2 instanceof in.swiggy.android.instamart_widgets.featuredproducts.l) || (aVar2 instanceof o) || (aVar2 instanceof g) || (aVar2 instanceof in.swiggy.android.widget.rxcards.kit.contracts.d) || (aVar2 instanceof in.swiggy.android.widget.stackedDiscovery.viewmodels.l) || (aVar2 instanceof in.swiggy.android.widget.clustercard.i) || (aVar2 instanceof n)) {
                                        double dF = in.swiggy.android.nux.loginlimit.h.F(viewC);
                                        in.swiggy.android.listingkit.interfaces.g gVar = aVar2 instanceof in.swiggy.android.listingkit.interfaces.g ? (in.swiggy.android.listingkit.interfaces.g) aVar2 : null;
                                        if (gVar != null) {
                                            gVar.e((int) dF);
                                            gVar.D(in.swiggy.android.dovoucher.di.a.q(viewC));
                                        }
                                    }
                                }
                                if (iB1 == iD1) {
                                    break;
                                } else {
                                    iB1++;
                                }
                            }
                        }
                        i(recyclerView);
                        break;
                    }
                }
            }
        }
        if (i3 > 0) {
            k(recyclerView, false);
            q(recyclerView, false);
        }
    }

    @Override // in.swiggy.android.listingkit.interfaces.l
    public final void e(RecyclerView recyclerView) {
        Object next;
        RecyclerView recyclerView2;
        recyclerView.getClass();
        o(recyclerView);
        boolean z = this.f59407c;
        if (z) {
            r(recyclerView, z);
        }
        this.f59411g.f59418a = -1;
        List<in.swiggy.android.mvvm.base.a> list = this.f59406a;
        for (in.swiggy.android.mvvm.base.a aVar : list) {
            if (in.swiggy.android.mxn.utils.g.a(aVar) || (aVar instanceof g) || (aVar instanceof in.swiggy.android.widget.stackedDiscovery.viewmodels.l) || (aVar instanceof in.swiggy.android.mxn.feature.dineout.entityTile.viewModel.b)) {
                j(recyclerView);
            }
        }
        WeakReference weakReference = this.f59412h;
        if (weakReference != null && (recyclerView2 = (RecyclerView) weakReference.get()) != null) {
            i(recyclerView2);
        }
        Iterator it = list.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!(((in.swiggy.android.mvvm.base.a) next) instanceof in.swiggy.android.mxn.feature.dineout.featureAds.viewModel.d));
        if (CollectionsKt.N(list, (in.swiggy.android.mvvm.base.a) next)) {
            recyclerView.post(new c(this, recyclerView, 1));
        }
    }

    @Override // in.swiggy.android.listingkit.interfaces.l
    public final void f(RecyclerView recyclerView) {
        recyclerView.getClass();
        this.f59412h = new WeakReference(recyclerView);
    }

    public final void g() {
        ((Handler) this.f59417m.getF87262a()).removeCallbacksAndMessages(null);
    }

    public final void h(RecyclerView recyclerView) {
        d1 layoutManager = recyclerView.getLayoutManager();
        layoutManager.getClass();
        LinearLayoutManager linearLayoutManager = (LinearLayoutManager) layoutManager;
        int i2 = 0;
        for (Object obj : this.f59406a) {
            int i3 = i2 + 1;
            if (i2 < 0) {
                a0.p();
                throw null;
            }
            in.swiggy.android.mvvm.base.a aVar = (in.swiggy.android.mvvm.base.a) obj;
            if ((aVar instanceof u) || (aVar instanceof o) || (aVar instanceof in.swiggy.android.mxn.feature.menuv2.viewmodels.a) || (aVar instanceof in.swiggy.android.mxn.feature.habitforming.b) || (aVar instanceof in.swiggy.android.instamart_widgets.inlinebanner.d) || (aVar instanceof in.swiggy.android.instamart_widgets.featuredproducts.l) || (aVar instanceof in.swiggy.android.widget.multisizemxn.d) || (aVar instanceof g) || (aVar instanceof in.swiggy.android.widget.stackedDiscovery.viewmodels.l) || (aVar instanceof in.swiggy.android.dodineoutwidgets.viewmodels.offers.d) || (aVar instanceof m) || (aVar instanceof in.swiggy.android.mxn.feature.dineout.entityTile.viewModel.g) || (aVar instanceof in.swiggy.android.mxn.feature.dineout.featureAds.viewModel.d) || (aVar instanceof in.swiggy.android.widget.clustercard.i) || (aVar instanceof n)) {
                View viewC = linearLayoutManager.C(i2);
                if (viewC != null) {
                    final double dF = in.swiggy.android.nux.loginlimit.h.F(viewC);
                    in.swiggy.android.listingkit.interfaces.g gVar = aVar instanceof in.swiggy.android.listingkit.interfaces.g ? (in.swiggy.android.listingkit.interfaces.g) aVar : null;
                    if (gVar != null) {
                        gVar.e((int) dF);
                        gVar.D(in.swiggy.android.dovoucher.di.a.q(viewC));
                    }
                    in.swiggy.android.mxn.feature.dineout.featureAds.viewModel.d dVar = aVar instanceof in.swiggy.android.mxn.feature.dineout.featureAds.viewModel.d ? (in.swiggy.android.mxn.feature.dineout.featureAds.viewModel.d) aVar : null;
                    if (dVar != null) {
                        dVar.e((int) dF);
                    }
                    in.swiggy.android.dodineoutwidgets.viewmodels.offers.d dVar2 = aVar instanceof in.swiggy.android.dodineoutwidgets.viewmodels.offers.d ? (in.swiggy.android.dodineoutwidgets.viewmodels.offers.d) aVar : null;
                    if (dVar2 != null) {
                        int i4 = (int) dF;
                        dVar2.E = i4;
                        dVar2.D.f(i4);
                        if (i4 < 80) {
                            dVar2.I1(null);
                        }
                    }
                    m mVar = aVar instanceof m ? (m) aVar : null;
                    if (mVar != null) {
                        mVar.O2(new Function1() { // from class: in.swiggy.android.mxn.grid.helpers.d
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj2) {
                                in.swiggy.android.listingkit.interfaces.n nVar = (in.swiggy.android.listingkit.interfaces.n) obj2;
                                nVar.getClass();
                                nVar.e((int) dF);
                                return Unit.f87273a;
                            }
                        });
                    }
                } else {
                    in.swiggy.android.listingkit.interfaces.g gVar2 = aVar instanceof in.swiggy.android.listingkit.interfaces.g ? (in.swiggy.android.listingkit.interfaces.g) aVar : null;
                    if (gVar2 != null) {
                        gVar2.e(0);
                        gVar2.D(null);
                    }
                    in.swiggy.android.mxn.feature.dineout.featureAds.viewModel.d dVar3 = aVar instanceof in.swiggy.android.mxn.feature.dineout.featureAds.viewModel.d ? (in.swiggy.android.mxn.feature.dineout.featureAds.viewModel.d) aVar : null;
                    if (dVar3 != null) {
                        dVar3.e(0);
                    }
                }
            }
            i2 = i3;
        }
    }

    public final void i(RecyclerView recyclerView) {
        int i2;
        d1 layoutManager = recyclerView.getLayoutManager();
        LinearLayoutManager linearLayoutManager = layoutManager instanceof LinearLayoutManager ? (LinearLayoutManager) layoutManager : null;
        if (linearLayoutManager == null) {
            return;
        }
        int iB1 = linearLayoutManager.b1();
        int iD1 = linearLayoutManager.d1();
        List list = this.f59406a;
        if (iB1 > iD1) {
            i2 = -1;
            break;
        }
        i2 = iB1;
        while (true) {
            in.swiggy.android.mvvm.base.a aVar = (in.swiggy.android.mvvm.base.a) CollectionsKt.W(i2, list);
            View viewC = linearLayoutManager.C(i2);
            if (aVar != null && viewC != null && (aVar instanceof in.swiggy.android.listingkit.interfaces.p) && ((in.swiggy.android.listingkit.interfaces.p) aVar).w()) {
                WeakReference weakReference = this.f59410f;
                if (weakReference != null) {
                }
                int iF = (int) in.swiggy.android.nux.loginlimit.h.F(viewC);
                int i3 = (int) this.o;
                int[] iArr = new int[2];
                viewC.getLocationOnScreen(iArr);
                boolean z = iArr[1] < i3;
                if (iF >= 50 && !z) {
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
            in.swiggy.android.mvvm.base.a aVar2 = (in.swiggy.android.mvvm.base.a) CollectionsKt.W(iB1, list);
            if (linearLayoutManager.C(iB1) != null && (aVar2 instanceof in.swiggy.android.listingkit.interfaces.p)) {
                in.swiggy.android.listingkit.interfaces.p pVar = (in.swiggy.android.listingkit.interfaces.p) aVar2;
                if (pVar.w()) {
                    pVar.f3(iB1 == i2 ? 100 : 0);
                }
            }
            if (iB1 == iD1) {
                return;
            } else {
                iB1++;
            }
        }
    }

    public final void j(RecyclerView recyclerView) {
        in.swiggy.android.listingkit.interfaces.g gVarP;
        i iVar = this.f59411g;
        List list = (List) iVar.f59419c;
        recyclerView.getClass();
        try {
            d1 layoutManager = recyclerView.getLayoutManager();
            layoutManager.getClass();
            LinearLayoutManager linearLayoutManager = (LinearLayoutManager) layoutManager;
            int iB1 = linearLayoutManager.b1();
            int iD1 = linearLayoutManager.d1();
            if (iB1 > iD1) {
                return;
            }
            while (true) {
                View viewC = linearLayoutManager.C(iB1);
                if (viewC != null && iB1 < list.size() && (gVarP = i.p((in.swiggy.android.mvvm.base.a) list.get(iB1))) != null) {
                    if (in.swiggy.android.nux.loginlimit.h.F(viewC) > 50.0d) {
                        if (iVar.b == iB1 || iVar.f59418a != iB1) {
                            iVar.r();
                            gVarP.e(100);
                            iVar.f59418a = iB1;
                            iVar.b = -1;
                            return;
                        }
                        return;
                    }
                    if (iB1 == iVar.f59418a) {
                        iVar.r();
                        iVar.f59418a = -1;
                    }
                }
                if (iB1 == iD1) {
                    return;
                } else {
                    iB1++;
                }
            }
        } catch (Exception e2) {
            w.l(j.f59420a, e2);
        }
    }

    public final void k(RecyclerView recyclerView, boolean z) {
        int i2;
        int i3;
        if (!Intrinsics.e(this.b, "food-page")) {
            return;
        }
        LinearLayoutManager linearLayoutManager = (LinearLayoutManager) recyclerView.getLayoutManager();
        int iY0 = linearLayoutManager != null ? linearLayoutManager.Y0() : 0;
        int iC1 = linearLayoutManager != null ? linearLayoutManager.c1() : 0;
        if (iY0 > iC1) {
            return;
        }
        while (true) {
            if (iY0 != -1) {
                List list = this.f59406a;
                if (iY0 < list.size()) {
                    in.swiggy.android.mvvm.base.a aVar = (in.swiggy.android.mvvm.base.a) list.get(iY0);
                    if (aVar instanceof in.swiggy.android.widget.rxcards.kit.contracts.g) {
                        g0 g0Var = null;
                        View viewC = linearLayoutManager != null ? linearLayoutManager.C(iY0) : null;
                        Rect rect = new Rect();
                        Rect rect2 = (Rect) this.f59409e.invoke();
                        if (rect2 == null) {
                            rect2 = new Rect();
                        }
                        if (viewC != null) {
                            viewC.getGlobalVisibleRect(rect);
                        }
                        int i4 = rect2.top;
                        int i5 = rect.top;
                        if (i4 >= i5 || i5 >= (i2 = rect2.bottom) || (i3 = rect.bottom - i5) <= 0 || ((i2 - i5) * 100) / i3 <= 10.0f) {
                            in.swiggy.android.widget.rxcards.viewmodels.p pVar = (in.swiggy.android.widget.rxcards.viewmodels.p) ((in.swiggy.android.widget.rxcards.kit.contracts.g) aVar);
                            if (pVar.V0()) {
                                ObservableField observableField = pVar.g2;
                                if (z) {
                                    in.swiggy.android.widget.rxcards.explicitsignals.helper.c cVarP0 = pVar.P0();
                                    in.swiggy.android.apputils.models.a aVarA = pVar.f78008m.a();
                                    in.swiggy.android.apputils.models.h tooltipData = aVarA != null ? aVarA.getTooltipData() : null;
                                    SharedPreferences sharedPreferences = cVarP0.f77940h;
                                    int i6 = sharedPreferences.getInt("is_tooltip_shown_freq", 0);
                                    String tooltipText = tooltipData != null ? tooltipData.getIn.swiggy.android.tejas.commons.events.grid.model.EntityTileTextContainer.TITLE java.lang.String() : null;
                                    in.swiggy.android.widget.restaurant.commons.services.i iVar = cVarP0.f77935c;
                                    try {
                                        if (iVar.b() != null) {
                                            in.swiggy.android.apputils.models.b bVarB = iVar.b();
                                            String tooltipText2 = bVarB != null ? bVarB.getTooltipText() : null;
                                            if (tooltipText2 != null && tooltipText2.length() != 0) {
                                                in.swiggy.android.apputils.models.b bVarB2 = iVar.b();
                                                tooltipText = bVarB2 != null ? bVarB2.getTooltipText() : null;
                                            }
                                        }
                                    } catch (Exception unused) {
                                    }
                                    if (tooltipData != null && tooltipText != null && !StringsKt.T(tooltipText) && i6 < tooltipData.getFrequency() && !in.swiggy.android.widget.restaurant.commons.services.i.n) {
                                        sharedPreferences.edit().putInt("is_tooltip_shown_freq", i6 + 1).apply();
                                        in.swiggy.android.widget.restaurant.commons.services.i.n = true;
                                        in.swiggy.android.analytics.interfaces.a aVar2 = cVarP0.f77936d;
                                        aVar2.a(aVar2.s(cVarP0.f77938f, "impression-explicit-tooltip", "-", 9999, "explicit icon", cVarP0.f77944l));
                                        g0Var = new g0(tooltipText, Long.valueOf(tooltipData.getDuration() * 1000), new in.swiggy.android.dls.a(cVarP0.f77934a.getString(in.swiggy.android.widget.rxcards.g.explicit_tooltip_a11y), ""));
                                    }
                                }
                                observableField.f(g0Var);
                                return;
                            }
                            return;
                        }
                    }
                }
            }
            if (iY0 == iC1) {
                return;
            } else {
                iY0++;
            }
        }
    }

    public final void l() {
        WeakReference weakReference = this.f59412h;
        if (weakReference != null) {
            weakReference.clear();
        }
        WeakReference weakReference2 = this.f59410f;
        if (weakReference2 != null) {
            weakReference2.clear();
        }
    }

    public final void m() {
        Iterator it = this.f59415k.iterator();
        while (it.hasNext()) {
            ((in.swiggy.android.listingkit.interfaces.g) it.next()).c();
        }
        List list = this.f59406a;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (obj instanceof u) {
                arrayList.add(obj);
            }
        }
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            ArrayList arrayList2 = ((u) it2.next()).I;
            ArrayList arrayList3 = new ArrayList();
            for (Object obj2 : arrayList2) {
                if (obj2 instanceof in.swiggy.android.listingkit.interfaces.n) {
                    arrayList3.add(obj2);
                }
            }
            Iterator it3 = arrayList3.iterator();
            while (it3.hasNext()) {
                ((in.swiggy.android.listingkit.interfaces.n) it3.next()).c();
            }
        }
        ArrayList arrayList4 = new ArrayList();
        for (Object obj3 : list) {
            if (obj3 instanceof m) {
                arrayList4.add(obj3);
            }
        }
        Iterator it4 = arrayList4.iterator();
        while (it4.hasNext()) {
            ((m) it4.next()).O2(new in.swiggy.android.mxn.feature.reels.analytics.a(5));
        }
        g();
    }

    public final void n() {
        RecyclerView recyclerView;
        Iterator it = this.f59415k.iterator();
        while (it.hasNext()) {
            ((in.swiggy.android.listingkit.interfaces.g) it.next()).a();
        }
        WeakReference weakReference = this.f59412h;
        if (weakReference == null || (recyclerView = (RecyclerView) weakReference.get()) == null) {
            return;
        }
        i(recyclerView);
        h(recyclerView);
    }

    /* JADX WARN: Code duplicated, block: B:70:0x00ed A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:79:0x00ef A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:86:0x00fd A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:87:0x00f9 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:92:0x009c A[SYNTHETIC] */
    public final void o(RecyclerView recyclerView) {
        recyclerView.getClass();
        d1 layoutManager = recyclerView.getLayoutManager();
        LinearLayoutManager linearLayoutManager = layoutManager instanceof LinearLayoutManager ? (LinearLayoutManager) layoutManager : null;
        if (linearLayoutManager != null) {
            int iY0 = linearLayoutManager.Y0();
            int iC1 = linearLayoutManager.c1();
            HashSet hashSet = this.f59416l;
            List list = this.f59406a;
            if (iY0 <= iC1) {
                while (true) {
                    if (iY0 != -1 && iY0 < list.size()) {
                        in.swiggy.android.mvvm.base.a aVar = (in.swiggy.android.mvvm.base.a) list.get(iY0);
                        View viewC = linearLayoutManager.C(iY0);
                        if (in.swiggy.android.mxn.utils.g.a(aVar) && !this.n) {
                            j(recyclerView);
                            this.n = true;
                        }
                        g gVar = aVar instanceof g ? (g) aVar : null;
                        if ((gVar != null ? ((in.swiggy.android.clusterwidget.k) gVar).X0() : null) != null && !this.n) {
                            j(recyclerView);
                            this.n = true;
                        }
                        if ((aVar instanceof in.swiggy.android.widget.stackedDiscovery.viewmodels.l ? (in.swiggy.android.widget.stackedDiscovery.viewmodels.l) aVar : null) != null && !this.n) {
                            j(recyclerView);
                            this.n = true;
                        }
                        if (aVar instanceof in.swiggy.android.listingkit.interfaces.g) {
                            in.swiggy.android.listingkit.interfaces.g gVar2 = (in.swiggy.android.listingkit.interfaces.g) aVar;
                            gVar2.a();
                            gVar2.D(viewC != null ? in.swiggy.android.dovoucher.di.a.q(viewC) : null);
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
            HashSet hashSet2 = this.f59415k;
            for (in.swiggy.android.listingkit.interfaces.g gVar3 : CollectionsKt.t0(hashSet2, hashSet)) {
                Iterator it = list.iterator();
                int i2 = 0;
                while (true) {
                    if (!it.hasNext()) {
                        i2 = -1;
                        break;
                    } else if (((in.swiggy.android.mvvm.base.a) it.next()) == gVar3) {
                        break;
                    } else {
                        i2++;
                    }
                }
                if (i2 == -1 || i2 >= list.size()) {
                    gVar3.c();
                } else {
                    View viewC2 = linearLayoutManager.C(i2);
                    if (gVar3 instanceof g) {
                        if (((in.swiggy.android.clusterwidget.k) ((g) gVar3)).f31201j == BusinessLine.Events) {
                            if (viewC2 != null) {
                                if (in.swiggy.android.nux.loginlimit.h.F(viewC2) <= 60.0d) {
                                    gVar3.c();
                                }
                            }
                        }
                    } else if (gVar3 instanceof u) {
                        u uVar = (u) gVar3;
                        if (uVar.r == BusinessLine.Events && uVar.E2) {
                            if (viewC2 != null) {
                                if (in.swiggy.android.nux.loginlimit.h.F(viewC2) <= 60.0d) {
                                    gVar3.c();
                                }
                            }
                        }
                    }
                    gVar3.c();
                }
            }
            hashSet2.clear();
            hashSet2.addAll(hashSet);
            hashSet.clear();
        }
    }

    public final void p(LinearLayout linearLayout) {
        this.f59410f = new WeakReference(linearLayout);
    }

    public final void q(RecyclerView recyclerView, boolean z) {
        int iB1;
        int iD1;
        d1 layoutManager = recyclerView.getLayoutManager();
        LinearLayoutManager linearLayoutManager = layoutManager instanceof LinearLayoutManager ? (LinearLayoutManager) layoutManager : null;
        if (linearLayoutManager == null || (iB1 = linearLayoutManager.b1()) > (iD1 = linearLayoutManager.d1())) {
            return;
        }
        while (true) {
            if (iB1 != -1) {
                List list = this.f59406a;
                if (iB1 < list.size()) {
                    in.swiggy.android.mvvm.base.a aVar = (in.swiggy.android.mvvm.base.a) CollectionsKt.W(iB1, list);
                    View viewC = linearLayoutManager.C(iB1);
                    if (aVar != null && (aVar instanceof k)) {
                        if (z) {
                            ((k) aVar).W(viewC);
                        } else {
                            ((k) aVar).I1(viewC);
                        }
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

    public final void r(RecyclerView recyclerView, boolean z) {
        recyclerView.getClass();
        Integer num = this.f59408d;
        if (num != null) {
            int iIntValue = num.intValue();
            List list = this.f59406a;
            List<in.swiggy.android.mvvm.base.a> list2 = list;
            if ((list2 instanceof Collection) && list2.isEmpty()) {
                return;
            }
            for (in.swiggy.android.mvvm.base.a aVar : list2) {
                if ((aVar instanceof u) || (aVar instanceof in.swiggy.android.mxn.feature.menuv2.viewmodels.a) || (aVar instanceof o) || (aVar instanceof in.swiggy.android.mxn.feature.habitforming.b) || (aVar instanceof in.swiggy.android.instamart_widgets.inlinebanner.d) || (aVar instanceof in.swiggy.android.instamart_widgets.featuredproducts.l) || (aVar instanceof g) || (aVar instanceof in.swiggy.android.widget.stackedDiscovery.viewmodels.l) || (aVar instanceof in.swiggy.android.widget.rxcards.kit.contracts.d)) {
                    if (z) {
                        d1 layoutManager = recyclerView.getLayoutManager();
                        layoutManager.getClass();
                        LinearLayoutManager linearLayoutManager = (LinearLayoutManager) layoutManager;
                        int iB1 = linearLayoutManager.b1();
                        int iD1 = linearLayoutManager.d1();
                        HashSet hashSet = this.f59416l;
                        if (iB1 <= iD1) {
                            while (true) {
                                if (iB1 >= 0 && iB1 < list.size()) {
                                    View viewC = linearLayoutManager.C(iB1);
                                    if (viewC != null) {
                                        in.swiggy.android.mvvm.base.a aVar2 = (in.swiggy.android.mvvm.base.a) list.get(iB1);
                                        if ((aVar2 instanceof u) || (aVar2 instanceof in.swiggy.android.mxn.feature.menuv2.viewmodels.a) || (aVar2 instanceof in.swiggy.android.mxn.feature.habitforming.b) || (aVar2 instanceof in.swiggy.android.instamart_widgets.inlinebanner.d) || (aVar2 instanceof in.swiggy.android.instamart_widgets.featuredproducts.l) || (aVar2 instanceof o) || (aVar2 instanceof g) || (aVar2 instanceof in.swiggy.android.widget.stackedDiscovery.viewmodels.l) || (aVar2 instanceof in.swiggy.android.widget.rxcards.kit.contracts.d)) {
                                            int[] iArr = new int[2];
                                            viewC.getLocationOnScreen(iArr);
                                            if (iIntValue >= viewC.getMeasuredHeight() + iArr[1] && (aVar2 instanceof in.swiggy.android.listingkit.interfaces.g)) {
                                                ((in.swiggy.android.listingkit.interfaces.g) aVar2).a();
                                                hashSet.add(aVar2);
                                            }
                                        }
                                    }
                                }
                                if (iB1 == iD1) {
                                    break;
                                } else {
                                    iB1++;
                                }
                            }
                        }
                        HashSet hashSet2 = this.f59415k;
                        Iterator it = CollectionsKt.t0(hashSet2, hashSet).iterator();
                        while (it.hasNext()) {
                            ((in.swiggy.android.listingkit.interfaces.g) it.next()).c();
                        }
                        hashSet2.clear();
                        hashSet2.addAll(hashSet);
                        hashSet.clear();
                        return;
                    }
                    return;
                }
            }
        }
    }
}
