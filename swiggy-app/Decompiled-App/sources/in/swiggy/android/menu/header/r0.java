package in.swiggy.android.menu.header;

import androidx.databinding.ObservableBoolean;
import in.swiggy.android.tejas.commons.feature.listing.restaurant.model.RestaurantEntity;
import in.swiggy.android.viewmodelfactoryutils.model.WidgetVariant;

/* JADX INFO: loaded from: classes6.dex */
public final class r0 extends d0 {
    public final ObservableBoolean X1;
    public final ObservableBoolean Y1;
    public final ObservableBoolean Z1;
    public final ObservableBoolean a2;
    public final ObservableBoolean b2;
    public final ObservableBoolean c2;
    public final ObservableBoolean d2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r0(RestaurantEntity restaurantEntity, WidgetVariant widgetVariant, j0 j0Var, in.swiggy.android.mvvm.services.k kVar, in.swiggy.android.commons.utils.contextservice.c cVar, in.swiggy.android.menu.impl.a aVar, in.swiggy.android.analytics.interfaces.a aVar2, in.swiggy.android.repositories.interfaces.a aVar3, io.reactivex.internal.disposables.a aVar4, in.swiggy.android.widget.restaurant.commons.services.i iVar, in.swiggy.android.listingkit.handlers.a aVar5, in.swiggy.grouporder.m mVar, in.swiggy.grouporder.a aVar6, in.swiggy.grouporder.analytics.a aVar7, in.swiggy.android.tejas.feature.menu.header.model.f fVar, dagger.a aVar8) {
        super(restaurantEntity, widgetVariant, j0Var, kVar, cVar, aVar, aVar2, aVar3, aVar4, iVar, aVar5, mVar, aVar6, aVar7, true, true, fVar, aVar8);
        restaurantEntity.getClass();
        widgetVariant.getClass();
        j0Var.getClass();
        aVar4.getClass();
        mVar.getClass();
        aVar6.getClass();
        aVar7.getClass();
        this.X1 = new ObservableBoolean(true);
        this.Y1 = new ObservableBoolean(true);
        this.Z1 = new ObservableBoolean(false);
        this.a2 = new ObservableBoolean(false);
        this.b2 = new ObservableBoolean(false);
        this.c2 = new ObservableBoolean(false);
        this.d2 = new ObservableBoolean(false);
    }

    @Override // in.swiggy.android.menu.header.d0
    public final ObservableBoolean R3() {
        return this.X1;
    }

    @Override // in.swiggy.android.menu.header.d0
    public final ObservableBoolean S3() {
        return this.Z1;
    }

    @Override // in.swiggy.android.menu.header.d0
    public final ObservableBoolean T3() {
        return this.c2;
    }

    @Override // in.swiggy.android.menu.header.d0
    public final ObservableBoolean U3() {
        return this.b2;
    }

    @Override // in.swiggy.android.menu.header.d0
    public final ObservableBoolean V3() {
        return this.d2;
    }

    @Override // in.swiggy.android.menu.header.d0
    public final ObservableBoolean W3() {
        return this.Y1;
    }

    @Override // in.swiggy.android.menu.header.d0
    public final ObservableBoolean X3() {
        return this.a2;
    }

    @Override // in.swiggy.android.menu.header.d0
    public final String Y3() {
        return defpackage.w.k("https://www.toingit.com/menu/", this.w.mId);
    }

    @Override // in.swiggy.android.menu.header.d0
    public final void Z3() {
    }
}
