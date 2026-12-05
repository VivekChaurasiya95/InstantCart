package in.swiggy.android.mxn.feature.home.offer;

import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import androidx.databinding.ObservableInt;
import in.swiggy.android.commonsui.ui.h;
import in.swiggy.android.mvvm.services.k;
import in.swiggy.android.mxn.bindingadapters.x;
import in.swiggy.android.tejas.commons.feature.menu.swiggyone.SwiggyOneInfo;
import in.swiggy.android.tejas.commons.listing.grid.model.CardGrid;
import kotlin.Lazy;
import kotlin.LazyKt;

/* JADX INFO: loaded from: classes6.dex */
public final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final CardGrid f58998a;
    public final k b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final in.swiggy.android.analytics.interfaces.a f58999c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final in.swiggy.android.repositories.interfaces.a f59000d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public SwiggyOneInfo f59001e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public in.swiggy.android.composer.feature.menustuboneoffer.a f59002f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final ObservableBoolean f59003g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final ObservableField f59004h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final ObservableInt f59005i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final ObservableField f59006j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f59007k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final Lazy f59008l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final String f59009m;
    public String n;

    public g(CardGrid cardGrid, k kVar, in.swiggy.android.analytics.interfaces.a aVar, in.swiggy.android.commons.utils.contextservice.c cVar, in.swiggy.android.repositories.interfaces.a aVar2) {
        cardGrid.getClass();
        kVar.getClass();
        aVar.getClass();
        cVar.getClass();
        aVar2.getClass();
        this.f58998a = cardGrid;
        this.b = kVar;
        this.f58999c = aVar;
        this.f59000d = aVar2;
        this.f59003g = new ObservableBoolean(false);
        this.f59004h = new ObservableField("");
        this.f59005i = new ObservableInt(0);
        this.f59006j = new ObservableField();
        kVar.f(h.ic_one_on_both_b_and_w);
        this.f59007k = h.ic_one_on_both_b_and_w;
        this.f59008l = LazyKt.lazy(new x(this, 11));
        this.f59009m = "impression_new_eo_discount_restaurant_menu";
        this.n = "";
        kVar.n(in.swiggy.android.commonsui.ui.g.dimen_52dp);
    }
}
