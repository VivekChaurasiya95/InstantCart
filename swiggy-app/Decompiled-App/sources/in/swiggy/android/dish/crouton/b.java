package in.swiggy.android.dish.crouton;

import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import androidx.databinding.ObservableInt;
import androidx.lifecycle.MutableLiveData;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.commons.utils.l;
import in.swiggy.android.dish.customisation.viewmodels.f;
import in.swiggy.android.dish.j;
import in.swiggy.android.dishkit.g;
import in.swiggy.android.dls.button.ButtonType;
import in.swiggy.android.mvvm.services.k;
import in.swiggy.android.tejas.commons.feature.listing.dish.model.ListingMenuItem;
import in.swiggy.android.tejas.commons.feature.menu.virtualcombos.model.MenuComboItem;
import in.swiggy.android.tejas.commons.oldapi.models.menu.MenuItem;
import in.swiggy.android.tejas.oldapi.models.cart.m0;
import in.swiggy.dls.componentkit.e;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class b extends in.swiggy.android.mvvm.aarch.a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final MenuComboItem f43379d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f43380e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final in.swiggy.android.widget.horizontal.menu.item.compose.factory.a f43381f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final m0 f43382g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final f f43383h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public k f43384i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public in.swiggy.android.commons.utils.a f43385j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public in.swiggy.android.differentialapps.b f43386k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public IFeatureFlags f43387l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final ObservableInt f43388m;
    public final ObservableField n;
    public final ObservableBoolean o;
    public final ObservableField p;
    public final Lazy q;
    public final Lazy r;
    public final Lazy s;
    public final Lazy t;
    public final ObservableField u;
    public final Lazy v;
    public final Lazy w;
    public final Lazy x;

    public b(MenuComboItem menuComboItem, boolean z, in.swiggy.android.widget.horizontal.menu.item.compose.factory.a aVar, m0 m0Var, f fVar) {
        menuComboItem.getClass();
        this.f43379d = menuComboItem;
        this.f43380e = z;
        this.f43381f = aVar;
        this.f43382g = m0Var;
        this.f43383h = fVar;
        this.f43388m = new ObservableInt(1);
        this.n = new ObservableField("");
        this.o = new ObservableBoolean(false);
        this.p = new ObservableField(0);
        this.q = LazyKt.lazy(new a(this, 2));
        this.r = LazyKt.lazy(new a(this, 3));
        this.s = LazyKt.lazy(new a(this, 4));
        this.t = LazyKt.lazy(new a(this, 5));
        this.u = new ObservableField(ButtonType.Positive);
        this.v = LazyKt.lazy(new a(this, 6));
        this.w = LazyKt.lazy(new a(this, 0));
        this.x = LazyKt.lazy(new a(this, 1));
    }

    public final boolean R3() {
        MenuItem menuItem;
        ListingMenuItem listingMenuItem = (ListingMenuItem) CollectionsKt.firstOrNull(this.f43379d.getItems());
        return (listingMenuItem == null || (menuItem = listingMenuItem.getMenuItem()) == null || !menuItem.mIsMealItem) ? false : true;
    }

    public final void S3() {
        in.swiggy.android.widget.horizontal.menu.item.compose.factory.a aVar = this.f43381f;
        if (aVar != null) {
            int i2 = this.f43388m.b;
            MenuComboItem menuComboItem = this.f43379d;
            menuComboItem.getClass();
            m0 m0Var = this.f43382g;
            m0Var.getClass();
            f fVar = this.f43383h;
            fVar.getClass();
            ((MutableLiveData) aVar.b).setValue(new l(new g(menuComboItem, i2, m0Var, this.f43380e, fVar)));
        }
    }

    public final void T3(String str) {
        str.getClass();
        k kVar = this.f43384i;
        if (kVar == null) {
            Intrinsics.l("resourcesService");
            throw null;
        }
        this.n.f(kVar.d(j.add_combo_text, str));
        if (R3()) {
            in.swiggy.android.dish.customisation.utils.a aVar = (in.swiggy.android.dish.customisation.utils.a) this.w.getF87262a();
            aVar.getClass();
            aVar.b(aVar.f43395a.d(j.add_combo_text, str));
        }
    }

    @Override // in.swiggy.android.mvvm.aarch.a, in.swiggy.android.mvvm.base.a
    public final void init() {
        T3(this.f43379d.getComboPrice());
        Lazy lazy = this.t;
        this.u.f((((Boolean) lazy.getF87262a()).booleanValue() || R3()) ? ButtonType.Primary : ButtonType.Positive);
        k kVar = this.f43384i;
        if (kVar != null) {
            com.google.android.gms.internal.mlkit_genai_prompt.a.n(kVar, ((Boolean) lazy.getF87262a()).booleanValue() ? e.dls_ck_dimen_16dp : e.dls_ck_dimen_6dp, this.p);
        } else {
            Intrinsics.l("resourcesService");
            throw null;
        }
    }
}
