package in.swiggy.android.dorestaurantdetail.viewmodels;

import android.net.Uri;
import androidx.databinding.ObservableArrayList;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import androidx.lifecycle.ViewModelKt;
import in.juspay.hyper.constants.LogSubCategory;
import in.swiggy.android.apputils.d0;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.commons.utils.w;
import in.swiggy.android.deeplinks.processor.DineoutDigitalMenuDeeplinkProcessor;
import in.swiggy.android.discovery.services.d;
import in.swiggy.android.dls.compose.addbutton.u;
import in.swiggy.android.dodineoutwidgets.viewmodels.e;
import in.swiggy.android.listingkit.f;
import in.swiggy.android.listingkit.interfaces.k;
import in.swiggy.android.mndutils.interfaces.p;
import in.swiggy.android.tejas.commons.feature.dineout.widgets.model.PopUpClickEvent;
import io.reactivex.j;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Pair;
import kotlin.collections.p0;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.a0;
import kotlinx.coroutines.n;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.u1;

/* JADX INFO: loaded from: classes6.dex */
public final class c extends e {
    public static final /* synthetic */ int k2 = 0;
    public final in.swiggy.android.doeventdetail.usecases.a A;
    public boolean A0;
    public final ObservableField A1;
    public final Map B;
    public final dagger.b C;
    public String C0;
    public int C1;
    public in.swiggy.android.dovoucher.usecase.b D;
    public in.swiggy.android.dobookinglist.usecases.a E;
    public long F;
    public boolean G;
    public dagger.a H;
    public d I;
    public in.swiggy.android.repositories.interfaces.a J;
    public in.swiggy.android.analytics.interfaces.a K;
    public in.swiggy.android.analytics.impl.a L;
    public d0 M;
    public dagger.a N;
    public in.swiggy.android.commons.utils.gson.c O;
    public in.swiggy.android.apputils.usecase.a P;
    public in.swiggy.android.mxn.feature.dineout.viewModels.services.c Q;
    public k R;
    public p S;
    public io.reactivex.internal.disposables.a T;
    public final ObservableBoolean T1;
    public in.swiggy.android.dodineoutwidgets.viewmodels.footer.b U;
    public final ObservableBoolean U1;
    public final ObservableBoolean V;
    public final ObservableField V1;
    public final io.reactivex.disposables.a W;
    public final ObservableField W1;
    public final LinkedHashMap X;
    public final ObservableBoolean X1;
    public u1 Y;
    public final ObservableBoolean Y1;
    public final String Z;
    public final ObservableArrayList Z1;
    public final ObservableField a2;
    public final ObservableField b2;
    public String c0;
    public String c1;
    public String c2;
    public u1 d2;
    public String e1;
    public final HashMap e2;
    public final f f2;
    public final ObservableField g1;
    public final ObservableBoolean g2;
    public final in.swiggy.android.dls.c h2;
    public final Lazy i2;
    public final in.swiggy.android.mxn.grid.helpers.f j2;
    public String p0;
    public int p1;
    public final ObservableField x1;
    public final ObservableField y1;
    public final String z;

    public c(String str, in.swiggy.android.doeventdetail.usecases.a aVar, Map map, dagger.b bVar) {
        str.getClass();
        map.getClass();
        bVar.getClass();
        this.z = str;
        this.A = aVar;
        this.B = map;
        this.C = bVar;
        this.V = new ObservableBoolean(true);
        this.W = new io.reactivex.disposables.a();
        this.X = new LinkedHashMap();
        this.Z = "";
        this.c0 = "";
        this.p0 = "";
        this.c1 = "";
        this.e1 = "";
        this.g1 = new ObservableField("");
        this.p1 = -1;
        this.x1 = new ObservableField(Boolean.FALSE);
        this.y1 = new ObservableField();
        this.A1 = new ObservableField();
        this.C1 = -1;
        this.T1 = new ObservableBoolean(false);
        this.U1 = new ObservableBoolean(false);
        this.V1 = new ObservableField("");
        this.W1 = new ObservableField("");
        ObservableBoolean observableBoolean = new ObservableBoolean(false);
        this.X1 = observableBoolean;
        this.Y1 = new ObservableBoolean(true);
        ObservableArrayList observableArrayList = new ObservableArrayList();
        this.Z1 = observableArrayList;
        this.a2 = new ObservableField("");
        this.b2 = new ObservableField("");
        this.c2 = "";
        this.e2 = (HashMap) in.swiggy.android.dorestaurantdetail.providers.a.f47233a.getF87262a();
        this.f2 = new f((List) observableArrayList, (in.swiggy.android.repositories.interfaces.b) null, (IFeatureFlags) null, (Integer) null, (Integer) null, (BusinessLine) null, (in.swiggy.android.commonsui.lifecycle.a) null, false, 510);
        this.g2 = new ObservableBoolean(false);
        this.h2 = new in.swiggy.android.dls.c(observableBoolean.b, new DineoutRestaurantDetailViewModel$favoriteInfo$1(0, this, c.class, "onFavoriteIconClick", "onFavoriteIconClick()V", 0), new a(this, 0), new a(this, 1));
        this.i2 = LazyKt.lazy(new a(this, 2));
        this.j2 = new in.swiggy.android.mxn.grid.helpers.f(observableArrayList, str, null, null, 28);
    }

    public static final LinkedHashMap c4(c cVar) {
        return p0.i(new Pair("screen_name", cVar.z), new Pair(DineoutDigitalMenuDeeplinkProcessor.EXTRA_RESTAURANT_ID, cVar.c0), new Pair("subPage", cVar.p0));
    }

    @Override // in.swiggy.android.dodineoutwidgets.viewmodels.e, in.swiggy.android.mvvm.aarch.a
    public final void O3() {
        super.O3();
        this.V.f(false);
    }

