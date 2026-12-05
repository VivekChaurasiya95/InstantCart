package in.swiggy.android.dish.customisation.viewmodels;

import androidx.databinding.ObservableArrayList;
import androidx.databinding.ObservableField;
import androidx.databinding.ObservableInt;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.dls.theme.ThemeType;
import in.swiggy.android.tejas.commons.oldapi.models.menu.ComboItemInCart;
import in.swiggy.android.tejas.commons.oldapi.models.menu.MenuItemInCart;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.Restaurant;
import kotlin.Lazy;
import kotlin.LazyKt;

/* JADX INFO: loaded from: classes6.dex */
public final class l extends in.swiggy.android.mvvm.aarch.a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ComboItemInCart f43468d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final in.swiggy.android.widget.horizontal.menu.item.compose.factory.a f43469e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f43470f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final io.reactivex.disposables.a f43471g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final boolean f43472h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final in.swiggy.android.mvvm.services.k f43473i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final IFeatureFlags f43474j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final Restaurant f43475k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final ObservableArrayList f43476l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final ObservableInt f43477m;
    public final ObservableField n;
    public final String o;
    public final ThemeType p;
    public final Lazy q;

    public l(ComboItemInCart comboItemInCart, in.swiggy.android.widget.horizontal.menu.item.compose.factory.a aVar, String str, io.reactivex.disposables.a aVar2, boolean z, in.swiggy.android.mvvm.services.k kVar, IFeatureFlags iFeatureFlags, Restaurant restaurant) {
        comboItemInCart.getClass();
        aVar.getClass();
        aVar2.getClass();
        this.f43468d = comboItemInCart;
        this.f43469e = aVar;
        this.f43470f = str;
        this.f43471g = aVar2;
        this.f43472h = z;
        this.f43473i = kVar;
        this.f43474j = iFeatureFlags;
        this.f43475k = restaurant;
        this.f43476l = new ObservableArrayList();
        this.f43477m = new ObservableInt(comboItemInCart.getQuantity());
        this.n = new ObservableField(kotlin.jvm.internal.m.Q(""));
        in.swiggy.android.tejas.feature.meal.a.INSTANCE.getClass();
        this.o = in.swiggy.android.tejas.feature.meal.a.a(iFeatureFlags);
        this.p = ThemeType.DEFAULT;
        this.q = LazyKt.lazy(new k(this, 0));
    }

    public final void R3() {
        if (this.f43477m.b >= 1) {
            boolean zD0 = com.payu.otpparser.d.d0(this.f43474j);
            ComboItemInCart comboItemInCart = this.f43468d;
            this.n.f(zD0 ? kotlin.jvm.internal.m.Q(in.swiggy.android.dish.dishviewmodels.s.s(comboItemInCart.e())) : kotlin.jvm.internal.m.Q(in.swiggy.android.dish.dishviewmodels.s.q(comboItemInCart.e())));
        }
    }

    @Override // in.swiggy.android.mvvm.aarch.a, in.swiggy.android.mvvm.base.a
    public final void init() {
        ObservableArrayList observableArrayList = this.f43476l;
        observableArrayList.clear();
        ComboItemInCart comboItemInCart = this.f43468d;
        int size = comboItemInCart.getComboItems().size();
        int i2 = 0;
        for (Object obj : comboItemInCart.getComboItems()) {
            int i3 = i2 + 1;
            if (i2 < 0) {
                kotlin.collections.a0.p();
                throw null;
            }
            observableArrayList.add(new j(i2 == size + (-1), this.f43469e, (MenuItemInCart) obj, this.f43470f, this.f43471g, true, this.f43473i, this.f43474j, this.f43475k));
            i2 = i3;
        }
        R3();
    }
}
