package in.swiggy.android.feature.print.viewmodels;

import android.content.SharedPreferences;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import androidx.lifecycle.ViewModelKt;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.imCart.e0;
import java.util.Collection;
import java.util.Iterator;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.collections.EmptyList;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.u1;

/* JADX INFO: loaded from: classes6.dex */
public final class p extends in.swiggy.android.mvvm.aarch.a implements in.swiggy.android.feature.print.interfaces.a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final in.swiggy.android.feature.print.c f49819d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public in.swiggy.android.feature.print.d f49820e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public in.swiggy.android.commons.utils.a f49821f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public SharedPreferences f49822g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public in.swiggy.android.listingkit.interfaces.k f49823h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public in.swiggy.android.imCart.y f49824i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public IFeatureFlags f49825j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public in.swiggy.android.mvvm.services.k f49826k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public in.swiggy.android.feature.print.b f49827l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final ObservableField f49828m;
    public final ObservableField n;
    public final ObservableBoolean o;
    public final ObservableBoolean p;
    public in.swiggy.android.feature.print.model.k q;
    public u1 r;
    public final Lazy s;
    public final Lazy t;

    public p(in.swiggy.android.feature.print.c cVar) {
        cVar.getClass();
        this.f49819d = cVar;
        this.f49828m = new ObservableField("");
        this.n = new ObservableField("");
        final int i2 = 1;
        this.o = new ObservableBoolean(true);
        this.p = new ObservableBoolean(true);
        final int i3 = 0;
        this.s = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.feature.print.viewmodels.n
            public final /* synthetic */ p b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                Iterable iterable;
                String string;
                switch (i3) {
                    case 0:
                        p pVar = this.b;
                        in.swiggy.android.imCart.y yVar = pVar.f49824i;
                        if (yVar == null) {
                            Intrinsics.l("imCart");
                            throw null;
                        }
                        e0 cart = yVar.getCart();
                        in.swiggy.android.imCart.c0 c0Var = cart instanceof in.swiggy.android.imCart.c0 ? (in.swiggy.android.imCart.c0) cart : null;
                        if (c0Var == null || (iterable = c0Var.f52017a.b) == null) {
                            iterable = EmptyList.f87280a;
                        }
                        Iterable iterable2 = iterable;
                        if ((iterable2 instanceof Collection) && ((Collection) iterable2).isEmpty()) {
                            string = pVar.R3().getString(in.swiggy.android.print.v.add_to_cart);
                        } else {
                            Iterator it = iterable2.iterator();
                            while (true) {
                                if (!it.hasNext()) {
                                    string = pVar.R3().getString(in.swiggy.android.print.v.add_to_cart);
                                } else if (((in.swiggy.android.imCart.data.l) it.next()).f52274c.isPrintItem()) {
                                    string = pVar.R3().getString(in.swiggy.android.print.v.update_cart);
                                }
                            }
                        }
                        PrintCartCroutonViewModel$addToCartBtnState$2$1 printCartCroutonViewModel$addToCartBtnState$2$1 = new PrintCartCroutonViewModel$addToCartBtnState$2$1(0, pVar, p.class, "onClickAddToCart", "onClickAddToCart()V", 0);
                        in.swiggy.android.dls.compose.superbutton.o oVar = new in.swiggy.android.dls.compose.superbutton.o(null);
                        in.swiggy.android.dls.cardcontainer.f fVar = in.swiggy.android.dls.cardcontainer.f.n;
                        BusinessLine businessLine = BusinessLine.Instamart;
                        in.swiggy.android.commons.utils.a aVar = pVar.f49821f;
                        if (aVar != null) {
                            return kotlinx.coroutines.flow.i.a(new in.swiggy.android.dlsutils.state.a(string, string, printCartCroutonViewModel$addToCartBtnState$2$1, oVar, in.swiggy.android.dls.compose.superbutton.k.b, in.swiggy.android.dls.compose.superbutton.a.f44472c, null, null, fVar, businessLine, null, ((in.swiggy.android.dependencyconfig.d) aVar).a(), null, 108416));
                        }
                        Intrinsics.l("appBuildDetails");
                        throw null;
                    default:
                        p pVar2 = this.b;
                        in.swiggy.android.imCart.y yVar2 = pVar2.f49824i;
                        if (yVar2 == null) {
                            Intrinsics.l("imCart");
                            throw null;
                        }
                        in.swiggy.android.listingkit.interfaces.k kVar = pVar2.f49823h;
                        if (kVar == null) {
                            Intrinsics.l("clickActionDelegate");
                            throw null;
                        }
                        SharedPreferences sharedPreferences = pVar2.f49822g;
                        if (sharedPreferences != null) {
                            return new in.swiggy.android.imCart.listeners.j(yVar2, kVar, sharedPreferences);
                        }
                        Intrinsics.l("lynxSharedPreferences");
                        throw null;
                }
            }
        });
        this.t = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.feature.print.viewmodels.n
            public final /* synthetic */ p b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                Iterable iterable;
                String string;
                switch (i2) {
                    case 0:
                        p pVar = this.b;
                        in.swiggy.android.imCart.y yVar = pVar.f49824i;
                        if (yVar == null) {
                            Intrinsics.l("imCart");
                            throw null;
                        }
                        e0 cart = yVar.getCart();
                        in.swiggy.android.imCart.c0 c0Var = cart instanceof in.swiggy.android.imCart.c0 ? (in.swiggy.android.imCart.c0) cart : null;
                        if (c0Var == null || (iterable = c0Var.f52017a.b) == null) {
                            iterable = EmptyList.f87280a;
                        }
                        Iterable iterable2 = iterable;
                        if ((iterable2 instanceof Collection) && ((Collection) iterable2).isEmpty()) {
                            string = pVar.R3().getString(in.swiggy.android.print.v.add_to_cart);
                        } else {
                            Iterator it = iterable2.iterator();
                            while (true) {
                                if (!it.hasNext()) {
                                    string = pVar.R3().getString(in.swiggy.android.print.v.add_to_cart);
                                } else if (((in.swiggy.android.imCart.data.l) it.next()).f52274c.isPrintItem()) {
                                    string = pVar.R3().getString(in.swiggy.android.print.v.update_cart);
                                }
                            }
                        }
                        PrintCartCroutonViewModel$addToCartBtnState$2$1 printCartCroutonViewModel$addToCartBtnState$2$1 = new PrintCartCroutonViewModel$addToCartBtnState$2$1(0, pVar, p.class, "onClickAddToCart", "onClickAddToCart()V", 0);
                        in.swiggy.android.dls.compose.superbutton.o oVar = new in.swiggy.android.dls.compose.superbutton.o(null);
                        in.swiggy.android.dls.cardcontainer.f fVar = in.swiggy.android.dls.cardcontainer.f.n;
                        BusinessLine businessLine = BusinessLine.Instamart;
                        in.swiggy.android.commons.utils.a aVar = pVar.f49821f;
                        if (aVar != null) {
                            return kotlinx.coroutines.flow.i.a(new in.swiggy.android.dlsutils.state.a(string, string, printCartCroutonViewModel$addToCartBtnState$2$1, oVar, in.swiggy.android.dls.compose.superbutton.k.b, in.swiggy.android.dls.compose.superbutton.a.f44472c, null, null, fVar, businessLine, null, ((in.swiggy.android.dependencyconfig.d) aVar).a(), null, 108416));
                        }
                        Intrinsics.l("appBuildDetails");
                        throw null;
                    default:
                        p pVar2 = this.b;
                        in.swiggy.android.imCart.y yVar2 = pVar2.f49824i;
                        if (yVar2 == null) {
                            Intrinsics.l("imCart");
                            throw null;
                        }
                        in.swiggy.android.listingkit.interfaces.k kVar = pVar2.f49823h;
                        if (kVar == null) {
                            Intrinsics.l("clickActionDelegate");
                            throw null;
                        }
                        SharedPreferences sharedPreferences = pVar2.f49822g;
                        if (sharedPreferences != null) {
                            return new in.swiggy.android.imCart.listeners.j(yVar2, kVar, sharedPreferences);
                        }
                        Intrinsics.l("lynxSharedPreferences");
                        throw null;
                }
            }
        });
    }

    public final in.swiggy.android.mvvm.services.k R3() {
        in.swiggy.android.mvvm.services.k kVar = this.f49826k;
        if (kVar != null) {
            return kVar;
        }
        Intrinsics.l("resourcesService");
        throw null;
    }

    @Override // in.swiggy.android.feature.print.interfaces.a
    public final void i1(in.swiggy.android.feature.print.model.k kVar) {
        kVar.getClass();
        kotlinx.coroutines.d0 viewModelScope = ViewModelKt.getViewModelScope(this);
        kotlinx.coroutines.scheduling.e eVar = o0.f88175a;
        this.r = kotlinx.coroutines.n.w(viewModelScope, kotlinx.coroutines.scheduling.d.f88225a, null, new PrintCartCroutonViewModel$showCartCrouton$1(this, null), 2);
        this.p.f(true);
        this.q = kVar;
    }

    @Override // in.swiggy.android.feature.print.interfaces.a
    public final void onError() {
        in.swiggy.android.feature.print.model.k kVar = this.q;
        ObservableBoolean observableBoolean = this.p;
        if (kVar == null) {
            observableBoolean.f(false);
            return;
        }
        kotlinx.coroutines.d0 viewModelScope = ViewModelKt.getViewModelScope(this);
        kotlinx.coroutines.scheduling.e eVar = o0.f88175a;
        this.r = kotlinx.coroutines.n.w(viewModelScope, kotlinx.coroutines.scheduling.d.f88225a, null, new PrintCartCroutonViewModel$showCartCrouton$1(this, null), 2);
        observableBoolean.f(true);
    }

    @Override // in.swiggy.android.feature.print.interfaces.a
    public final void x1(String str, in.swiggy.android.feature.print.model.i iVar) {
        str.getClass();
        iVar.getClass();
        this.p.f(true);
        u1 u1Var = this.r;
        if (u1Var != null) {
            u1Var.e(null);
        }
        this.o.f(true);
    }
}
