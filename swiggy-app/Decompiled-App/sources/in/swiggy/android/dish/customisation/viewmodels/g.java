package in.swiggy.android.dish.customisation.viewmodels;

import android.os.Bundle;
import androidx.databinding.ObservableArrayList;
import androidx.databinding.ObservableField;
import androidx.databinding.ObservableInt;
import androidx.lifecycle.MutableLiveData;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.newrelic.agent.android.instrumentation.GsonInstrumentation;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.tejas.commons.feature.menu.virtualcombos.model.MenuComboItem;
import in.swiggy.android.tejas.commons.oldapi.models.menu.ComboItemInCart;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.MediaItem;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.Restaurant;
import in.swiggy.android.tejas.oldapi.models.cart.m0;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference1Impl;

/* JADX INFO: loaded from: classes6.dex */
public final class g extends in.swiggy.android.mvvm.aarch.a {
    public static final /* synthetic */ kotlin.reflect.k[] t;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public in.swiggy.android.commons.utils.contextservice.c f43432d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public in.swiggy.android.mvvm.services.k f43433e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public dagger.b f43434f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public in.swiggy.android.commons.utils.a f43435g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public IFeatureFlags f43436h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final in.swiggy.android.widget.horizontal.menu.item.compose.factory.a f43437i = new in.swiggy.android.widget.horizontal.menu.item.compose.factory.a(17);

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final io.reactivex.disposables.a f43438j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final in.swiggy.android.commonapp.navigator.e f43439k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public MenuComboItem f43440l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public Restaurant f43441m;
    public boolean n;
    public final ObservableInt o;
    public final ObservableField p;
    public final ObservableArrayList q;
    public ComboItemInCart r;
    public in.swiggy.android.dish.crouton.b s;

    static {
        MutablePropertyReference1Impl mutablePropertyReference1Impl = new MutablePropertyReference1Impl(g.class, "bundle", "getBundle()Landroid/os/Bundle;", 0);
        kotlin.jvm.internal.q.f87457a.getClass();
        t = new kotlin.reflect.k[]{mutablePropertyReference1Impl};
    }

    public g() {
        new MutableLiveData();
        this.f43438j = new io.reactivex.disposables.a();
        this.f43439k = new in.swiggy.android.commonapp.navigator.e(28);
        this.n = true;
        this.o = new ObservableInt();
        this.p = new ObservableField("");
        this.q = new ObservableArrayList();
    }

    public final in.swiggy.android.widget.horizontal.menu.item.compose.factory.a R3() {
        return this.f43437i;
    }

    public final in.swiggy.android.dish.crouton.b S3() {
        in.swiggy.android.dish.crouton.b bVar = this.s;
        if (bVar != null) {
            return bVar;
        }
        Intrinsics.l("comboCroutonViewModel");
        throw null;
    }

    public final void T3() {
        ComboItemInCart comboItemInCart = this.r;
        if (comboItemInCart != null) {
            S3().T3(in.swiggy.android.dish.dishviewmodels.s.q(comboItemInCart.e() * ((double) S3().f43388m.b)));
        }
    }

    @Override // in.swiggy.android.mvvm.aarch.a, in.swiggy.android.mvvm.base.a
    public final void init() {
        MenuComboItem menuComboItem;
        in.swiggy.android.commons.utils.contextservice.c cVar = this.f43432d;
        if (cVar == null) {
            Intrinsics.l("contextService");
            throw null;
        }
        this.o.f((int) (((double) ((in.swiggy.android.commons.utils.contextservice.b) cVar).b.c()) * 0.2d));
        Bundle bundle = (Bundle) this.f43439k.getValue(this, t[0]);
        if (bundle != null) {
            String string = bundle.getString("COMBO_ITEMS");
            if (string != null) {
                in.swiggy.android.commons.utils.a aVar = this.f43435g;
                if (aVar == null) {
                    Intrinsics.l("appBuildDetails");
                    throw null;
                }
                if (com.bumptech.glide.d.h0(((in.swiggy.android.dependencyconfig.d) aVar).a())) {
                    Gson gsonCreate = new GsonBuilder().registerTypeAdapter(MediaItem.class, new in.swiggy.android.tejas.commons.oldapi.models.restaurant.f()).create();
                    menuComboItem = (MenuComboItem) (gsonCreate == null ? gsonCreate.fromJson(string, MenuComboItem.class) : GsonInstrumentation.fromJson(gsonCreate, string, MenuComboItem.class));
                } else {
                    menuComboItem = (MenuComboItem) kotlin.jvm.internal.m.t().a(string, MenuComboItem.class);
                }
                this.f43440l = menuComboItem;
            }
            this.n = bundle.getBoolean("IS_INCREASING");
            Serializable serializable = bundle.getSerializable("RESTAURANT_DATA");
            this.f43441m = (serializable == null || !(serializable instanceof Restaurant)) ? null : (Restaurant) serializable;
        }
        boolean z = this.n;
        in.swiggy.android.mvvm.services.k kVar = this.f43433e;
        ObservableField observableField = this.p;
        if (z) {
            if (kVar == null) {
                Intrinsics.l("resourceService");
                throw null;
            }
            observableField.f(kVar.getString(in.swiggy.android.dish.j.increase_customisation_combo_title));
        } else {
            if (kVar == null) {
                Intrinsics.l("resourceService");
                throw null;
            }
            observableField.f(kVar.getString(in.swiggy.android.dish.j.decrease_customisation_combo_title));
        }
        MenuComboItem menuComboItem2 = this.f43440l;
        if (menuComboItem2 != null) {
            this.s = new in.swiggy.android.dish.crouton.b(menuComboItem2, this.n, this.f43437i, m0.d(this.f43441m), new f(this, 0));
        }
        dagger.b bVar = this.f43434f;
        if (bVar == null) {
            Intrinsics.l("memberInjector");
            throw null;
        }
        bVar.injectMembers(S3());
        S3().init();
        MenuComboItem menuComboItem3 = this.f43440l;
        if (menuComboItem3 != null) {
            boolean z2 = this.n;
            h hVar = new h(this, 2);
            in.swiggy.android.widget.horizontal.menu.item.compose.factory.a aVar2 = this.f43437i;
            aVar2.getClass();
            ((MutableLiveData) aVar2.b).setValue(new in.swiggy.android.commons.utils.l(new in.swiggy.android.dishkit.h(menuComboItem3, z2, hVar)));
        }
    }

    @Override // androidx.lifecycle.ViewModel
    public final void onCleared() {
        super.onCleared();
        this.f43438j.dispose();
    }
}