    @Override // in.swiggy.android.dodineoutwidgets.viewmodels.e, in.swiggy.android.mvvm.aarch.a
    public final void P3() {
        super.P3();
        String str = this.z;
        in.swiggy.android.analytics.gtm.b.d(str);
        e4().h(str);
        this.V.f(true);
    }

    @Override // in.swiggy.android.dodineoutwidgets.viewmodels.e
    public final String U3() {
        return "do_detail_page_load_error";
    }

    public final void d4() {
        if (((in.swiggy.android.repositories.saveablecontexts.f) g4()).T()) {
            return;
        }
        k kVar = this.R;
        if (kVar != null) {
            kVar.c(p0.e(new Pair("screen_name", this.z), new Pair("enforce_login", Boolean.TRUE)), "login", null);
        } else {
            Intrinsics.l("clickActionDelegate");
            throw null;
        }
    }

    public final in.swiggy.android.analytics.interfaces.a e4() {
        in.swiggy.android.analytics.interfaces.a aVar = this.K;
        if (aVar != null) {
            return aVar;
        }
        Intrinsics.l("mSwiggyEventHandler");
        throw null;
    }

    public final void f4(String str) {
        u1 u1Var;
        this.o.f(false);
        this.T1.f(true);
        in.swiggy.android.dodineoutwidgets.viewmodels.footer.b bVar = this.U;
        if (bVar == null) {
            Intrinsics.l("dineoutRdpFooterViewModel");
            throw null;
        }
        bVar.o.f(false);
        bVar.n.f(0);
        u1 u1Var2 = this.d2;
        if (u1Var2 != null) {
            in.swiggy.android.commons.utils.p.c(u1Var2);
        }
        if (this.G && ((in.swiggy.android.repositories.saveablecontexts.f) g4()).T() && ((u1Var = this.Y) == null || !u1Var.a())) {
            coil.f fVar = new coil.f(a0.f87708a, 11);
            int i2 = (int) (this.F / 1000);
            kotlinx.coroutines.d0 viewModelScope = ViewModelKt.getViewModelScope(this);
            kotlinx.coroutines.scheduling.e eVar = o0.f88175a;
            this.Y = n.w(viewModelScope, kotlinx.coroutines.scheduling.d.f88225a, null, new DineoutRestaurantDetailViewModel$pollUpcomingBookings$1(i2, fVar, this, null), 2);
        }
        u1 u1Var3 = this.Y;
        if (u1Var3 == null || !u1Var3.a()) {
            this.d2 = n.w(ViewModelKt.getViewModelScope(this), com.google.android.gms.internal.mlkit_genai_prompt.a.i(in.swiggy.android.commons.utils.f.c()), null, new DineoutRestaurantDetailViewModel$getRestaurantDetail$$inlined$ioScope$1(null, this, str), 2);
        }
    }

    public final in.swiggy.android.repositories.interfaces.a g4() {
        in.swiggy.android.repositories.interfaces.a aVar = this.J;
        if (aVar != null) {
            return aVar;
        }
        Intrinsics.l(LogSubCategory.Action.USER);
        throw null;
    }

    public final void h4(String str) {
        String queryParameter;
        try {
            queryParameter = Uri.parse(str).getQueryParameter("scrollTo");
        } catch (Exception e2) {
            w.l("c", e2);
            queryParameter = null;
        }
        Integer num = (Integer) this.t.get(queryParameter);
        int iIntValue = num != null ? num.intValue() : -1;
        if (iIntValue != -1) {
            in.swiggy.android.doeventdetail.usecases.a aVar = this.A;
            aVar.f47059e.f(iIntValue);
            aVar.f47059e.b();
        }
    }

    @Override // in.swiggy.android.dodineoutwidgets.viewmodels.e, in.swiggy.android.mvvm.aarch.a, in.swiggy.android.mvvm.base.a
    public final void init() {
        super.init();
        a4(this.z);
        f4("");
        this.y = new b(this, 2);
        this.w = new in.swiggy.address.formV2.ui.buildingPhoto.e(this, 6);
        int i2 = 3;
        this.x = new a(this, i2);
        io.reactivex.disposables.b bVarL = ((in.swiggy.android.repositories.saveablecontexts.f) g4()).O.p(io.reactivex.schedulers.f.f86927c).i(io.reactivex.android.schedulers.b.a()).l(new in.swiggy.android.dash.timeline.list.viewModel.component.n(new b(this, i2), 29), new in.swiggy.android.dash.timeline.list.viewModel.component.n(new u(29), 27));
        io.reactivex.disposables.a aVar = this.W;
        aVar.b(bVarL);
        j jVarOfType = in.swiggy.android.commons.rxjava.d.f31917a.ofType(PopUpClickEvent.class);
        jVarOfType.getClass();
        aVar.b(jVarOfType.subscribe(new in.swiggy.android.dash.timeline.list.viewModel.component.n(new b(this, 0), 28)));
    }

    @Override // androidx.lifecycle.ViewModel
    public final void onCleared() {
        super.onCleared();
        this.V.f(false);
        this.W.dispose();
        io.reactivex.internal.disposables.a aVar = this.T;
        if (aVar == null) {
            Intrinsics.l("disposableContainer");
            throw null;
        }
        io.reactivex.disposables.a aVar2 = aVar instanceof io.reactivex.disposables.a ? (io.reactivex.disposables.a) aVar : null;
        if (aVar2 != null) {
            aVar2.dispose();
        }
    }

    @Override // in.swiggy.android.mvvm.aarch.a
    public final void onDestroy() {
        Iterator<T> it = this.Z1.iterator();
        while (it.hasNext()) {
            ((in.swiggy.android.mvvm.base.a) it.next()).onRelease();
        }
    }
}
