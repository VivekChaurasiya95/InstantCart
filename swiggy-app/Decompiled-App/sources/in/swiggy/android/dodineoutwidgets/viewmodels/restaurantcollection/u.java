package in.swiggy.android.dodineoutwidgets.viewmodels.restaurantcollection;

import in.swiggy.android.tejas.commons.feature.dineout.widgets.model.DineoutButton;
import in.swiggy.android.tejas.commons.feature.dineout.widgets.model.DineoutRestaurantSmallTileData;
import in.swiggy.android.tejas.commons.model.TextInfoV2;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes6.dex */
public final class u extends in.swiggy.android.widget.commons.d implements in.swiggy.android.listingkit.interfaces.s, in.swiggy.android.listingkit.interfaces.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final DineoutRestaurantSmallTileData f47014a;
    public final t b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Function1 f47015c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f47016d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f47017e;

    public u(DineoutRestaurantSmallTileData dineoutRestaurantSmallTileData, t tVar, in.swiggy.android.commons.utils.contextservice.c cVar, Function1 function1) {
        TextInfoV2 text;
        String title;
        dineoutRestaurantSmallTileData.getClass();
        cVar.getClass();
        this.f47014a = dineoutRestaurantSmallTileData;
        this.b = tVar;
        this.f47015c = function1;
        DineoutButton primaryButton = dineoutRestaurantSmallTileData.getPrimaryButton();
        this.f47016d = (primaryButton == null || (text = primaryButton.getText()) == null || (title = text.getTitle()) == null) ? "" : title;
        this.f47017e = com.google.android.play.core.appupdate.b.Q(22.0f, ((in.swiggy.android.commons.utils.contextservice.b) cVar).f31949a);
    }

    @Override // in.swiggy.android.listingkit.interfaces.p
    public final void f3(int i2) {
        this.b.f3(i2);
    }

    @Override // in.swiggy.android.widget.commons.d, in.swiggy.android.mvvm.base.a
    public final void init() {
        this.b.init();
    }

    @Override // in.swiggy.android.listingkit.interfaces.s, in.swiggy.android.commonsui.analytics.a
    public final void n() {
        this.b.n();
    }

    @Override // in.swiggy.android.listingkit.interfaces.p
    public final boolean w() {
        return this.b.w();
    }
}
