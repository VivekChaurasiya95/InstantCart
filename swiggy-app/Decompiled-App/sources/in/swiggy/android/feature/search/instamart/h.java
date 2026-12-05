package in.swiggy.android.feature.search.instamart;

import android.content.SharedPreferences;
import android.graphics.drawable.Drawable;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.commons.utils.w;
import in.swiggy.android.dish.dishviewmodels.s;
import in.swiggy.android.imCart.c0;
import in.swiggy.android.imCart.data.l;
import in.swiggy.android.imCart.e0;
import in.swiggy.android.imCart.listeners.j;
import in.swiggy.android.imCart.operations.i;
import in.swiggy.android.mvvm.services.k;
import in.swiggy.android.repositories.cart.services.IInstamartCartOperationsService;
import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class h implements in.swiggy.android.repositories.cart.interfaces.e, in.swiggy.android.imCart.listeners.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Function1 f50409a;
    public final j b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f50410c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f50411d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public k f50412e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public IInstamartCartOperationsService f50413f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public in.swiggy.android.analytics.interfaces.a f50414g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public in.swiggy.android.listingkit.interfaces.k f50415h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public in.swiggy.android.commons.utils.contextservice.c f50416i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public SharedPreferences f50417j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f50418k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public in.swiggy.android.repositories.cart.interfaces.cart.c f50419l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final ObservableField f50420m = new ObservableField();
    public final ObservableField n = new ObservableField();
    public final ObservableBoolean o = new ObservableBoolean();
    public final ObservableField p = new ObservableField();
    public final ObservableBoolean q = new ObservableBoolean();
    public Drawable r;

    public h(Function1 function1, j jVar, boolean z, boolean z2) {
        this.f50409a = function1;
        this.b = jVar;
        this.f50410c = z;
        this.f50411d = z2;
    }

    public final IInstamartCartOperationsService a() {
        IInstamartCartOperationsService iInstamartCartOperationsService = this.f50413f;
        if (iInstamartCartOperationsService != null) {
            return iInstamartCartOperationsService;
        }
        Intrinsics.l("instamartCartOperationsService");
        throw null;
    }

    public final k b() {
        k kVar = this.f50412e;
        if (kVar != null) {
            return kVar;
        }
        Intrinsics.l("resourceService");
        throw null;
    }

    public final ObservableBoolean c() {
        return this.o;
    }

    public final void d(boolean z) {
        ObservableBoolean observableBoolean = this.q;
        ObservableBoolean observableBoolean2 = this.o;
        try {
            boolean z2 = false;
            if (!this.f50411d) {
                if (this.f50410c) {
                    e0 cart = this.b.f52388a.getCart();
                    c0 c0Var = cart instanceof c0 ? (c0) cart : null;
                    List list = c0Var != null ? c0Var.f52017a.b : null;
                    if (list != null && !list.isEmpty() && this.f50418k) {
                        z2 = true;
                    }
                } else {
                    in.swiggy.android.repositories.cart.interfaces.cart.c instamartCart = a().getInstamartCart();
                    if (instamartCart != null) {
                        if (!(((in.swiggy.android.repositories.cart.impl.b) instamartCart).f62766c == 0) && this.f50418k) {
                            z2 = true;
                        }
                    }
                }
            }
            observableBoolean2.f(z2);
            observableBoolean.f(z);
            observableBoolean2.b();
            observableBoolean.b();
            Function1 function1 = this.f50409a;
            if (function1 != null) {
                function1.invoke(Boolean.valueOf(z2));
            }
        } catch (Exception e2) {
            w.l("InstamartViewCartViewModel", e2);
        }
    }

    public final void e() {
        a().setInstamartCartChangedListener(this);
        boolean z = this.f50410c;
        if (z) {
            g();
        } else {
            f();
        }
        Drawable drawableF = b().f(com.bumptech.glide.d.Q());
        drawableF.getClass();
        this.r = drawableF;
        if (z) {
            SharedPreferences sharedPreferences = this.f50417j;
            if (sharedPreferences == null) {
                Intrinsics.l("sharedPreferences");
                throw null;
            }
            String string = sharedPreferences.getString("instamart_store_image", "InstamartAssets/IM_Global_Search_Cart_Icon.png");
            int iN = b().n(in.swiggy.android.commonsui.ui.g.dimen_48dp);
            in.swiggy.android.commons.utils.contextservice.c cVar = this.f50416i;
            if (cVar == null) {
                Intrinsics.l("contextService");
                throw null;
            }
            this.p.f(in.swiggy.android.commons.utils.contextservice.c.l(cVar, iN, iN, string, BusinessLine.Instamart, 48));
        }
    }

    public final void f() {
        String string;
        try {
            d(false);
            if (this.f50413f != null) {
                in.swiggy.android.repositories.cart.interfaces.cart.c instamartCart = a().getInstamartCart();
                instamartCart.getClass();
                this.f50419l = instamartCart;
                if (((in.swiggy.android.repositories.cart.impl.b) instamartCart).f62767d.length() == 0) {
                    SharedPreferences sharedPreferences = this.f50417j;
                    if (sharedPreferences == null) {
                        Intrinsics.l("sharedPreferences");
                        throw null;
                    }
                    string = sharedPreferences.getString("instamart_store_image", "InstamartAssets/IM_Global_Search_Cart_Icon.png");
                } else {
                    in.swiggy.android.repositories.cart.interfaces.cart.c cVar = this.f50419l;
                    if (cVar == null) {
                        Intrinsics.l("cart");
                        throw null;
                    }
                    string = ((in.swiggy.android.repositories.cart.impl.b) cVar).f62767d;
                }
                String str = string;
                ObservableField observableField = this.p;
                in.swiggy.android.commons.utils.contextservice.c cVar2 = this.f50416i;
                if (cVar2 == null) {
                    Intrinsics.l("contextService");
                    throw null;
                }
                observableField.f(in.swiggy.android.commons.utils.contextservice.c.l(cVar2, b().n(in.swiggy.android.commonsui.ui.g.dimen_48dp), b().n(in.swiggy.android.commonsui.ui.g.dimen_48dp), str, BusinessLine.Instamart, 48));
                ObservableField observableField2 = this.f50420m;
                k kVarB = b();
                int i2 = in.swiggy.android.commonapp.k.num_items;
                in.swiggy.android.repositories.cart.interfaces.cart.c cVar3 = this.f50419l;
                if (cVar3 == null) {
                    Intrinsics.l("cart");
                    throw null;
                }
                observableField2.f(kVarB.j(i2, ((in.swiggy.android.repositories.cart.impl.b) cVar3).f62766c));
                ObservableField observableField3 = this.n;
                in.swiggy.android.repositories.cart.interfaces.cart.c cVar4 = this.f50419l;
                if (cVar4 != null) {
                    observableField3.f(s.q(((in.swiggy.android.repositories.cart.impl.b) cVar4).b));
                } else {
                    Intrinsics.l("cart");
                    throw null;
                }
            }
        } catch (Exception e2) {
            w.l("InstamartViewCartViewModel", e2);
        }
    }

    public final void g() {
        e0 cart = this.b.f52388a.getCart();
        if (cart instanceof c0) {
            int i2 = 0;
            double discounted = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE;
            for (l lVar : ((c0) cart).f52017a.b) {
                i2 += lVar.b;
                discounted += lVar.f52274c.getPrice().getDiscounted() * ((double) lVar.b);
            }
            this.f50420m.f(b().j(in.swiggy.android.commonapp.k.num_items, i2));
            this.n.f(s.q(discounted));
        }
    }

    @Override // in.swiggy.android.imCart.listeners.b
    public final void n1(i iVar) {
        iVar.getClass();
        if (this.f50410c) {
            g();
            d(false);
        }
    }
}
