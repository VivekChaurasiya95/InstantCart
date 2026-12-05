package in.swiggy.android.dish.dishviewmodels;

import androidx.databinding.ObservableInt;
import in.swiggy.android.tejas.commons.oldapi.models.menu.MenuItem;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.Restaurant;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes6.dex */
public final class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.commons.utils.contextservice.c f43580a;
    public final ObservableInt b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final t f43581c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f43582d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f43583e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f43584f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String f43585g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final boolean f43586h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final boolean f43587i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final String f43588j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final boolean f43589k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final n f43590l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final String f43591m;
    public final String n;
    public final Lazy o;
    public final String p;
    public final String q;
    public final String r;
    public final String s;
    public final boolean t;
    public final in.swiggy.android.dls.addbutton.f u;

    public j(Restaurant restaurant, MenuItem menuItem, in.swiggy.android.commons.utils.contextservice.c cVar, in.swiggy.android.mvvm.services.k kVar, ObservableInt observableInt, t tVar, int i2, int i3) {
        String strM;
        restaurant.getClass();
        menuItem.getClass();
        observableInt.getClass();
        this.f43580a = cVar;
        this.b = observableInt;
        this.f43581c = tVar;
        this.f43582d = i2;
        this.f43583e = i3;
        String str = menuItem.mName;
        str.getClass();
        this.f43584f = str;
        String str2 = menuItem.mDescription;
        String string = "";
        str2 = str2 == null ? "" : str2;
        this.f43585g = str2;
        this.f43586h = !StringsKt.T(str2);
        boolean zQ = restaurant.q();
        this.f43587i = zQ;
        if (menuItem.mIsInStock) {
            strM = "";
        } else {
            strM = menuItem.m();
            strM.getClass();
        }
        this.f43588j = strM;
        int i4 = 0;
        this.f43589k = zQ && StringsKt.T(strM);
        this.f43590l = new n(restaurant, menuItem, cVar, kVar, "layout_size_large", false, false, null, null, 992);
        String str3 = menuItem.mImagePath;
        str3.getClass();
        this.f43591m = str3;
        this.n = in.swiggy.android.commons.utils.contextservice.c.k(cVar, str3, false);
        this.o = LazyKt.lazy(new h(this, i4));
        this.p = "";
        this.q = "";
        this.r = "";
        this.s = "";
        if (menuItem.u()) {
            this.r = menuItem.h();
            this.s = kVar.d(in.swiggy.android.dish.j.menu_original_price_content_description, menuItem.h());
            this.p = menuItem.f();
            this.q = kVar.d(in.swiggy.android.dish.j.menu_discounted_price_content_description, menuItem.f());
        } else {
            this.p = menuItem.h();
            this.q = kVar.d(in.swiggy.android.dish.j.menu_price_content_description, menuItem.h());
        }
        if (menuItem.y()) {
            String strM2 = menuItem.m();
            strM2.getClass();
            if (StringsKt.T(strM2)) {
                string = kVar.getString(in.swiggy.android.commonsui.ui.n.customization_available);
            }
        }
        this.t = !StringsKt.T(this.r);
        this.u = new in.swiggy.android.dls.addbutton.f(new DishDetailsDataModel$addItemButtonDataModel$1(0, this, j.class, "onAddOrIncrementClick", "onAddOrIncrementClick()V", 0), new DishDetailsDataModel$addItemButtonDataModel$2(0, this, j.class, "onDecrementClick", "onDecrementClick()V", 0), null, string, observableInt.b, null, 96);
    }
}
