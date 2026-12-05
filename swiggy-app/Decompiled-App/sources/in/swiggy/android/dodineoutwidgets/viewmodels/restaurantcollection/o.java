package in.swiggy.android.dodineoutwidgets.viewmodels.restaurantcollection;

import androidx.databinding.ObservableBoolean;
import in.swiggy.android.apputils.g0;
import in.swiggy.android.tejas.commons.feature.dineout.widgets.model.DineoutRestaurantLuxeTileEntity;
import in.swiggy.dls.common_component_kit.model.DoTextInfoV2;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes6.dex */
public final class o extends in.swiggy.android.widget.commons.d implements in.swiggy.android.listingkit.interfaces.s, in.swiggy.android.listingkit.interfaces.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final n f46964a;
    public final ArrayList b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ObservableBoolean f46965c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final in.swiggy.android.widget_item_dinersone_restaurant_kit.d f46966d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final io.reactivex.disposables.a f46967e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final in.swiggy.android.dodineoutwidgets.factories.f f46968f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f46969g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public androidx.compose.foundation.lazy.staggeredgrid.j f46970h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final DoTextInfoV2 f46971i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final ArrayList f46972j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final boolean f46973k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final boolean f46974l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final ArrayList f46975m;

    public o(DineoutRestaurantLuxeTileEntity dineoutRestaurantLuxeTileEntity, n nVar, ArrayList arrayList, ObservableBoolean observableBoolean, in.swiggy.android.widget_item_dinersone_restaurant_kit.d dVar, io.reactivex.disposables.a aVar, in.swiggy.android.dodineoutwidgets.factories.f fVar) {
        dineoutRestaurantLuxeTileEntity.getClass();
        this.f46964a = nVar;
        this.b = arrayList;
        this.f46965c = observableBoolean;
        this.f46966d = dVar;
        this.f46967e = aVar;
        this.f46968f = fVar;
        this.f46971i = g0.c(nVar.f46952a.getTitle());
        ArrayList arrayList2 = nVar.z;
        this.f46972j = arrayList2;
        this.f46973k = !arrayList2.isEmpty();
        arrayList.isEmpty();
        this.f46974l = dineoutRestaurantLuxeTileEntity.getData().getShowDescriptionSeparator();
        this.f46975m = nVar.f46956f;
    }

    @Override // in.swiggy.android.listingkit.interfaces.p
    public final void f3(int i2) {
        this.f46964a.f3(i2);
    }

    @Override // in.swiggy.android.widget.commons.d, in.swiggy.android.mvvm.base.a
    public final void init() {
        in.swiggy.android.widget_item_dinersone_restaurant_kit.d dVar = this.f46966d;
        if (dVar != null) {
            dVar.a();
        }
    }

    @Override // in.swiggy.android.listingkit.interfaces.s, in.swiggy.android.commonsui.analytics.a
    public final void n() {
        if (this.f46969g) {
            return;
        }
        this.f46969g = true;
        in.swiggy.android.dodineoutwidgets.factories.f fVar = this.f46968f;
        if (fVar != null) {
            fVar.invoke();
        }
    }

    @Override // in.swiggy.android.mvvm.lifecycle.a, in.swiggy.android.mvvm.base.a
    public final void onRelease() {
        io.reactivex.disposables.a aVar = this.f46967e;
        if (aVar != null) {
            aVar.e();
        }
    }

    @Override // in.swiggy.android.listingkit.interfaces.p
    public final boolean w() {
        return this.f46964a.w();
    }
}
