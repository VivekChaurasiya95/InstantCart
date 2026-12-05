package in.swiggy.android.dish.dishviewmodels;

import android.graphics.drawable.Drawable;
import androidx.databinding.ObservableField;
import androidx.databinding.ObservableInt;
import in.swiggy.android.commons.utils.AppType;
import in.swiggy.android.tejas.commons.oldapi.models.menu.BadgePosition;
import in.swiggy.android.tejas.commons.oldapi.models.menu.MenuItem;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.Restaurant;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.RibbonData;
import java.util.Collection;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final MenuItem f43625a;
    public final in.swiggy.android.mvvm.services.k b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f43626c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f43627d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f43628e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final ObservableField f43629f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Drawable f43630g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Drawable f43631h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Drawable f43632i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final boolean f43633j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final boolean f43634k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final boolean f43635l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final String f43636m;
    public final int n;
    public final ObservableInt o;
    public final ObservableInt p;
    public final ObservableInt q;
    public final ObservableInt r;

    public n(Restaurant restaurant, MenuItem menuItem, in.swiggy.android.commons.utils.contextservice.c cVar, in.swiggy.android.mvvm.services.k kVar, String str, boolean z, boolean z2, in.swiggy.android.dish.datamodel.a aVar, AppType appType, int i2) {
        Drawable drawableF;
        int iN;
        boolean z3 = false;
        boolean z4 = (i2 & 32) != 0 ? false : z;
        boolean z5 = (i2 & 64) != 0 ? false : z2;
        boolean z6 = (i2 & 128) == 0;
        in.swiggy.android.dish.datamodel.a aVar2 = (i2 & 256) != 0 ? null : aVar;
        AppType appType2 = (i2 & 512) != 0 ? null : appType;
        restaurant.getClass();
        menuItem.getClass();
        kVar.getClass();
        str.getClass();
        this.f43625a = menuItem;
        this.b = kVar;
        this.f43626c = str;
        this.f43627d = z4;
        String strR = menuItem.r();
        strR.getClass();
        this.f43628e = strR;
        ObservableField observableField = new ObservableField();
        this.f43629f = observableField;
        RibbonData ribbonData = menuItem.ribbonData;
        String strI = "";
        String str2 = (ribbonData == null || (str2 = ribbonData.mText) == null) ? "" : str2;
        boolean z7 = restaurant.isPromoted || ((menuItem.isBestSeller.booleanValue() || (str2.length() > 0 && "Bestseller".equalsIgnoreCase(str2))) && !(aVar2 != null));
        this.f43633j = z7;
        boolean zA = a();
        this.f43634k = zA;
        this.f43635l = ((z7 && zA) || !menuItem.isBolt.booleanValue() || z6) ? false : true;
        this.f43636m = "";
        this.n = (appType2 == null || !com.bumptech.glide.d.h0(appType2)) ? kVar.n(in.swiggy.android.dls.h.dimen_1dp) : kVar.n(in.swiggy.android.dls.h.dimen_0dp);
        ObservableInt observableInt = new ObservableInt();
        this.o = observableInt;
        ObservableInt observableInt2 = new ObservableInt();
        this.p = observableInt2;
        ObservableInt observableInt3 = new ObservableInt();
        this.q = observableInt3;
        this.r = new ObservableInt(0);
        if (z5 && a()) {
            this.f43633j = false;
        }
        this.f43631h = restaurant.isPromoted ? kVar.f(in.swiggy.android.dish.f.ic_promoted) : kVar.f(in.swiggy.dls.componentkit.f.dls_ck_ic_bestseller);
        if (menuItem.isBolt.booleanValue() && cVar != null) {
            String str3 = this.f43625a.boltImageId;
            if (str3 != null && str3.length() != 0) {
                String str4 = this.f43625a.boltImageId;
                str4.getClass();
                strI = in.swiggy.android.commons.utils.contextservice.c.i(0, 0, 224, cVar, null, str4, false, false);
            }
            this.f43636m = strI;
        }
        int i3 = menuItem.itemLevelDiscount;
        this.f43632i = i3 != 1 ? i3 != 3 ? kVar.f(in.swiggy.dls.componentkit.f.dls_ck_ic_b2g1) : kVar.f(in.swiggy.dls.componentkit.f.dls_ck_ic_b2g1) : kVar.f(in.swiggy.dls.componentkit.f.dls_ck_ic_b1g1);
        if (strR.equals(MenuItem.VEG)) {
            observableField.f(kVar.getString(in.swiggy.android.dish.j.item_is_veg));
        } else {
            observableField.f(kVar.getString(in.swiggy.android.dish.j.item_is_not_veg));
        }
        if (str.equals("layout_size_large")) {
            observableInt.f(kVar.n(in.swiggy.android.commonsui.ui.g.dimen_16dp));
            observableInt2.f((appType2 == null || !com.bumptech.glide.d.h0(appType2)) ? kVar.n(in.swiggy.android.commonsui.ui.g.dimen_75dp) : kVar.n(in.swiggy.android.commonsui.ui.g.dimen_60dp));
            observableInt3.f(kVar.n(in.swiggy.android.commonsui.ui.g.dimen_72dp));
        } else if (str.equals("layout_size_small")) {
            observableInt.f(kVar.n(in.swiggy.android.commonsui.ui.g.dimen_12dp));
            observableInt2.f((appType2 == null || !com.bumptech.glide.d.h0(appType2)) ? kVar.n(in.swiggy.android.commonsui.ui.g.dimen_60dp) : kVar.n(in.swiggy.android.commonsui.ui.g.dimen_38dp));
            observableInt3.f(kVar.n(in.swiggy.android.commonsui.ui.g.dimen_55dp));
        }
        if (strR.equals(MenuItem.VEG)) {
            drawableF = kVar.f(in.swiggy.android.dls.i.dls_ic_veg_16dp);
        } else if (strR.equals(MenuItem.NOT_APPLICABLE)) {
            observableInt.f(kVar.n(in.swiggy.android.commonsui.ui.g.dimen_0dp));
            drawableF = null;
        } else {
            drawableF = kVar.f(in.swiggy.android.dls.i.dls_ic_non_veg_16dp);
        }
        this.f43630g = drawableF;
        List<in.swiggy.android.tejas.commons.oldapi.models.menu.d> list = menuItem.widgetBadges;
        if (list != null) {
            List<in.swiggy.android.tejas.commons.oldapi.models.menu.d> list2 = list;
            if (!(list2 instanceof Collection) || !list2.isEmpty()) {
                for (in.swiggy.android.tejas.commons.oldapi.models.menu.d dVar : list2) {
                    if (dVar.b() == BadgePosition.BADGE_POSITION_MENU_ITEM_CATEGORY_ONE_COL_ABOVE_DISH_NAME && !dVar.a().isEmpty()) {
                        z3 = true;
                        break;
                    }
                }
            }
        }
        ObservableInt observableInt4 = this.r;
        if (Intrinsics.e(this.f43628e, MenuItem.NOT_APPLICABLE) && z3) {
            boolean zE = Intrinsics.e(this.f43626c, "layout_size_large");
            in.swiggy.android.mvvm.services.k kVar2 = this.b;
            iN = zE ? kVar2.n(in.swiggy.android.commonsui.ui.g.dimen_16dp) : kVar2.n(in.swiggy.android.commonsui.ui.g.dimen_12dp);
        } else {
            iN = this.o.b;
        }
        observableInt4.f(iN);
    }

    public final boolean a() {
        int i2 = this.f43625a.itemLevelDiscount;
        return i2 == 1 || i2 == 3;
    }
}
